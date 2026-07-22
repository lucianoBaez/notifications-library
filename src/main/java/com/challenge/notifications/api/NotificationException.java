package com.challenge.notifications.api;

public class NotificationException extends RuntimeException {

   public NotificationException(final String message) {
      super(message);
   }

   public NotificationException(final String message, final Throwable cause) {
      super(message, cause);
   }
}