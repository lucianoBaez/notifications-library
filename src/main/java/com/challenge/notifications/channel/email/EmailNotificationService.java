package com.challenge.notifications.channel.email;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.api.NotificationService;
import com.challenge.notifications.provider.email.EmailProvider;

public class EmailNotificationService implements NotificationService<EmailRequest> {

   private final EmailProvider provider;

   public EmailNotificationService(final EmailProvider provider) {
      this.provider = provider;
   }

   @Override
   public NotificationResult send(final EmailRequest request) {

      validate(request);

      return provider.send(request);
   }

   private void validate(final EmailRequest request) {

      if (request == null) {
         throw new IllegalArgumentException("Email request cannot be null.");
      }

      if (request.to() == null || request.to().isBlank()) {
         throw new IllegalArgumentException("Recipient email is required.");
      }

      if (request.subject() == null || request.subject().isBlank()) {
         throw new IllegalArgumentException("Email subject is required.");
      }

      if (request.body() == null || request.body().isBlank()) {
         throw new IllegalArgumentException("Email body is required.");
      }
   }
}