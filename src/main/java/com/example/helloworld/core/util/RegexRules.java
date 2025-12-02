package com.example.helloworld.core.util;

public final class RegexRules {
    
    // Private constructor to prevent instantiation
    private RegexRules() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /**
     * Masks all characters with asterisks (shows length).
     * Example: "HelloWorld" -> "**********"
     */
    public static final RegexRule MASK_ALL = new RegexRule(".", "*");

    public static final RegexRule EMPTY_STR = new RegexRule(".", "");
    
    /**
     * Shows only the first 3 characters, masks the rest with asterisks.
     * Example: "HelloWorld" -> "Hel*******"
     */
    public static final RegexRule SHOW_FIRST_3 = new RegexRule("^(.{3})(.*)$", "$1" + "*".repeat(7));
    
    /**
     * Shows first and last character, masks everything in between.
     * Example: "HelloWorld" -> "H********d"
     */
    public static final RegexRule SHOW_FIRST_LAST = new RegexRule(
        "^(.)(.*)(.{1})$", 
        "$1********$3"
    );
}
