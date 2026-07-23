package com.challenge.notifications.channel.sms;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.provider.sms.SmsProvider;
import com.challenge.notifications.resolver.ProviderResolver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SmsChannelServiceTest {

    @Mock private ProviderResolver<SmsProvider, SmsRequest> resolver;
    @Mock private SmsProvider provider;

    private SmsChannelService service;

    @BeforeEach
    void setUp() {
        service = new SmsChannelService(resolver);
    }

    @Test
    void shouldSendSuccessfully() {
        var request = new SmsRequest("+5491112345678", "Hello!", null);
        var expected = new NotificationResult(true, "ok", "Twilio");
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
    void shouldThrowWhenPhoneNumberIsBlank() {
        var request = new SmsRequest("", "Hello!", null);
        assertThrows(IllegalArgumentException.class, () -> service.send(request));
    }

    @Test
    void shouldThrowWhenMessageIsBlank() {
        var request = new SmsRequest("+5491112345678", "  ", null);
        assertThrows(IllegalArgumentException.class, () -> service.send(request));
    }
}

