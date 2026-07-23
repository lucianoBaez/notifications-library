package com.challenge.notifications.resolver;

import java.util.List;
import java.util.Random;
import java.util.function.Function;

import com.challenge.notifications.api.NotificationException;
import com.challenge.notifications.config.ProviderConfiguration;
import com.challenge.notifications.provider.Provider;

public class WeightedProviderResolver<P extends Provider, R, T> implements ProviderResolver<P, R> {

   private final List<ProviderConfiguration<P>> providers;

   private final Function<R, T> providerExtractor;

   private final Function<P, T> providerTypeExtractor;

   private final Random random;

   public WeightedProviderResolver(final List<ProviderConfiguration<P>> providers, final Function<R, T> providerExtractor, final Function<P, T> providerTypeExtractor) {
      this(providers, providerExtractor, providerTypeExtractor, new Random());
   }

   WeightedProviderResolver(final List<ProviderConfiguration<P>> providers, final Function<R, T> providerExtractor, final Function<P, T> providerTypeExtractor, final Random random) {

      if (providers == null || providers.isEmpty()) {
         throw new IllegalArgumentException("At least one provider must be configured.");
      }

      this.providers = List.copyOf(providers);
      this.providerExtractor = providerExtractor;
      this.providerTypeExtractor = providerTypeExtractor;
      this.random = random;
   }

   @Override
   public P resolve(final R request) {

      final T requestedProvider = providerExtractor.apply(request);

      if (requestedProvider != null) {
         return resolveByType(requestedProvider);
      }

      return resolveByWeight();
   }

   private P resolveByType(final T providerType) {
      return providers
            .stream()
            .map(ProviderConfiguration::provider)
            .filter(provider -> providerTypeExtractor.apply(provider).equals(providerType))
            .findFirst()
            .orElseThrow(() -> new NotificationException("Requested provider is not configured."));
   }

   private P resolveByWeight() {

      final int totalWeight = providers.stream().mapToInt(ProviderConfiguration::weight).sum();

      final int value = random.nextInt(totalWeight);

      int accumulated = 0;

      for (ProviderConfiguration<P> configuration : providers) {

         accumulated += configuration.weight();

         if (value < accumulated) {
            return configuration.provider();
         }
      }

      throw new NotificationException("Unable to resolve provider.");
   }

}