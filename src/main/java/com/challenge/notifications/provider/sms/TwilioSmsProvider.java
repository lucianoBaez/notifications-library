package com.challenge.notifications.provider.sms;

import com.challenge.notifications.api.NotificationResult;
import com.challenge.notifications.channel.sms.SmsRequest;

public class TwilioSmsProvider implements SmsProvider {

   private final String accountSid;
   private final String authToken;

   public TwilioSmsProvider(final String accountSid, final String authToken) {
      this.accountSid = accountSid;
      this.authToken = authToken;
   }

   @Override
   public NotificationResult send(final SmsRequest request) {

      System.out.printf(
            "[Twilio] Sending SMS to %s%nMessage: %s%n",
            request.phoneNumber(),
            request.message());

      return new NotificationResult(
            true,
            "SMS sent successfully.",
            "Twilio");
   }
}
