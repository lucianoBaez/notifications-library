package com.challenge.notifications.provider.sms;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.channel.sms.SmsRequest;

public interface SmsProvider {
   NotificationResult send(SmsRequest request);
}
