package com.example.helloworld.core.util;

public final class MaskUtil {
    
    // Private constructor to prevent instantiation
    private MaskUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    /**
     * Nullifies the value if the condition is met.
     * 
     * @param val The value to potentially mask
     * @param condition The condition to evaluate
     * @return null if condition is met, otherwise the original value
     */
    public static Object nullify(Object val, MaskCondition condition) {
        if (condition == null) {
            throw new IllegalArgumentException("Condition cannot be null");
        }
        
        if (condition.shouldMask(val)) {
            return null;
        }
        return val;
    }
    
    /**
     * Applies regex find and replace transformation if the condition is met.
     * 
     * @param val The value to potentially mask
     * @param rule The regex rule to apply
     * @param condition The condition to evaluate
     * @return Transformed string if condition is met, otherwise the original value as string
     */
    public static String mask(Object val, RegexRule rule, MaskCondition condition) {
        if (rule == null) {
            throw new IllegalArgumentException("RegexRule cannot be null");
        }
        if (condition == null) {
            throw new IllegalArgumentException("Condition cannot be null");
        }
        
        if (val == null) {
            return null;
        }
        
        String strVal = val.toString();
        
        if (condition.shouldMask(val)) {
            return strVal.replaceAll(rule.getFind(), rule.getReplace());
        }
        
        return strVal;
    }
    
    public static String mask(Object val, RegexRule rule) {
        return mask(val, rule, MaskCondition.ALWAYS);
    }
    
    public static Object nullify(Object val) {
        return nullify(val, MaskCondition.ALWAYS);
    }
}
