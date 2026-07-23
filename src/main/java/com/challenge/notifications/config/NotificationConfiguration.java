package com.challenge.notifications.config;

import java.util.List;

import com.challenge.notifications.provider.email.EmailProvider;
import com.challenge.notifications.provider.push.PushProvider;
import com.challenge.notifications.provider.sms.SmsProvider;

public record NotificationConfiguration(

      List<ProviderConfiguration<EmailProvider>> emailProviders,

      List<ProviderConfiguration<SmsProvider>> smsProviders,

      List<ProviderConfiguration<PushProvider>> pushProviders) {

   public NotificationConfiguration {

      requireNonEmpty(emailProviders, "Email providers");
      requireNonEmpty(smsProviders, "SMS providers");
      requireNonEmpty(pushProviders, "Push providers");

      emailProviders = List.copyOf(emailProviders);
      smsProviders = List.copyOf(smsProviders);
      pushProviders = List.copyOf(pushProviders);
   }

   private static void requireNonEmpty(final List<?> list, final String name) {

      if (list == null || list.isEmpty()) {
         throw new IllegalArgumentException(name + " must not be null or empty.");
      }
   }
}