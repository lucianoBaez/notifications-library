package com.challenge.notifications.factory;

import java.util.List;

import com.challenge.notifications.api.NotificationDispatcher;
import com.challenge.notifications.api.NotificationService;
import com.challenge.notifications.channel.email.EmailChannelService;
import com.challenge.notifications.channel.email.EmailRequest;
import com.challenge.notifications.channel.push.PushChannelService;
import com.challenge.notifications.channel.push.PushRequest;
import com.challenge.notifications.channel.sms.SmsChannelService;
import com.challenge.notifications.channel.sms.SmsRequest;
import com.challenge.notifications.config.NotificationConfiguration;
import com.challenge.notifications.provider.email.EmailProvider;
import com.challenge.notifications.provider.push.PushProvider;
import com.challenge.notifications.provider.sms.SmsProvider;
import com.challenge.notifications.resolver.WeightedProviderResolver;

public final class NotificationServiceFactory {

   public static NotificationService create(final NotificationConfiguration configuration) {

      var emailResolver =
            new WeightedProviderResolver<>(
                  configuration.emailProviders(),
                  EmailRequest::provider,
                  EmailProvider::type);

      var smsResolver =
            new WeightedProviderResolver<>(
                  configuration.smsProviders(),
                  SmsRequest::provider,
                  SmsProvider::type);

      var pushResolver =
            new WeightedProviderResolver<>(
                  configuration.pushProviders(),
                  PushRequest::provider,
                  PushProvider::type);

      return new NotificationDispatcher(
            List.of(
                  new EmailChannelService(emailResolver),
                  new SmsChannelService(smsResolver),
                  new PushChannelService(pushResolver)
            ));
   }

   private NotificationServiceFactory() {
   }

}