package com.example.helloworld.core.util;

/**
 * Represents a regex find and replace rule for masking.
 */
public class RegexRule {
    
    private final String find;
    private final String replace;
    
    public RegexRule(String find, String replace) {
        if (find == null) {
            throw new IllegalArgumentException("Find pattern cannot be null");
        }
        if (replace == null) {
            throw new IllegalArgumentException("Replace pattern cannot be null");
        }
        this.find = find;
        this.replace = replace;
    }
    
    public String getFind() {
        return find;
    }
    
    public String getReplace() {
        return replace;
    }
    
    @Override
    public String toString() {
        return "RegexRule{find='" + find + "', replace='" + replace + "'}";
    }
}
