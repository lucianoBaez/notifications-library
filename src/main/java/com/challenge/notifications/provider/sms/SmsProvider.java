package com.challenge.notifications.provider.sms;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.channel.sms.SmsRequest;
import com.challenge.notifications.provider.Provider;

public interface SmsProvider extends Provider {
   SmsProviderType type();
   NotificationResult send(SmsRequest request);
}
