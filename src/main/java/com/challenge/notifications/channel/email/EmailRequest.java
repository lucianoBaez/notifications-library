package com.challenge.notifications.channel.email;

import com.challenge.notifications.api.NotificationRequest;

public record EmailRequest(
      String to,
      String subject,
      String body
) implements NotificationRequest {
}

