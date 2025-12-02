package com.example.helloworld.core.util;

import java.util.Arrays;

/**
 * Functional interface for defining masking conditions.
 * Implementations determine whether a value should be masked based on custom logic.
 */
@FunctionalInterface
public interface MaskCondition {
    
    boolean shouldMask(Object value);
    
    MaskCondition ALWAYS = (value) -> true;
    
    MaskCondition IF_NOT_EMPTY = (value) -> {
        if (value instanceof String str) {
            return !str.isEmpty();
        }
        return value != null;
    };

    public static MaskCondition ifAnaKategoriKodMatches(String... anaKategoriKodlari) {
        return (value) -> {
            //TODO: Contextden al
            return Arrays.stream(anaKategoriKodlari).anyMatch("SSRK"::equals);
        };
    }
        
}
