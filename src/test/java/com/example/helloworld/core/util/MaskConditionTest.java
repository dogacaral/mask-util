package com.example.helloworld.core.util;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

class MaskConditionTest {

    @Test
    void always_shouldAlwaysReturnTrue() {
        assertThat(MaskCondition.ALWAYS.shouldMask("test")).isTrue();
        assertThat(MaskCondition.ALWAYS.shouldMask(null)).isTrue();
        assertThat(MaskCondition.ALWAYS.shouldMask(123)).isTrue();
        assertThat(MaskCondition.ALWAYS.shouldMask("")).isTrue();
    }

    @Test
    void ifNotEmpty_withNonEmptyString_shouldReturnTrue() {
        assertThat(MaskCondition.IF_NOT_EMPTY.shouldMask("test")).isTrue();
        assertThat(MaskCondition.IF_NOT_EMPTY.shouldMask("a")).isTrue();
    }

    @Test
    void ifNotEmpty_withEmptyString_shouldReturnFalse() {
        assertThat(MaskCondition.IF_NOT_EMPTY.shouldMask("")).isFalse();
    }

    @Test
    void ifNotEmpty_withNull_shouldReturnFalse() {
        assertThat(MaskCondition.IF_NOT_EMPTY.shouldMask(null)).isFalse();
    }

    @Test
    void ifNotEmpty_withNonStringValue_shouldReturnTrue() {
        assertThat(MaskCondition.IF_NOT_EMPTY.shouldMask(123)).isTrue();
        assertThat(MaskCondition.IF_NOT_EMPTY.shouldMask(new Object())).isTrue();
    }

    @Test
    void customCondition_shouldWorkAsExpected() {
        MaskCondition containsSecret = (value) -> {
            if (value instanceof String str) {
                return str.toLowerCase().contains("secret");
            }
            return false;
        };
        
        assertThat(containsSecret.shouldMask("This is a secret")).isTrue();
        assertThat(containsSecret.shouldMask("This is SECRET")).isTrue();
        assertThat(containsSecret.shouldMask("This is normal")).isFalse();
        assertThat(containsSecret.shouldMask(null)).isFalse();
    }
}
