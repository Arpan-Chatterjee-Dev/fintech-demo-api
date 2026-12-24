package com.example.shipyard.security;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
/** Unit tests for {@link ApiKeyValidator}: configured, missing and blank API keys. */
class ApiKeyValidatorTest {
    @Test
    void recognizesConfiguredKey() {
        assertTrue(ApiKeyValidator.isConfigured("demo-key-from-environment"));
    }

    @Test
    void rejectsMissingKey() {
        assertFalse(ApiKeyValidator.isConfigured(" "));
        assertThrows(IllegalStateException.class, () -> ApiKeyValidator.requireConfigured(null));
    }

    @Test
    void returnsConfiguredKeyWithoutChangingIt() {
        assertEquals("demo-key", ApiKeyValidator.requireConfigured("demo-key"));
    }
}