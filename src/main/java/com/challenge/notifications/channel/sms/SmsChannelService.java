package com.challenge.notifications.channel.sms;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.api.ChannelNotificationService;
import com.challenge.notifications.model.NotificationChannel;
import com.challenge.notifications.provider.sms.SmsProvider;
import com.challenge.notifications.resolver.ProviderResolver;

public class SmsChannelService implements ChannelNotificationService<SmsRequest> {

   private final ProviderResolver<SmsProvider, SmsRequest> resolver;

   public SmsChannelService(ProviderResolver<SmsProvider, SmsRequest> resolver) {
      this.resolver = resolver;
   }

   @Override
   public NotificationResult send(final SmsRequest request) {

      validate(request);

      return resolver.resolve(request).send(request);
   }

   @Override
   public NotificationChannel channel() {
      return NotificationChannel.SMS;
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