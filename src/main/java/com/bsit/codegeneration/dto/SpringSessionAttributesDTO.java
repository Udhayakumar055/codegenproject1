package com.bsit.codegeneration.dto;

public class SpringSessionAttributesDTO {

    private SpringSessionDTO sessionPrimary;

    private String attributeName;

    private String attributeBytes;

    public SpringSessionDTO getSessionPrimary() {
        return sessionPrimary;
    }

    public void setSessionPrimary(SpringSessionDTO sessionPrimary) {
        this.sessionPrimary = sessionPrimary;
    }

    public String getAttributeName() {
        return attributeName;
    }

    public void setAttributeName(String attributeName) {
        this.attributeName = attributeName;
    }

    public String getAttributeBytes() {
        return attributeBytes;
    }

    public void setAttributeBytes(String attributeBytes) {
        this.attributeBytes = attributeBytes;
    }

    public static class Builder {

        private SpringSessionAttributesDTO instance = new SpringSessionAttributesDTO();;

        public Builder sessionPrimary(SpringSessionDTO sessionPrimary) {
            instance.setSessionPrimary(sessionPrimary);
            return this;
        }

        public Builder attributeName(String attributeName) {
            instance.setAttributeName(attributeName);
            return this;
        }

        public Builder attributeBytes(String attributeBytes) {
            instance.setAttributeBytes(attributeBytes);
            return this;
        }

        public SpringSessionAttributesDTO build() {
            return instance;
        }
    }
}
