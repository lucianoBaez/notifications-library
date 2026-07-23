package com.challenge.notifications.config;

import com.challenge.notifications.provider.Provider;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProviderConfigurationTest {

    private final Provider dummyProvider = new Provider() {};

    @Test
    void shouldCreateValidConfiguration() {
        var config = new ProviderConfiguration<>(dummyProvider, 80);
        assertEquals(dummyProvider, config.provider());
        assertEquals(80, config.weight());
    }

    @Test
    void shouldThrowWhenProviderIsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProviderConfiguration<>(null, 80));
    }

    @Test
    void shouldThrowWhenWeightIsZero() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProviderConfiguration<>(dummyProvider, 0));
    }

    @Test
    void shouldThrowWhenWeightIsNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProviderConfiguration<>(dummyProvider, -5));
    }
}

