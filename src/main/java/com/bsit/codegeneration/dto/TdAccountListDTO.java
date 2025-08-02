package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class TdAccountListDTO {

    private String applicantParty;

    private String accountName;

    private String tdAccount;

    private String accountNo;

    private Long liqDepositAmount;

    private Long maturityAmount;

    private String accountSchemeCode;

    private java.time.LocalDateTime startDate;

    private java.time.LocalDateTime liqMaturityDate;

    private String startDateDisplay;

    private String liqMaturityDateDisplay;

    private Long availableBalance;

    private java.time.LocalDateTime endDate;

    private String freezeedAccount;

    private Long lienAmount;

    private Long liqInterestRate;

    public String getApplicantParty() {
        return applicantParty;
    }

    public void setApplicantParty(String applicantParty) {
        this.applicantParty = applicantParty;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getTdAccount() {
        return tdAccount;
    }

    public void setTdAccount(String tdAccount) {
        this.tdAccount = tdAccount;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public Long getLiqDepositAmount() {
        return liqDepositAmount;
    }

    public void setLiqDepositAmount(Long liqDepositAmount) {
        this.liqDepositAmount = liqDepositAmount;
    }

    public Long getMaturityAmount() {
        return maturityAmount;
    }

    public void setMaturityAmount(Long maturityAmount) {
        this.maturityAmount = maturityAmount;
    }

    public String getAccountSchemeCode() {
        return accountSchemeCode;
    }

    public void setAccountSchemeCode(String accountSchemeCode) {
        this.accountSchemeCode = accountSchemeCode;
    }

    public java.time.LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(java.time.LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public java.time.LocalDateTime getLiqMaturityDate() {
        return liqMaturityDate;
    }

    public void setLiqMaturityDate(java.time.LocalDateTime liqMaturityDate) {
        this.liqMaturityDate = liqMaturityDate;
    }

    public String getStartDateDisplay() {
        return startDateDisplay;
    }

    public void setStartDateDisplay(String startDateDisplay) {
        this.startDateDisplay = startDateDisplay;
    }

    public String getLiqMaturityDateDisplay() {
        return liqMaturityDateDisplay;
    }

    public void setLiqMaturityDateDisplay(String liqMaturityDateDisplay) {
        this.liqMaturityDateDisplay = liqMaturityDateDisplay;
    }

    public Long getAvailableBalance() {
        return availableBalance;
    }

    public void setAvailableBalance(Long availableBalance) {
        this.availableBalance = availableBalance;
    }

    public java.time.LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(java.time.LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public String getFreezeedAccount() {
        return freezeedAccount;
    }

    public void setFreezeedAccount(String freezeedAccount) {
        this.freezeedAccount = freezeedAccount;
    }

    public Long getLienAmount() {
        return lienAmount;
    }

    public void setLienAmount(Long lienAmount) {
        this.lienAmount = lienAmount;
    }

    public Long getLiqInterestRate() {
        return liqInterestRate;
    }

    public void setLiqInterestRate(Long liqInterestRate) {
        this.liqInterestRate = liqInterestRate;
    }

    public static class Builder {

        private TdAccountListDTO instance = new TdAccountListDTO();;

        public Builder applicantParty(String applicantParty) {
            instance.setApplicantParty(applicantParty);
            return this;
        }

        public Builder accountName(String accountName) {
            instance.setAccountName(accountName);
            return this;
        }

        public Builder tdAccount(String tdAccount) {
            instance.setTdAccount(tdAccount);
            return this;
        }

        public Builder accountNo(String accountNo) {
            instance.setAccountNo(accountNo);
            return this;
        }

        public Builder liqDepositAmount(Long liqDepositAmount) {
            instance.setLiqDepositAmount(liqDepositAmount);
            return this;
        }

        public Builder maturityAmount(Long maturityAmount) {
            instance.setMaturityAmount(maturityAmount);
            return this;
        }

        public Builder accountSchemeCode(String accountSchemeCode) {
            instance.setAccountSchemeCode(accountSchemeCode);
            return this;
        }

        public Builder startDate(java.time.LocalDateTime startDate) {
            instance.setStartDate(startDate);
            return this;
        }

        public Builder liqMaturityDate(java.time.LocalDateTime liqMaturityDate) {
            instance.setLiqMaturityDate(liqMaturityDate);
            return this;
        }

        public Builder startDateDisplay(String startDateDisplay) {
            instance.setStartDateDisplay(startDateDisplay);
            return this;
        }

        public Builder liqMaturityDateDisplay(String liqMaturityDateDisplay) {
            instance.setLiqMaturityDateDisplay(liqMaturityDateDisplay);
            return this;
        }

        public Builder availableBalance(Long availableBalance) {
            instance.setAvailableBalance(availableBalance);
            return this;
        }

        public Builder endDate(java.time.LocalDateTime endDate) {
            instance.setEndDate(endDate);
            return this;
        }

        public Builder freezeedAccount(String freezeedAccount) {
            instance.setFreezeedAccount(freezeedAccount);
            return this;
        }

        public Builder lienAmount(Long lienAmount) {
            instance.setLienAmount(lienAmount);
            return this;
        }

        public Builder liqInterestRate(Long liqInterestRate) {
            instance.setLiqInterestRate(liqInterestRate);
            return this;
        }

        public TdAccountListDTO build() {
            return instance;
        }
    }
}
