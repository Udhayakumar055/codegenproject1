package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FgTrdBillIrmDTO {

    private String irmNumber;

    private String adCode;

    private Long irmAmt;

    private Long irmOsAmt;

    private String irmCcy;

    private java.time.LocalDateTime remittanceDate;

    private String ieCode;

    private String remitterName;

    public String getIrmNumber() {
        return irmNumber;
    }

    public void setIrmNumber(String irmNumber) {
        this.irmNumber = irmNumber;
    }

    public String getAdCode() {
        return adCode;
    }

    public void setAdCode(String adCode) {
        this.adCode = adCode;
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

    public String getIrmCcy() {
        return irmCcy;
    }

    public void setIrmCcy(String irmCcy) {
        this.irmCcy = irmCcy;
    }

    public java.time.LocalDateTime getRemittanceDate() {
        return remittanceDate;
    }

    public void setRemittanceDate(java.time.LocalDateTime remittanceDate) {
        this.remittanceDate = remittanceDate;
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

    public static class Builder {

        private FgTrdBillIrmDTO instance = new FgTrdBillIrmDTO();;

        public Builder irmNumber(String irmNumber) {
            instance.setIrmNumber(irmNumber);
            return this;
        }

        public Builder adCode(String adCode) {
            instance.setAdCode(adCode);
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

        public Builder irmCcy(String irmCcy) {
            instance.setIrmCcy(irmCcy);
            return this;
        }

        public Builder remittanceDate(java.time.LocalDateTime remittanceDate) {
            instance.setRemittanceDate(remittanceDate);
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

        public FgTrdBillIrmDTO build() {
            return instance;
        }
    }
}
