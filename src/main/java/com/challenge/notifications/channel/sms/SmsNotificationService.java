package com.challenge.notifications.channel.sms;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.api.NotificationService;
import com.challenge.notifications.provider.sms.SmsProvider;

public class SmsNotificationService implements NotificationService<SmsRequest> {

   private final SmsProvider provider;

   public SmsNotificationService(final SmsProvider provider) {
      this.provider = provider;
   }

   @Override
   public NotificationResult send(final SmsRequest request) {

      validate(request);

      return provider.send(request);
   }

   private void validate(final SmsRequest request) {

      if (request == null) {
         throw new IllegalArgumentException("SMS request cannot be null.");
      }

      if (request.phoneNumber() == null || request.phoneNumber().isBlank()) {
         throw new IllegalArgumentException("Phone number is required.");
      }

      if (request.message() == null || request.message().isBlank()) {
         throw new IllegalArgumentException("Message is required.");
      }
   }
}