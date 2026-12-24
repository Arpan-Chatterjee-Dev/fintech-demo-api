package com.example.shipyard.security;

/** Minimal validation helper; real deployments should use a secret manager. */
public final class ApiKeyValidator {
    private ApiKeyValidator() {
    }
    /**
     * Checks that an API key is present and not blank.
     *
     * @param apiKey the key to check, may be null
     * @return true if the key is non-null and has a non-whitespace character
     */
    public static boolean isConfigured(String apiKey) {
        return apiKey != null && !apiKey.isBlank();
    }

    public static String requireConfigured(String apiKey) {
        if (!isConfigured(apiKey)) {
            throw new IllegalStateException("Partner API key is not configured");
        }
        return apiKey;
    }
}