package com.challenge.notifications.channel.sms;

import com.challenge.notifications.api.NotificationRequest;
import com.challenge.notifications.model.NotificationChannel;
import com.challenge.notifications.provider.sms.SmsProviderType;

public record SmsRequest(String phoneNumber, String message, SmsProviderType provider) implements NotificationRequest {

   @Override
   public NotificationChannel channel() {
      return NotificationChannel.SMS;
   }
}