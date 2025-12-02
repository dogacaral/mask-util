package com.example.helloworld.domain.util;

import com.example.helloworld.core.util.RegexRule;

/**
 * Contains domain-specific RegexRule constants for business-specific masking scenarios.
 * This class provides predefined rules tailored to the application's domain requirements.
 */
public final class DomainRegexRules {
    
    // Private constructor to prevent instantiation
    private DomainRegexRules() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    /**
     * Masks Turkish ID number (TC Kimlik No) - shows first 3 and last 2 digits.
     * Example: "12345678901" -> "123******01"
     */
    public static final RegexRule MASK_TC_KIMLIK = new RegexRule(
        "^(.{3})(.*)(.{2})$",
        "$1******$3"
    );
}
