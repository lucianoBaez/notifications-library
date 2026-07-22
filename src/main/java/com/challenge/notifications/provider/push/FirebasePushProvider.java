package com.challenge.notifications.provider.push;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.channel.push.PushRequest;

public class FirebasePushProvider implements PushProvider {

   private final String serviceAccountKey;

   public FirebasePushProvider(final String serviceAccountKey) {
      this.serviceAccountKey = serviceAccountKey;
   }

   @Override
   public NotificationResult send(final PushRequest request) {

      System.out.printf(
            "[Firebase] Sending Push Notification%nToken: %s%nTitle: %s%n",
            request.deviceToken(),
            request.title());

      return new NotificationResult(
            true,
            "Push notification sent successfully.",
            "Firebase");
   }
}
