package com.example.helloworld.core.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;

class MaskUtilTest {

    @Test
    void nullify_withAlwaysCondition_shouldReturnNull() {
        Object result = MaskUtil.nullify("SensitiveData", MaskCondition.ALWAYS);
        
        assertThat(result).isNull();
    }

    @Test
    void nullify_withConditionNotMet_shouldReturnOriginalValue() {
        String value = "Data";
        MaskCondition neverMask = (v) -> false;
        
        Object result = MaskUtil.nullify(value, neverMask);
        
        assertThat(result).isEqualTo(value);
    }

    @Test
    void nullify_withNullValue_shouldReturnNull() {
        Object result = MaskUtil.nullify(null, MaskCondition.ALWAYS);
        
        assertThat(result).isNull();
    }

    @Test
    void nullify_withNullCondition_shouldThrowException() {
        assertThatThrownBy(() -> MaskUtil.nullify("test", null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Condition cannot be null");
    }

    @Test
    void nullify_convenienceMethod_shouldUseAlwaysCondition() {
        Object result = MaskUtil.nullify("SensitiveData");
        
        assertThat(result).isNull();
    }

    @Test
    void mask_withAlwaysCondition_shouldApplyRegexRule() {
        RegexRule rule = new RegexRule("World", "****");
        
        String result = MaskUtil.mask("Hello World", rule, MaskCondition.ALWAYS);
        
        assertThat(result).isEqualTo("Hello ****");
    }

    @Test
    void mask_withConditionNotMet_shouldReturnOriginalValue() {
        RegexRule rule = new RegexRule("World", "****");
        MaskCondition neverMask = (v) -> false;
        
        String result = MaskUtil.mask("Hello World", rule, neverMask);
        
        assertThat(result).isEqualTo("Hello World");
    }

    @Test
    void mask_withNullValue_shouldReturnNull() {
        RegexRule rule = new RegexRule(".", "*");
        
        String result = MaskUtil.mask(null, rule, MaskCondition.ALWAYS);
        
        assertThat(result).isNull();
    }

    @Test
    void mask_withNullRule_shouldThrowException() {
        assertThatThrownBy(() -> MaskUtil.mask("test", null, MaskCondition.ALWAYS))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("RegexRule cannot be null");
    }

    @Test
    void mask_withNullCondition_shouldThrowException() {
        RegexRule rule = new RegexRule(".", "*");
        
        assertThatThrownBy(() -> MaskUtil.mask("test", rule, null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Condition cannot be null");
    }

    @Test
    void mask_convenienceMethod_shouldUseAlwaysCondition() {
        RegexRule rule = new RegexRule("World", "****");
        
        String result = MaskUtil.mask("Hello World", rule);
        
        assertThat(result).isEqualTo("Hello ****");
    }

    @Test
    void mask_withComplexRegex_shouldMaskCorrectly() {
        RegexRule showFirst3 = new RegexRule("^(.{3})(.*)$", "$1***");
        
        String result = MaskUtil.mask("HelloWorld", showFirst3, MaskCondition.ALWAYS);
        
        assertThat(result).startsWith("Hel***");
    }

    @Test
    void mask_withIntegerValue_shouldConvertToStringAndMask() {
        RegexRule maskAll = new RegexRule(".", "*");
        
        String result = MaskUtil.mask(12345, maskAll, MaskCondition.ALWAYS);
        
        assertThat(result).isEqualTo("*****");
    }

    @Test
    void mask_withIfNotEmptyCondition_shouldMaskNonEmptyString() {
        RegexRule rule = new RegexRule(".", "*");
        
        String result = MaskUtil.mask("test", rule, MaskCondition.IF_NOT_EMPTY);
        
        assertThat(result).isEqualTo("****");
    }

    @Test
    void mask_withIfNotEmptyCondition_shouldNotMaskEmptyString() {
        RegexRule rule = new RegexRule(".", "*");
        
        String result = MaskUtil.mask("", rule, MaskCondition.IF_NOT_EMPTY);
        
        assertThat(result).isEmpty();
    }
}
