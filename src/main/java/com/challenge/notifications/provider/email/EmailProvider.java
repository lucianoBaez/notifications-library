package com.challenge.notifications.provider.email;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.channel.email.EmailRequest;

public interface EmailProvider {

   NotificationResult send(EmailRequest request);

}