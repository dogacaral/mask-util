package com.example.helloworld.domain.util;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

class DomainRegexRulesTest {

    @Test
    void maskTcKimlik_shouldShowFirst3AndLast2Digits() {
        String input = "12345678901";
        
        String result = input.replaceAll(
            DomainRegexRules.MASK_TC_KIMLIK.getFind(),
            DomainRegexRules.MASK_TC_KIMLIK.getReplace()
        );
        
        assertThat(result).startsWith("123");
        assertThat(result).endsWith("01");
        assertThat(result).contains("*");
    }

    @Test
    void maskTcKimlik_withDifferentLengths_shouldWork() {
        String input = "1234567890123";
        
        String result = input.replaceAll(
            DomainRegexRules.MASK_TC_KIMLIK.getFind(),
            DomainRegexRules.MASK_TC_KIMLIK.getReplace()
        );
        
        assertThat(result).startsWith("123");
        assertThat(result).endsWith("23");
    }

    @Test
    void allRules_shouldNotBeNull() {
        assertThat(DomainRegexRules.MASK_TC_KIMLIK).isNotNull();
    }

    @Test
    void allRules_shouldHaveValidFindPatterns() {
        assertThat(DomainRegexRules.MASK_TC_KIMLIK.getFind()).isNotEmpty();
    }

    @Test
    void allRules_shouldHaveValidReplacePatterns() {
        assertThat(DomainRegexRules.MASK_TC_KIMLIK.getReplace()).isNotEmpty();
    }
}
