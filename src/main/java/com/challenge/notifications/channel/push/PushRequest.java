package com.challenge.notifications.channel.push;

import com.challenge.notifications.api.NotificationRequest;

public record PushRequest(
      String deviceToken,
      String title,
      String body
) implements NotificationRequest {
}