package com.challenge.notifications.provider.email;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.channel.email.EmailRequest;

public class SendGridEmailProvider implements EmailProvider {

   private final String apiKey;

   public SendGridEmailProvider(final String apiKey) {
      this.apiKey = apiKey;
   }

   @Override
   public NotificationResult send(final EmailRequest request) {

      System.out.printf(
            "[SendGrid] Sending email to %s with subject '%s'%n",
            request.to(),
            request.subject());

      return new NotificationResult(
            true,
            "Email sent successfully.",
            "SendGrid");
   }
}