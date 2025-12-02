package com.example.helloworld.core.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;

class RegexRuleTest {

    @Test
    void constructor_withValidParameters_shouldCreateRule() {
        RegexRule rule = new RegexRule("find", "replace");
        
        assertThat(rule.getFind()).isEqualTo("find");
        assertThat(rule.getReplace()).isEqualTo("replace");
    }

    @Test
    void constructor_withNullFind_shouldThrowException() {
        assertThatThrownBy(() -> new RegexRule(null, "replace"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Find pattern cannot be null");
    }

    @Test
    void constructor_withNullReplace_shouldThrowException() {
        assertThatThrownBy(() -> new RegexRule("find", null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Replace pattern cannot be null");
    }

    @Test
    void constructor_withEmptyStrings_shouldCreateRule() {
        RegexRule rule = new RegexRule("", "");
        
        assertThat(rule.getFind()).isEmpty();
        assertThat(rule.getReplace()).isEmpty();
    }

    @Test
    void toString_shouldReturnFormattedString() {
        RegexRule rule = new RegexRule("find", "replace");
        
        String result = rule.toString();
        
        assertThat(result).isEqualTo("RegexRule{find='find', replace='replace'}");
    }

    @Test
    void getFind_shouldReturnCorrectPattern() {
        RegexRule rule = new RegexRule("^(.{3})(.*)$", "$1***");
        
        assertThat(rule.getFind()).isEqualTo("^(.{3})(.*)$");
    }

    @Test
    void getReplace_shouldReturnCorrectReplacement() {
        RegexRule rule = new RegexRule("^(.{3})(.*)$", "$1***");
        
        assertThat(rule.getReplace()).isEqualTo("$1***");
    }

    @Test
    void regexRule_withComplexPattern_shouldBeCreated() {
        RegexRule rule = new RegexRule("(?<=.).(?=.*@)", "*");
        
        assertThat(rule).isNotNull();
        assertThat(rule.getFind()).isEqualTo("(?<=.).(?=.*@)");
        assertThat(rule.getReplace()).isEqualTo("*");
    }

    @Test
    void regexRule_appliedToString_shouldMaskCorrectly() {
        RegexRule rule = new RegexRule("World", "****");
        String input = "Hello World";
        
        String result = input.replaceAll(rule.getFind(), rule.getReplace());
        
        assertThat(result).isEqualTo("Hello ****");
    }

    @Test
    void regexRule_withDotPattern_shouldMaskAllCharacters() {
        RegexRule rule = new RegexRule(".", "*");
        String input = "test";
        
        String result = input.replaceAll(rule.getFind(), rule.getReplace());
        
        assertThat(result).isEqualTo("****");
    }
}
