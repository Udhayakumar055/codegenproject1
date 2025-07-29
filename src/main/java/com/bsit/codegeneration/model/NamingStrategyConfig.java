package com.bsit.codegeneration.model;

import java.util.List;

public class NamingStrategyConfig {
    private List<String> stripPrefixes;
    private boolean convertToCamelCase;
    private List<String> uppercaseAcronyms;

    public List<String> getStripPrefixes() {
        return stripPrefixes;
    }

    public void setStripPrefixes(List<String> stripPrefixes) {
        this.stripPrefixes = stripPrefixes;
    }

    public boolean isConvertToCamelCase() {
        return convertToCamelCase;
    }

    public void setConvertToCamelCase(boolean convertToCamelCase) {
        this.convertToCamelCase = convertToCamelCase;
    }

    public List<String> getUppercaseAcronyms() {
        return uppercaseAcronyms;
    }

    public void setUppercaseAcronyms(List<String> uppercaseAcronyms) {
        this.uppercaseAcronyms = uppercaseAcronyms;
    }
}
