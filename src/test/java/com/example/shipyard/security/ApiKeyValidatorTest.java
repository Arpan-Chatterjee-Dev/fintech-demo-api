package com.example.shipyard.security;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ApiKeyValidatorTest {
//Test class
    @Test
    void isConfiguredRejectsNullBlankAndShortKeys() {
        assertFalse(ApiKeyValidator.isConfigured(null));
        assertFalse(ApiKeyValidator.isConfigured(""));
        assertFalse(ApiKeyValidator.isConfigured("        "));
        assertFalse(ApiKeyValidator.isConfigured("1234567"));
        assertFalse(ApiKeyValidator.isConfigured("   1234567   "));
    }

    @Test
    void isConfiguredAcceptsKeysWithAtLeastEightCharacters() {
        assertTrue(ApiKeyValidator.isConfigured("12345678"));
        assertTrue(ApiKeyValidator.isConfigured("sk_live_123456789"));
    }

    @Test
    void requireConfiguredReturnsValidKey() {
        String key = "valid-key-123";
        assertEquals(key, ApiKeyValidator.requireConfigured(key));
    }

    @Test
    void requireConfiguredThrowsForShortKey() {
        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> ApiKeyValidator.requireConfigured("short")
        );
        assertEquals("Partner API key is not configured", ex.getMessage());
    }
}
