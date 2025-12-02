package com.example.helloworld.core.util;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

class RegexRulesTest {

    @Test
    void maskAll_shouldMaskAllCharacters() {
        String input = "HelloWorld";
        
        String result = input.replaceAll(RegexRules.MASK_ALL.getFind(), RegexRules.MASK_ALL.getReplace());
        
        assertThat(result).isEqualTo("**********");
        assertThat(result).hasSize(input.length());
    }

    @Test
    void emptyStr_shouldRemoveAllCharacters() {
        String input = "HelloWorld";
        
        String result = input.replaceAll(RegexRules.EMPTY_STR.getFind(), RegexRules.EMPTY_STR.getReplace());
        
        assertThat(result).isEmpty();
    }

    @Test
    void showFirst3_shouldShowOnlyFirstThreeCharacters() {
        String input = "HelloWorld";
        
        String result = input.replaceAll(RegexRules.SHOW_FIRST_3.getFind(), RegexRules.SHOW_FIRST_3.getReplace());
        
        assertThat(result).startsWith("Hel");
        assertThat(result).contains("*");
    }

    @Test
    void showFirstLast_shouldShowOnlyFirstAndLastCharacter() {
        String input = "HelloWorld";
        
        String result = input.replaceAll(RegexRules.SHOW_FIRST_LAST.getFind(), RegexRules.SHOW_FIRST_LAST.getReplace());
        
        assertThat(result).startsWith("H");
        assertThat(result).endsWith("d");
        assertThat(result).contains("*");
    }

    @Test
    void maskAll_withEmptyString_shouldReturnEmpty() {
        String input = "";
        
        String result = input.replaceAll(RegexRules.MASK_ALL.getFind(), RegexRules.MASK_ALL.getReplace());
        
        assertThat(result).isEmpty();
    }

    @Test
    void maskAll_withSingleCharacter_shouldMaskToStar() {
        String input = "a";
        
        String result = input.replaceAll(RegexRules.MASK_ALL.getFind(), RegexRules.MASK_ALL.getReplace());
        
        assertThat(result).isEqualTo("*");
    }

    @Test
    void showFirst3_withShortString_shouldStillWork() {
        String input = "Hi";
        
        String result = input.replaceAll(RegexRules.SHOW_FIRST_3.getFind(), RegexRules.SHOW_FIRST_3.getReplace());
        
        assertThat(result).isNotEmpty();
    }

    @Test
    void allRules_shouldNotBeNull() {
        assertThat(RegexRules.MASK_ALL).isNotNull();
        assertThat(RegexRules.EMPTY_STR).isNotNull();
        assertThat(RegexRules.SHOW_FIRST_3).isNotNull();
        assertThat(RegexRules.SHOW_FIRST_LAST).isNotNull();
    }

    @Test
    void maskAll_withNumbers_shouldMaskNumbers() {
        String input = "12345";
        
        String result = input.replaceAll(RegexRules.MASK_ALL.getFind(), RegexRules.MASK_ALL.getReplace());
        
        assertThat(result).isEqualTo("*****");
    }

    @Test
    void maskAll_withSpecialCharacters_shouldMaskThem() {
        String input = "!@#$%";
        
        String result = input.replaceAll(RegexRules.MASK_ALL.getFind(), RegexRules.MASK_ALL.getReplace());
        
        assertThat(result).isEqualTo("*****");
    }
}
