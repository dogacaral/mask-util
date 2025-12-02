package com.example.helloworld.domain.util;

import com.example.helloworld.core.util.MaskCondition;

/**
 * Utility class providing specialized masking conditions.
 * This class contains factory methods for creating domain-specific MaskCondition instances.
 */
public final class DomainMaskConditions {
    
    private DomainMaskConditions() {
        // Prevent instantiation of utility class
    }
    
    public static MaskCondition ifContains(String substring) {
        if (substring == null) {
            throw new IllegalArgumentException("Substring cannot be null");
        }
        return (value) -> {
            if (value instanceof String str) {
                return str.contains(substring);
            }
            return false;
        };
    }
    
    public static MaskCondition ifContainsOneOf(String... substrings) {
        if (substrings == null || substrings.length == 0) {
            throw new IllegalArgumentException("At least one substring must be provided");
        }
        for (String substring : substrings) {
            if (substring == null) {
                throw new IllegalArgumentException("Substring cannot be null");
            }
        }
        return (value) -> {
            if (value instanceof String str) {
                for (String substring : substrings) {
                    if (str.contains(substring)) {
                        return true;
                    }
                }
            }
            return false;
        };
    }

    public static final MaskCondition SIGORTA_SIRKETI = value -> value instanceof String str && str.contains("111");
}
