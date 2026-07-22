package com.challenge.notifications.api;

public interface NotificationService<T extends NotificationRequest> {

   NotificationResult send(T request);

}