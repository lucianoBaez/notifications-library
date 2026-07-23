package com.challenge.notifications.channel.push;

import com.challenge.notifications.api.NotificationRequest;
import com.challenge.notifications.model.NotificationChannel;
import com.challenge.notifications.provider.push.PushProviderType;

public record PushRequest(String deviceToken, String title, String body, PushProviderType provider) implements NotificationRequest {

   @Override
   public NotificationChannel channel() {
      return NotificationChannel.PUSH;
   }
}