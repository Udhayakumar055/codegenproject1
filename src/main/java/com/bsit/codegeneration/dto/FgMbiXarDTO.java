package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FgMbiXarDTO {

    private String irmNo;

    private java.time.LocalDateTime irmDate;

    private String adCode;

    private String irmCcy;

    private Long irmAmt;

    private Long irmOsAmt;

    private Long irmUtilAmt;

    private String ieCode;

    private String remitterName;

    private String remitterCountry;

    private String remitBankCountry;

    private String purposeOfRemittance;

    public String getIrmNo() {
        return irmNo;
    }

    public void setIrmNo(String irmNo) {
        this.irmNo = irmNo;
    }

    public java.time.LocalDateTime getIrmDate() {
        return irmDate;
    }

    public void setIrmDate(java.time.LocalDateTime irmDate) {
        this.irmDate = irmDate;
    }

    public String getAdCode() {
        return adCode;
    }

    public void setAdCode(String adCode) {
        this.adCode = adCode;
    }

    public String getIrmCcy() {
        return irmCcy;
    }

    public void setIrmCcy(String irmCcy) {
        this.irmCcy = irmCcy;
    }

    public Long getIrmAmt() {
        return irmAmt;
    }

    public void setIrmAmt(Long irmAmt) {
        this.irmAmt = irmAmt;
    }

    public Long getIrmOsAmt() {
        return irmOsAmt;
    }

    public void setIrmOsAmt(Long irmOsAmt) {
        this.irmOsAmt = irmOsAmt;
    }

    public Long getIrmUtilAmt() {
        return irmUtilAmt;
    }

    public void setIrmUtilAmt(Long irmUtilAmt) {
        this.irmUtilAmt = irmUtilAmt;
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

    public String getPurposeOfRemittance() {
        return purposeOfRemittance;
    }

    public void setPurposeOfRemittance(String purposeOfRemittance) {
        this.purposeOfRemittance = purposeOfRemittance;
    }

    public static class Builder {

        private FgMbiXarDTO instance = new FgMbiXarDTO();;

        public Builder irmNo(String irmNo) {
            instance.setIrmNo(irmNo);
            return this;
        }

        public Builder irmDate(java.time.LocalDateTime irmDate) {
            instance.setIrmDate(irmDate);
            return this;
        }

        public Builder adCode(String adCode) {
            instance.setAdCode(adCode);
            return this;
        }

        public Builder irmCcy(String irmCcy) {
            instance.setIrmCcy(irmCcy);
            return this;
        }

        public Builder irmAmt(Long irmAmt) {
            instance.setIrmAmt(irmAmt);
            return this;
        }

        public Builder irmOsAmt(Long irmOsAmt) {
            instance.setIrmOsAmt(irmOsAmt);
            return this;
        }

        public Builder irmUtilAmt(Long irmUtilAmt) {
            instance.setIrmUtilAmt(irmUtilAmt);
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

        public Builder purposeOfRemittance(String purposeOfRemittance) {
            instance.setPurposeOfRemittance(purposeOfRemittance);
            return this;
        }

        public FgMbiXarDTO build() {
            return instance;
        }
    }
}
