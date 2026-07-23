package com.challenge.notifications.api;

import com.challenge.notifications.model.NotificationChannel;

public interface ChannelNotificationService<T extends NotificationRequest> {

   NotificationResult send(T request);

   NotificationChannel channel();
}