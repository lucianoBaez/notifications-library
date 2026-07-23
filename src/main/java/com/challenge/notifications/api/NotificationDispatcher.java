package com.challenge.notifications.api;

import com.challenge.notifications.model.NotificationChannel;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class NotificationDispatcher implements NotificationService {

   private final Map<NotificationChannel, ChannelNotificationService<?>> channelServices;

   public NotificationDispatcher(final List<ChannelNotificationService<?>> services) {

      this.channelServices = new EnumMap<>(NotificationChannel.class);

      services.forEach(service ->
            this.channelServices.put(service.channel(), service));
   }

   @Override
   public NotificationResult send(final NotificationRequest request) {

      if (request == null) {
         throw new NotificationException("Notification request cannot be null.");
      }

      final var service = this.channelServices.get(request.channel());

      if (service == null) {
         throw new NotificationException(
               "No notification service configured for channel: " + request.channel());
      }

      return dispatch(service, request);
   }

   // The cast is safe: each service is registered by its own channel() type,
   // so the service retrieved for request.channel() will always accept that request.
   @SuppressWarnings("unchecked")
   private <T extends NotificationRequest> NotificationResult dispatch(
         final ChannelNotificationService<T> service,
         final NotificationRequest request) {

      return service.send((T) request);
   }

}
