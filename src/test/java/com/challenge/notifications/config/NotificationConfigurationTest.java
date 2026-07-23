package com.challenge.notifications.config;

import com.challenge.notifications.provider.email.MailgunEmailProvider;
import com.challenge.notifications.provider.email.SendGridEmailProvider;
import com.challenge.notifications.provider.push.FirebasePushProvider;
import com.challenge.notifications.provider.sms.TwilioSmsProvider;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NotificationConfigurationTest {

   private final List<ProviderConfiguration<com.challenge.notifications.provider.email.EmailProvider>> emails =
         List.of(new ProviderConfiguration<>(new SendGridEmailProvider("key"), 80),
                 new ProviderConfiguration<>(new MailgunEmailProvider("key"), 20));

   private final List<ProviderConfiguration<com.challenge.notifications.provider.sms.SmsProvider>> sms =
         List.of(new ProviderConfiguration<>(new TwilioSmsProvider("sid", "token"), 100));

   private final List<ProviderConfiguration<com.challenge.notifications.provider.push.PushProvider>> push =
         List.of(new ProviderConfiguration<>(new FirebasePushProvider("key"), 100));

   @Test
   void shouldCreateValidConfiguration() {
      var config = new NotificationConfiguration(emails, sms, push);
      assertEquals(2, config.emailProviders().size());
      assertEquals(1, config.smsProviders().size());
      assertEquals(1, config.pushProviders().size());
   }

   @Test
   void shouldProduceImmutableLists() {
      var config = new NotificationConfiguration(emails, sms, push);
      assertThrows(UnsupportedOperationException.class,
            () -> config.emailProviders().add(new ProviderConfiguration<>(new SendGridEmailProvider("k"), 1)));
   }

   @Test
   void shouldThrowWhenEmailProvidersIsNull() {
      assertThrows(IllegalArgumentException.class,
            () -> new NotificationConfiguration(null, sms, push));
   }

   @Test
   void shouldThrowWhenEmailProvidersIsEmpty() {
      assertThrows(IllegalArgumentException.class,
            () -> new NotificationConfiguration(Collections.emptyList(), sms, push));
   }

   @Test
   void shouldThrowWhenSmsProvidersIsNull() {
      assertThrows(IllegalArgumentException.class,
            () -> new NotificationConfiguration(emails, null, push));
   }

   @Test
   void shouldThrowWhenSmsProvidersIsEmpty() {
      assertThrows(IllegalArgumentException.class,
            () -> new NotificationConfiguration(emails, Collections.emptyList(), push));
   }

   @Test
   void shouldThrowWhenPushProvidersIsNull() {
      assertThrows(IllegalArgumentException.class,
            () -> new NotificationConfiguration(emails, sms, null));
   }

   @Test
   void shouldThrowWhenPushProvidersIsEmpty() {
      assertThrows(IllegalArgumentException.class,
            () -> new NotificationConfiguration(emails, sms, Collections.emptyList()));
   }
}

