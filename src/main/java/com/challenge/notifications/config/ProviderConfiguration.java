package com.challenge.notifications.config;

import com.challenge.notifications.provider.Provider;

public record ProviderConfiguration<T extends Provider>(T provider, int weight) {

   public ProviderConfiguration {

      if (provider == null) {
         throw new IllegalArgumentException("Provider cannot be null.");
      }

      if (weight <= 0) {
         throw new IllegalArgumentException("Weight must be greater than zero.");
      }
   }

}