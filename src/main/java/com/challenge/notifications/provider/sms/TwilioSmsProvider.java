package com.challenge.notifications.provider.sms;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.channel.sms.SmsRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TwilioSmsProvider implements SmsProvider {

   private final String accountSid;
   private final String authToken;

   public TwilioSmsProvider(final String accountSid, final String authToken) {
      this.accountSid = accountSid;
      this.authToken = authToken;
   }

   @Override
   public SmsProviderType type() {
      return SmsProviderType.TWILIO;
   }

   @Override
   public NotificationResult send(final SmsRequest request) {

      log.info("[Twilio] Sending SMS to {}", request.phoneNumber());
      log.info("[Twilio] Message: {}", request.message());

      return new NotificationResult(
            true,
            "SMS sent successfully.",
            "Twilio");
   }
}
