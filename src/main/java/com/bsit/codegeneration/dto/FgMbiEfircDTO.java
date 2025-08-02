package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FgMbiEfircDTO {

    private String fircNumber;

    private String adCode;

    private Long fircAmt;

    private Long fircUtilAmt;

    private Long fircOsAmt;

    private String fircCcy;

    private java.time.LocalDateTime fircDate;

    private String ieCode;

    private String remitterName;

    private String remitterCountry;

    private String remitBankCountry;

    public String getFircNumber() {
        return fircNumber;
    }

    public void setFircNumber(String fircNumber) {
        this.fircNumber = fircNumber;
    }

    public String getAdCode() {
        return adCode;
    }

    public void setAdCode(String adCode) {
        this.adCode = adCode;
    }

    public Long getFircAmt() {
        return fircAmt;
    }

    public void setFircAmt(Long fircAmt) {
        this.fircAmt = fircAmt;
    }

    public Long getFircUtilAmt() {
        return fircUtilAmt;
    }

    public void setFircUtilAmt(Long fircUtilAmt) {
        this.fircUtilAmt = fircUtilAmt;
    }

    public Long getFircOsAmt() {
        return fircOsAmt;
    }

    public void setFircOsAmt(Long fircOsAmt) {
        this.fircOsAmt = fircOsAmt;
    }

    public String getFircCcy() {
        return fircCcy;
    }

    public void setFircCcy(String fircCcy) {
        this.fircCcy = fircCcy;
    }

    public java.time.LocalDateTime getFircDate() {
        return fircDate;
    }

    public void setFircDate(java.time.LocalDateTime fircDate) {
        this.fircDate = fircDate;
    }

    public String getIeCode() {
        return ieCode;
    }

    public void setIeCode(String ieCode) {
        this.ieCode = ieCode;
    }

    public String getRemitterName() {
        return remitterName;
    }

    public void setRemitterName(String remitterName) {
        this.remitterName = remitterName;
    }

    public String getRemitterCountry() {
        return remitterCountry;
    }

    public void setRemitterCountry(String remitterCountry) {
        this.remitterCountry = remitterCountry;
    }

    public String getRemitBankCountry() {
        return remitBankCountry;
    }

    public void setRemitBankCountry(String remitBankCountry) {
        this.remitBankCountry = remitBankCountry;
    }

    public static class Builder {

        private FgMbiEfircDTO instance = new FgMbiEfircDTO();;

        public Builder fircNumber(String fircNumber) {
            instance.setFircNumber(fircNumber);
            return this;
        }

        public Builder adCode(String adCode) {
            instance.setAdCode(adCode);
            return this;
        }

        public Builder fircAmt(Long fircAmt) {
            instance.setFircAmt(fircAmt);
            return this;
        }

        public Builder fircUtilAmt(Long fircUtilAmt) {
            instance.setFircUtilAmt(fircUtilAmt);
            return this;
        }

        public Builder fircOsAmt(Long fircOsAmt) {
            instance.setFircOsAmt(fircOsAmt);
            return this;
        }

        public Builder fircCcy(String fircCcy) {
            instance.setFircCcy(fircCcy);
            return this;
        }

        public Builder fircDate(java.time.LocalDateTime fircDate) {
            instance.setFircDate(fircDate);
            return this;
        }

        public Builder ieCode(String ieCode) {
            instance.setIeCode(ieCode);
            return this;
        }

        public Builder remitterName(String remitterName) {
            instance.setRemitterName(remitterName);
            return this;
        }

        public Builder remitterCountry(String remitterCountry) {
            instance.setRemitterCountry(remitterCountry);
            return this;
        }

        public Builder remitBankCountry(String remitBankCountry) {
            instance.setRemitBankCountry(remitBankCountry);
            return this;
        }

        public FgMbiEfircDTO build() {
            return instance;
        }
    }
}
