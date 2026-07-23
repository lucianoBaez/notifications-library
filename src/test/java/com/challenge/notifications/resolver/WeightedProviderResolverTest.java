package com.challenge.notifications.resolver;

import com.challenge.notifications.api.NotificationException;
import com.challenge.notifications.channel.email.EmailRequest;
import com.challenge.notifications.config.ProviderConfiguration;
import com.challenge.notifications.provider.email.EmailProvider;
import com.challenge.notifications.provider.email.EmailProviderType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WeightedProviderResolverTest {

    @Mock private EmailProvider sendgrid;
    @Mock private EmailProvider mailgun;
    @Mock private Random random;

    private List<ProviderConfiguration<EmailProvider>> providers;

    @BeforeEach
    void setUp() {
        lenient().when(sendgrid.type()).thenReturn(EmailProviderType.SENDGRID);
        lenient().when(mailgun.type()).thenReturn(EmailProviderType.MAILGUN);

        providers = List.of(
                new ProviderConfiguration<>(sendgrid, 80),
                new ProviderConfiguration<>(mailgun, 20)
        );
    }

    @Test
    void shouldThrowWhenProvidersListIsNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new WeightedProviderResolver<>(null, EmailRequest::provider, EmailProvider::type));
    }

    @Test
    void shouldThrowWhenProvidersListIsEmpty() {
        assertThrows(IllegalArgumentException.class, () ->
                new WeightedProviderResolver<>(List.of(), EmailRequest::provider, EmailProvider::type));
    }

    @Test
    void shouldResolveByExplicitProviderType() {
        var resolver = new WeightedProviderResolver<>(providers, EmailRequest::provider, EmailProvider::type, random);
        var request = new EmailRequest("to@test.com", "Subject", "Body", EmailProviderType.MAILGUN);

        var result = resolver.resolve(request);

        assertSame(mailgun, result);
        verifyNoInteractions(random);
    }

    @Test
    void shouldThrowWhenExplicitProviderTypeIsNotConfigured() {
        // Only SENDGRID configured
        var onlySendgrid = List.of(new ProviderConfiguration<>(sendgrid, 100));
        var resolver = new WeightedProviderResolver<>(onlySendgrid, EmailRequest::provider, EmailProvider::type, random);
        var request = new EmailRequest("to@test.com", "Subject", "Body", EmailProviderType.MAILGUN);

        assertThrows(NotificationException.class, () -> resolver.resolve(request));
    }

    @Test
    void shouldSelectFirstProviderWhenRandomValueIsWithinFirstWeight() {
        // totalWeight=100, random returns 0 → accumulated=80 > 0 → sendgrid
        when(random.nextInt(100)).thenReturn(0);
        var resolver = new WeightedProviderResolver<>(providers, EmailRequest::provider, EmailProvider::type, random);
        var request = new EmailRequest("to@test.com", "Subject", "Body", null);

        assertSame(sendgrid, resolver.resolve(request));
    }

    @Test
    void shouldSelectSecondProviderWhenRandomValueExceedsFirstWeight() {
        // totalWeight=100, random returns 80 → accumulated=80 < 80 is false → accumulated=100 > 80 → mailgun
        when(random.nextInt(100)).thenReturn(80);
        var resolver = new WeightedProviderResolver<>(providers, EmailRequest::provider, EmailProvider::type, random);
        var request = new EmailRequest("to@test.com", "Subject", "Body", null);

        assertSame(mailgun, resolver.resolve(request));
    }

    @Test
    void shouldAlwaysReturnSingleProviderRegardlessOfWeight() {
        var single = List.of(new ProviderConfiguration<>(sendgrid, 100));
        when(random.nextInt(100)).thenReturn(42);
        var resolver = new WeightedProviderResolver<>(single, EmailRequest::provider, EmailProvider::type, random);
        var request = new EmailRequest("to@test.com", "Subject", "Body", null);

        assertSame(sendgrid, resolver.resolve(request));
    }
}

