package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class TdMockDataDTO {

    private String bankID;

    private String accountName;

    private String tdAccountNo;

    private String tdAccTemp;

    private String cifID;

    private Long depositAmount;

    private Long maturityAmount;

    private java.time.LocalDateTime effectiveDate;

    private java.time.LocalDateTime maturityDate;

    private Long availableAmount;

    private java.time.LocalDateTime endDate;

    private Long interestRate;

    private String linkedAccount;

    private String branch;

    public String getBankID() {
        return bankID;
    }

    public void setBankID(String bankID) {
        this.bankID = bankID;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getTdAccountNo() {
        return tdAccountNo;
    }

    public void setTdAccountNo(String tdAccountNo) {
        this.tdAccountNo = tdAccountNo;
    }

    public String getTdAccTemp() {
        return tdAccTemp;
    }

    public void setTdAccTemp(String tdAccTemp) {
        this.tdAccTemp = tdAccTemp;
    }

    public String getCifID() {
        return cifID;
    }

    public void setCifID(String cifID) {
        this.cifID = cifID;
    }

    public Long getDepositAmount() {
        return depositAmount;
    }

    public void setDepositAmount(Long depositAmount) {
        this.depositAmount = depositAmount;
    }

    public Long getMaturityAmount() {
        return maturityAmount;
    }

    public void setMaturityAmount(Long maturityAmount) {
        this.maturityAmount = maturityAmount;
    }

    public java.time.LocalDateTime getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(java.time.LocalDateTime effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public java.time.LocalDateTime getMaturityDate() {
        return maturityDate;
    }

    public void setMaturityDate(java.time.LocalDateTime maturityDate) {
        this.maturityDate = maturityDate;
    }

    public Long getAvailableAmount() {
        return availableAmount;
    }

    public void setAvailableAmount(Long availableAmount) {
        this.availableAmount = availableAmount;
    }

    public java.time.LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(java.time.LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public Long getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Long interestRate) {
        this.interestRate = interestRate;
    }

    public String getLinkedAccount() {
        return linkedAccount;
    }

    public void setLinkedAccount(String linkedAccount) {
        this.linkedAccount = linkedAccount;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public static class Builder {

        private TdMockDataDTO instance = new TdMockDataDTO();;

        public Builder bankID(String bankID) {
            instance.setBankID(bankID);
            return this;
        }

        public Builder accountName(String accountName) {
            instance.setAccountName(accountName);
            return this;
        }

        public Builder tdAccountNo(String tdAccountNo) {
            instance.setTdAccountNo(tdAccountNo);
            return this;
        }

        public Builder tdAccTemp(String tdAccTemp) {
            instance.setTdAccTemp(tdAccTemp);
            return this;
        }

        public Builder cifID(String cifID) {
            instance.setCifID(cifID);
            return this;
        }

        public Builder depositAmount(Long depositAmount) {
            instance.setDepositAmount(depositAmount);
            return this;
        }

        public Builder maturityAmount(Long maturityAmount) {
            instance.setMaturityAmount(maturityAmount);
            return this;
        }

        public Builder effectiveDate(java.time.LocalDateTime effectiveDate) {
            instance.setEffectiveDate(effectiveDate);
            return this;
        }

        public Builder maturityDate(java.time.LocalDateTime maturityDate) {
            instance.setMaturityDate(maturityDate);
            return this;
        }

        public Builder availableAmount(Long availableAmount) {
            instance.setAvailableAmount(availableAmount);
            return this;
        }

        public Builder endDate(java.time.LocalDateTime endDate) {
            instance.setEndDate(endDate);
            return this;
        }

        public Builder interestRate(Long interestRate) {
            instance.setInterestRate(interestRate);
            return this;
        }

        public Builder linkedAccount(String linkedAccount) {
            instance.setLinkedAccount(linkedAccount);
            return this;
        }

        public Builder branch(String branch) {
            instance.setBranch(branch);
            return this;
        }

        public TdMockDataDTO build() {
            return instance;
        }
    }
}
