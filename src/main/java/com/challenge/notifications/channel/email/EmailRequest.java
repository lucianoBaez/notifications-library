package com.challenge.notifications.channel.email;

import com.challenge.notifications.api.NotificationRequest;
import com.challenge.notifications.model.NotificationChannel;
import com.challenge.notifications.provider.email.EmailProviderType;

public record EmailRequest(String to, String subject, String body, EmailProviderType provider) implements NotificationRequest {

   @Override
   public NotificationChannel channel() {
      return NotificationChannel.EMAIL;
   }
}

