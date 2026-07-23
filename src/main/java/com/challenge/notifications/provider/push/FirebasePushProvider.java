package com.challenge.notifications.provider.push;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.channel.push.PushRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class FirebasePushProvider implements PushProvider {

   private final String serviceAccountKey;

   public FirebasePushProvider(final String serviceAccountKey) {
      this.serviceAccountKey = serviceAccountKey;
   }

   @Override
   public PushProviderType type() {
      return PushProviderType.FIREBASE;
   }

   @Override
   public NotificationResult send(final PushRequest request) {

      log.info("[Firebase] Sending Push Notification");
      log.info("[Firebase] Token: {}", request.deviceToken());
      log.info("[Firebase] Title: {}", request.title());

      return new NotificationResult(
            true,
            "Push notification sent successfully.",
            "Firebase");
   }
}
