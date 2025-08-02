package com.bsit.codegeneration.dto;

public class FgLocalizationDTO {

    private String locType;

    private String locKey;

    private String locale;

    private String locValue;

    private Long ID;

    public String getLocType() {
        return locType;
    }

    public void setLocType(String locType) {
        this.locType = locType;
    }

    public String getLocKey() {
        return locKey;
    }

    public void setLocKey(String locKey) {
        this.locKey = locKey;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getLocValue() {
        return locValue;
    }

    public void setLocValue(String locValue) {
        this.locValue = locValue;
    }

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public static class Builder {

        private FgLocalizationDTO instance = new FgLocalizationDTO();;

        public Builder locType(String locType) {
            instance.setLocType(locType);
            return this;
        }

        public Builder locKey(String locKey) {
            instance.setLocKey(locKey);
            return this;
        }

        public Builder locale(String locale) {
            instance.setLocale(locale);
            return this;
        }

        public Builder locValue(String locValue) {
            instance.setLocValue(locValue);
            return this;
        }

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public FgLocalizationDTO build() {
            return instance;
        }
    }
}
