package com.challenge.notifications.channel.push;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.provider.push.PushProvider;
import com.challenge.notifications.resolver.ProviderResolver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PushChannelServiceTest {

    @Mock private ProviderResolver<PushProvider, PushRequest> resolver;
    @Mock private PushProvider provider;

    private PushChannelService service;

    @BeforeEach
    void setUp() {
        service = new PushChannelService(resolver);
    }

    @Test
    void shouldSendSuccessfully() {
        var request = new PushRequest("device-token-abc", "News", "You have a new message.", null);
        var expected = new NotificationResult(true, "ok", "Firebase");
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
    void shouldThrowWhenDeviceTokenIsBlank() {
        var request = new PushRequest("", "News", "Body", null);
        assertThrows(IllegalArgumentException.class, () -> service.send(request));
    }

    @Test
    void shouldThrowWhenTitleIsBlank() {
        var request = new PushRequest("device-token-abc", "  ", "Body", null);
        assertThrows(IllegalArgumentException.class, () -> service.send(request));
    }

    @Test
    void shouldThrowWhenBodyIsBlank() {
        var request = new PushRequest("device-token-abc", "News", "", null);
        assertThrows(IllegalArgumentException.class, () -> service.send(request));
    }
}

