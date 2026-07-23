package com.challenge.notifications.provider.email;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.channel.email.EmailRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class SendGridEmailProvider implements EmailProvider {

   private final String apiKey;

   public SendGridEmailProvider(final String apiKey) {
      this.apiKey = apiKey;
   }

   @Override
   public EmailProviderType type() {
      return EmailProviderType.SENDGRID;
   }

   @Override
   public NotificationResult send(final EmailRequest request) {

      log.info("[SendGrid] Sending email to {} with subject '{}'", request.to(), request.subject());

      return new NotificationResult(
            true,
            "Email sent successfully.",
            "SendGrid");
   }
}