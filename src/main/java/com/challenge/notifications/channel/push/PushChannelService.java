package com.challenge.notifications.channel.push;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.api.ChannelNotificationService;
import com.challenge.notifications.model.NotificationChannel;
import com.challenge.notifications.provider.push.PushProvider;
import com.challenge.notifications.resolver.ProviderResolver;

public class PushChannelService implements ChannelNotificationService<PushRequest> {

   private final ProviderResolver<PushProvider, PushRequest> resolver;

   public PushChannelService(ProviderResolver<PushProvider, PushRequest> resolver) {
      this.resolver = resolver;
   }

   @Override
   public NotificationResult send(final PushRequest request) {

      validate(request);

      return resolver.resolve(request).send(request);
   }

   @Override
   public NotificationChannel channel() {
      return NotificationChannel.PUSH;
   }

   private void validate(final PushRequest request) {

      if (request == null) {
         throw new IllegalArgumentException("Push request cannot be null.");
      }

      if (request.deviceToken() == null || request.deviceToken().isBlank()) {
         throw new IllegalArgumentException("Device token is required.");
      }

      if (request.title() == null || request.title().isBlank()) {
         throw new IllegalArgumentException("Notification title is required.");
      }

      if (request.body() == null || request.body().isBlank()) {
         throw new IllegalArgumentException("Notification body is required.");
      }
   }
}