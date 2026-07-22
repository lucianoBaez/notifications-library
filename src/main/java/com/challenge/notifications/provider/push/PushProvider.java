package com.challenge.notifications.provider.push;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.channel.push.PushRequest;

public interface PushProvider {

   NotificationResult send(PushRequest request);
}
