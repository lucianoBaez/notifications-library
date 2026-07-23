package com.challenge.notifications.provider.email;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.channel.email.EmailRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class MailgunEmailProvider implements EmailProvider {

   private final String apiKey;

   public MailgunEmailProvider(final String apiKey) {
      this.apiKey = apiKey;
   }

   @Override
   public EmailProviderType type() {
      return EmailProviderType.MAILGUN;
   }

   @Override
   public NotificationResult send(final EmailRequest request) {

      log.info("[Mailgun] Sending email to {} with subject '{}'", request.to(), request.subject());

      return new NotificationResult(
            true,
            "Email sent successfully.",
            "Mailgun");
   }
}