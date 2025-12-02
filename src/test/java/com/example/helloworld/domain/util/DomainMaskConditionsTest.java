package com.example.helloworld.domain.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;

import com.example.helloworld.core.util.MaskCondition;

class DomainMaskConditionsTest {

    @Test
    void ifContains_withMatchingSubstring_shouldReturnTrue() {
        MaskCondition condition = DomainMaskConditions.ifContains("secret");
        
        assertThat(condition.shouldMask("This is a secret message")).isTrue();
        assertThat(condition.shouldMask("secret")).isTrue();
        assertThat(condition.shouldMask("The secret is here")).isTrue();
    }

    @Test
    void ifContains_withoutMatchingSubstring_shouldReturnFalse() {
        MaskCondition condition = DomainMaskConditions.ifContains("secret");
        
        assertThat(condition.shouldMask("This is a normal message")).isFalse();
        assertThat(condition.shouldMask("")).isFalse();
    }

    @Test
    void ifContains_isCaseSensitive() {
        MaskCondition condition = DomainMaskConditions.ifContains("secret");
        
        assertThat(condition.shouldMask("SECRET")).isFalse();
        assertThat(condition.shouldMask("Secret")).isFalse();
    }

    @Test
    void ifContains_withNonStringValue_shouldReturnFalse() {
        MaskCondition condition = DomainMaskConditions.ifContains("test");
        
        assertThat(condition.shouldMask(123)).isFalse();
        assertThat(condition.shouldMask(null)).isFalse();
        assertThat(condition.shouldMask(new Object())).isFalse();
    }

    @Test
    void ifContains_withNullSubstring_shouldThrowException() {
        assertThatThrownBy(() -> DomainMaskConditions.ifContains(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Substring cannot be null");
    }

    @Test
    void ifContainsOneOf_withSingleMatch_shouldReturnTrue() {
        MaskCondition condition = DomainMaskConditions.ifContainsOneOf("password", "secret", "confidential");
        
        assertThat(condition.shouldMask("Enter your password")).isTrue();
        assertThat(condition.shouldMask("This is secret")).isTrue();
        assertThat(condition.shouldMask("confidential data")).isTrue();
    }

    @Test
    void ifContainsOneOf_withMultipleMatches_shouldReturnTrue() {
        MaskCondition condition = DomainMaskConditions.ifContainsOneOf("password", "secret");
        
        assertThat(condition.shouldMask("password and secret")).isTrue();
    }

    @Test
    void ifContainsOneOf_withNoMatch_shouldReturnFalse() {
        MaskCondition condition = DomainMaskConditions.ifContainsOneOf("password", "secret", "confidential");
        
        assertThat(condition.shouldMask("This is normal data")).isFalse();
        assertThat(condition.shouldMask("")).isFalse();
    }

    @Test
    void ifContainsOneOf_withSingleSubstring_shouldWork() {
        MaskCondition condition = DomainMaskConditions.ifContainsOneOf("test");
        
        assertThat(condition.shouldMask("test data")).isTrue();
        assertThat(condition.shouldMask("data")).isFalse();
    }

    @Test
    void ifContainsOneOf_withNullArray_shouldThrowException() {
        assertThatThrownBy(() -> DomainMaskConditions.ifContainsOneOf((String[]) null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("At least one substring must be provided");
    }

    @Test
    void ifContainsOneOf_withEmptyArray_shouldThrowException() {
        assertThatThrownBy(() -> DomainMaskConditions.ifContainsOneOf())
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("At least one substring must be provided");
    }

    @Test
    void ifContainsOneOf_withNullElement_shouldThrowException() {
        assertThatThrownBy(() -> DomainMaskConditions.ifContainsOneOf("test", null, "data"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Substring cannot be null");
    }

    @Test
    void ifContainsOneOf_isCaseSensitive() {
        MaskCondition condition = DomainMaskConditions.ifContainsOneOf("secret", "password");
        
        assertThat(condition.shouldMask("SECRET")).isFalse();
        assertThat(condition.shouldMask("PASSWORD")).isFalse();
        assertThat(condition.shouldMask("secret")).isTrue();
    }

    @Test
    void ifContainsOneOf_withNonStringValue_shouldReturnFalse() {
        MaskCondition condition = DomainMaskConditions.ifContainsOneOf("test", "data");
        
        assertThat(condition.shouldMask(123)).isFalse();
        assertThat(condition.shouldMask(null)).isFalse();
    }

    @Test
    void sigortaSirketi_shouldNotMatchStringWithoutOrld() {
        assertThat(DomainMaskConditions.SIGORTA_SIRKETI.shouldMask("Hello Earth")).isFalse();
        assertThat(DomainMaskConditions.SIGORTA_SIRKETI.shouldMask("test")).isFalse();
    }

    @Test
    void sigortaSirketi_withNonStringValue_shouldReturnFalse() {
        assertThat(DomainMaskConditions.SIGORTA_SIRKETI.shouldMask(123)).isFalse();
        assertThat(DomainMaskConditions.SIGORTA_SIRKETI.shouldMask(null)).isFalse();
    }
}
