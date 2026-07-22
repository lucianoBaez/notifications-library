package com.challenge.notifications.channel.push;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.api.NotificationService;
import com.challenge.notifications.provider.push.PushProvider;

public class PushNotificationService implements NotificationService<PushRequest> {

   private final PushProvider provider;

   public PushNotificationService(final PushProvider provider) {
      this.provider = provider;
   }

   @Override
   public NotificationResult send(final PushRequest request) {

      validate(request);

      return provider.send(request);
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