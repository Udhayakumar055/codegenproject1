package com.bsit.codegeneration.dto;

public class GfpfDTO {

    private String ieCode;

    private String cif;

    public String getIeCode() {
        return ieCode;
    }

    public void setIeCode(String ieCode) {
        this.ieCode = ieCode;
    }

    public String getCif() {
        return cif;
    }

    public void setCif(String cif) {
        this.cif = cif;
    }

    public static class Builder {

        private GfpfDTO instance = new GfpfDTO();;

        public Builder ieCode(String ieCode) {
            instance.setIeCode(ieCode);
            return this;
        }

        public Builder cif(String cif) {
            instance.setCif(cif);
            return this;
        }

        public GfpfDTO build() {
            return instance;
        }
    }
}
