package com.challenge.notifications.channel.sms;

import com.challenge.notifications.api.NotificationRequest;

public record SmsRequest(
      String phoneNumber,
      String message
) implements NotificationRequest {
}