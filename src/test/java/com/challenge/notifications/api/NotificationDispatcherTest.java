package com.challenge.notifications.api;

import com.challenge.notifications.channel.email.EmailRequest;
import com.challenge.notifications.model.NotificationChannel;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationDispatcherTest {

    @Mock private ChannelNotificationService<EmailRequest> emailService;

    @Test
    void shouldDispatchToCorrectChannelService() {
        when(emailService.channel()).thenReturn(NotificationChannel.EMAIL);
        var result = new NotificationResult(true, "ok", "SendGrid");
        when(emailService.send(any())).thenReturn(result);

        var dispatcher = new NotificationDispatcher(List.of(emailService));
        var request = new EmailRequest("to@test.com", "Subject", "Body", null);

        var actual = dispatcher.send(request);

        assertSame(result, actual);
        verify(emailService).send(request);
    }

    @Test
    void shouldThrowWhenNoServiceConfiguredForChannel() {
        when(emailService.channel()).thenReturn(NotificationChannel.SMS); // registra en SMS, no EMAIL
        var dispatcher = new NotificationDispatcher(List.of(emailService));
        var request = new EmailRequest("to@test.com", "Subject", "Body", null);

        assertThrows(NotificationException.class, () -> dispatcher.send(request));
    }

   @Test
   void shouldThrowWhenChannelListIsEmpty() {
      var dispatcher = new NotificationDispatcher(List.of());
      var request = new EmailRequest("to@test.com", "Subject", "Body", null);

      assertThrows(NotificationException.class, () -> dispatcher.send(request));
   }

   @Test
   void shouldThrowWhenRequestIsNull() {
      when(emailService.channel()).thenReturn(NotificationChannel.EMAIL);
      var dispatcher = new NotificationDispatcher(List.of(emailService));

      assertThrows(NotificationException.class, () -> dispatcher.send(null));
   }
}

