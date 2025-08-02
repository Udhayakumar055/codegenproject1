package com.bsit.codegeneration.dto;

public class FgApplicationPropertiesDemoDTO {

    private String key;

    private String value;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public static class Builder {

        private FgApplicationPropertiesDemoDTO instance = new FgApplicationPropertiesDemoDTO();;

        public Builder key(String key) {
            instance.setKey(key);
            return this;
        }

        public Builder value(String value) {
            instance.setValue(value);
            return this;
        }

        public FgApplicationPropertiesDemoDTO build() {
            return instance;
        }
    }
}
