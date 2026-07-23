package com.challenge.notifications.example;

import java.util.List;

import com.challenge.notifications.api.NotificationService;
import com.challenge.notifications.channel.email.EmailRequest;
import com.challenge.notifications.channel.push.PushRequest;
import com.challenge.notifications.channel.sms.SmsRequest;
import com.challenge.notifications.config.NotificationConfiguration;
import com.challenge.notifications.config.ProviderConfiguration;
import com.challenge.notifications.factory.NotificationServiceFactory;
import com.challenge.notifications.provider.email.MailgunEmailProvider;
import com.challenge.notifications.provider.email.EmailProviderType;
import com.challenge.notifications.provider.email.SendGridEmailProvider;
import com.challenge.notifications.provider.push.FirebasePushProvider;
import com.challenge.notifications.provider.sms.TwilioSmsProvider;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class NotificationExample {

   public static void main(String[] args) {

      NotificationConfiguration configuration = getConfiguration();

      NotificationService notificationService = NotificationServiceFactory.create(configuration);

      log.info("=== EMAIL (weighted: SendGrid 80% / Mailgun 20%) ===");

      for (int i = 1; i <= 5; i++) {
         var result = notificationService.send(
               new EmailRequest("john.doe@email.com", "Welcome", "Welcome to Notifications Library!", null));
         log.info("  [{}] provider={}", i, result.provider());
      }

      log.info("=== EMAIL (explicit provider: Mailgun) ===");

      var explicitResult = notificationService.send(
            new EmailRequest("john.doe@email.com", "Alert", "Explicit Mailgun request.", EmailProviderType.MAILGUN));
      log.info("  provider={}", explicitResult.provider());

      log.info("=== SMS ===");

      var smsResult = notificationService.send(
            new SmsRequest("+5493624123456", "Your verification code is 123456", null));
      log.info("{}", smsResult);

      log.info("=== PUSH ===");

      var pushResult = notificationService.send(
            new PushRequest("device-token", "News", "You have a new notification.", null));
      log.info("{}", pushResult);
   }

   private static NotificationConfiguration getConfiguration() {

      return new NotificationConfiguration(

            List.of(
                  new ProviderConfiguration<>(new SendGridEmailProvider("sendgrid-api-key"), 80),
                  new ProviderConfiguration<>(new MailgunEmailProvider("mailgun-api-key"), 20)),

            List.of(
                  new ProviderConfiguration<>(new TwilioSmsProvider("sid", "token"), 100)),

            List.of(
                  new ProviderConfiguration<>(new FirebasePushProvider("firebase-key"), 100)));
   }
}