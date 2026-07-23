package com.challenge.notifications.resolver;

import com.challenge.notifications.provider.Provider;

public interface ProviderResolver<P extends Provider, R> {
   P resolve(R request);
}
