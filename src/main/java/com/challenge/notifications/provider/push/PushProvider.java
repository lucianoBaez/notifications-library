package com.challenge.notifications.provider.push;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.channel.push.PushRequest;
import com.challenge.notifications.provider.Provider;

public interface PushProvider extends Provider {

   PushProviderType type();

   NotificationResult send(PushRequest request);
}
