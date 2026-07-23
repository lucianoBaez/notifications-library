package com.challenge.notifications.provider.email;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.channel.email.EmailRequest;
import com.challenge.notifications.provider.Provider;

public interface EmailProvider extends Provider {

   EmailProviderType type();

   NotificationResult send(EmailRequest request);

}