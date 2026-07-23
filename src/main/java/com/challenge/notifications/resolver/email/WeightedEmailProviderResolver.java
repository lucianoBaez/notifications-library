package com.challenge.notifications.resolver.email;

import com.challenge.notifications.api.NotificationException;
import com.challenge.notifications.channel.email.EmailRequest;
import com.challenge.notifications.config.ProviderConfiguration;
import com.challenge.notifications.provider.email.EmailProvider;
import com.challenge.notifications.provider.email.EmailProviderType;

import java.util.List;
import java.util.Random;

public class WeightedEmailProviderResolver implements EmailProviderResolver {

   private final List<ProviderConfiguration<EmailProvider>> providers;

   private final Random random;

   public WeightedEmailProviderResolver(final List<ProviderConfiguration<EmailProvider>> providers) {
      this(providers, new Random());
   }

   WeightedEmailProviderResolver(final List<ProviderConfiguration<EmailProvider>> providers, final Random random) {

      if (providers == null || providers.isEmpty()) {
         throw new IllegalArgumentException("At least one provider must be configured.");
      }

      this.providers = List.copyOf(providers);
      this.random = random;
   }

   @Override
   public EmailProvider resolve(final EmailRequest request) {
      if (request.provider() != null) {
         return resolveByType(request.provider());
      }

      return resolveByWeight();
   }

   private EmailProvider resolveByType(final EmailProviderType providerType) {

      return providers.stream()
                      .map(ProviderConfiguration::provider)
                      .filter(provider -> provider.type() == providerType)
                      .findFirst()
                      .orElseThrow(() -> new NotificationException(
                            "Email provider '%s' is not configured."
                                  .formatted(providerType)));
   }

   private EmailProvider resolveByWeight() {

      final int totalWeight = providers.stream()
                                       .mapToInt(ProviderConfiguration::weight)
                                       .sum();

      final int randomValue = random.nextInt(totalWeight);

      int accumulatedWeight = 0;

      for (ProviderConfiguration<EmailProvider> configuration : providers) {

         accumulatedWeight += configuration.weight();

         if (randomValue < accumulatedWeight) {
            return configuration.provider();
         }
      }

      throw new NotificationException("Unable to resolve an email provider.");
   }

}