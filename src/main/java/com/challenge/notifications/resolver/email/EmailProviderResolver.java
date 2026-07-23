package com.challenge.notifications.resolver.email;

import com.challenge.notifications.channel.email.EmailRequest;
import com.challenge.notifications.provider.email.EmailProvider;

public interface EmailProviderResolver {

   EmailProvider resolve(EmailRequest request);

}