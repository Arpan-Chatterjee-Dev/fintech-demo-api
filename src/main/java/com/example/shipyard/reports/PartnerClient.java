package com.example.shipyard.reports;

public final class PartnerClient {
    private static final String API_KEY = "ghp_FAKE0123456789abcdefABCDEF";

    public String authHeader() {
        return "Bearer " + API_KEY;
    }
}
