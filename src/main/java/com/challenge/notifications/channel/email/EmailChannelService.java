package com.challenge.notifications.channel.email;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.api.ChannelNotificationService;
import com.challenge.notifications.model.NotificationChannel;
import com.challenge.notifications.provider.email.EmailProvider;
import com.challenge.notifications.resolver.ProviderResolver;

public class EmailChannelService implements ChannelNotificationService<EmailRequest> {

   private final ProviderResolver<EmailProvider, EmailRequest> resolver;

   public EmailChannelService(ProviderResolver<EmailProvider, EmailRequest> resolver) {
      this.resolver = resolver;
   }

   @Override
   public NotificationResult send(final EmailRequest request) {

      validate(request);

      return resolver.resolve(request).send(request);
   }

   @Override
   public NotificationChannel channel() {
      return NotificationChannel.EMAIL;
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