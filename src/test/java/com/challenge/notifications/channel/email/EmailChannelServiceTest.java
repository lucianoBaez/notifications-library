package com.challenge.notifications.channel.email;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.provider.email.EmailProvider;
import com.challenge.notifications.resolver.ProviderResolver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmailChannelServiceTest {

    @Mock private ProviderResolver<EmailProvider, EmailRequest> resolver;
    @Mock private EmailProvider provider;

    private EmailChannelService service;

    @BeforeEach
    void setUp() {
        service = new EmailChannelService(resolver);
    }

    @Test
    void shouldSendSuccessfully() {
        var request = new EmailRequest("to@test.com", "Subject", "Body", null);
        var expected = new NotificationResult(true, "ok", "SendGrid");
        when(resolver.resolve(request)).thenReturn(provider);
        when(provider.send(request)).thenReturn(expected);

        var result = service.send(request);

        assertSame(expected, result);
        verify(provider).send(request);
    }

    @Test
    void shouldThrowWhenRequestIsNull() {
        assertThrows(IllegalArgumentException.class, () -> service.send(null));
    }

    @Test
    void shouldThrowWhenRecipientIsBlank() {
        var request = new EmailRequest("", "Subject", "Body", null);
        assertThrows(IllegalArgumentException.class, () -> service.send(request));
    }

    @Test
    void shouldThrowWhenSubjectIsBlank() {
        var request = new EmailRequest("to@test.com", "  ", "Body", null);
        assertThrows(IllegalArgumentException.class, () -> service.send(request));
    }

    @Test
    void shouldThrowWhenBodyIsBlank() {
        var request = new EmailRequest("to@test.com", "Subject", "", null);
        assertThrows(IllegalArgumentException.class, () -> service.send(request));
    }
}

