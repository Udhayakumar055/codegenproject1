package com.bsit.codegeneration.dto;

public class FgRuleAlsDTO {

    private String ID;

    private String referenceID;

    private String typeCode;

    private String subTypeCode;

    private String activeCode;

    private String stageCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String template;

    private Long isTemplate;

    private Long versionID;

    private Long isMasterVersion;

    private String customerCrn;

    private String accountNumber;

    private String productCode;

    private String logicOfSettlement;

    private Long maxSettlementPercentage;

    private Long maxSettlementAmount;

    private String repaymentAction;

    private String status;

    private String debitLock;

    private String processID;

    private String slotReference;

    private String customerName;

    private String monthendSlot;

    private String virtualAccountNumber;

    private String accountType;

    private String counterpartyCrn;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getReferenceID() {
        return referenceID;
    }

    public void setReferenceID(String referenceID) {
        this.referenceID = referenceID;
    }

    public String getTypeCode() {
        return typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public String getSubTypeCode() {
        return subTypeCode;
    }

    public void setSubTypeCode(String subTypeCode) {
        this.subTypeCode = subTypeCode;
    }

    public String getActiveCode() {
        return activeCode;
    }

    public void setActiveCode(String activeCode) {
        this.activeCode = activeCode;
    }

    public String getStageCode() {
        return stageCode;
    }

    public void setStageCode(String stageCode) {
        this.stageCode = stageCode;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(String createdOn) {
        this.createdOn = createdOn;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public String getLastUpdatedOn() {
        return lastUpdatedOn;
    }

    public void setLastUpdatedOn(String lastUpdatedOn) {
        this.lastUpdatedOn = lastUpdatedOn;
    }

    public Long getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    public void setLastUpdatedBy(Long lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy;
    }

    public String getLastAuthorisedOn() {
        return lastAuthorisedOn;
    }

    public void setLastAuthorisedOn(String lastAuthorisedOn) {
        this.lastAuthorisedOn = lastAuthorisedOn;
    }

    public Long getLastAuthorisedBy() {
        return lastAuthorisedBy;
    }

    public void setLastAuthorisedBy(Long lastAuthorisedBy) {
        this.lastAuthorisedBy = lastAuthorisedBy;
    }

    public String getTemplate() {
        return template;
    }

    public void setTemplate(String template) {
        this.template = template;
    }

    public Long getIsTemplate() {
        return isTemplate;
    }

    public void setIsTemplate(Long isTemplate) {
        this.isTemplate = isTemplate;
    }

    public Long getVersionID() {
        return versionID;
    }

    public void setVersionID(Long versionID) {
        this.versionID = versionID;
    }

    public Long getIsMasterVersion() {
        return isMasterVersion;
    }

    public void setIsMasterVersion(Long isMasterVersion) {
        this.isMasterVersion = isMasterVersion;
    }

    public String getCustomerCrn() {
        return customerCrn;
    }

    public void setCustomerCrn(String customerCrn) {
        this.customerCrn = customerCrn;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getLogicOfSettlement() {
        return logicOfSettlement;
    }

    public void setLogicOfSettlement(String logicOfSettlement) {
        this.logicOfSettlement = logicOfSettlement;
    }

    public Long getMaxSettlementPercentage() {
        return maxSettlementPercentage;
    }

    public void setMaxSettlementPercentage(Long maxSettlementPercentage) {
        this.maxSettlementPercentage = maxSettlementPercentage;
    }

    public Long getMaxSettlementAmount() {
        return maxSettlementAmount;
    }

    public void setMaxSettlementAmount(Long maxSettlementAmount) {
        this.maxSettlementAmount = maxSettlementAmount;
    }

    public String getRepaymentAction() {
        return repaymentAction;
    }

    public void setRepaymentAction(String repaymentAction) {
        this.repaymentAction = repaymentAction;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDebitLock() {
        return debitLock;
    }

    public void setDebitLock(String debitLock) {
        this.debitLock = debitLock;
    }

    public String getProcessID() {
        return processID;
    }

    public void setProcessID(String processID) {
        this.processID = processID;
    }

    public String getSlotReference() {
        return slotReference;
    }

    public void setSlotReference(String slotReference) {
        this.slotReference = slotReference;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getMonthendSlot() {
        return monthendSlot;
    }

    public void setMonthendSlot(String monthendSlot) {
        this.monthendSlot = monthendSlot;
    }

    public String getVirtualAccountNumber() {
        return virtualAccountNumber;
    }

    public void setVirtualAccountNumber(String virtualAccountNumber) {
        this.virtualAccountNumber = virtualAccountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getCounterpartyCrn() {
        return counterpartyCrn;
    }

    public void setCounterpartyCrn(String counterpartyCrn) {
        this.counterpartyCrn = counterpartyCrn;
    }

    public static class Builder {

        private FgRuleAlsDTO instance = new FgRuleAlsDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder referenceID(String referenceID) {
            instance.setReferenceID(referenceID);
            return this;
        }

        public Builder typeCode(String typeCode) {
            instance.setTypeCode(typeCode);
            return this;
        }

        public Builder subTypeCode(String subTypeCode) {
            instance.setSubTypeCode(subTypeCode);
            return this;
        }

        public Builder activeCode(String activeCode) {
            instance.setActiveCode(activeCode);
            return this;
        }

        public Builder stageCode(String stageCode) {
            instance.setStageCode(stageCode);
            return this;
        }

        public Builder statusCode(String statusCode) {
            instance.setStatusCode(statusCode);
            return this;
        }

        public Builder createdOn(String createdOn) {
            instance.setCreatedOn(createdOn);
            return this;
        }

        public Builder createdBy(Long createdBy) {
            instance.setCreatedBy(createdBy);
            return this;
        }

        public Builder lastUpdatedOn(String lastUpdatedOn) {
            instance.setLastUpdatedOn(lastUpdatedOn);
            return this;
        }

        public Builder lastUpdatedBy(Long lastUpdatedBy) {
            instance.setLastUpdatedBy(lastUpdatedBy);
            return this;
        }

        public Builder lastAuthorisedOn(String lastAuthorisedOn) {
            instance.setLastAuthorisedOn(lastAuthorisedOn);
            return this;
        }

        public Builder lastAuthorisedBy(Long lastAuthorisedBy) {
            instance.setLastAuthorisedBy(lastAuthorisedBy);
            return this;
        }

        public Builder template(String template) {
            instance.setTemplate(template);
            return this;
        }

        public Builder isTemplate(Long isTemplate) {
            instance.setIsTemplate(isTemplate);
            return this;
        }

        public Builder versionID(Long versionID) {
            instance.setVersionID(versionID);
            return this;
        }

        public Builder isMasterVersion(Long isMasterVersion) {
            instance.setIsMasterVersion(isMasterVersion);
            return this;
        }

        public Builder customerCrn(String customerCrn) {
            instance.setCustomerCrn(customerCrn);
            return this;
        }

        public Builder accountNumber(String accountNumber) {
            instance.setAccountNumber(accountNumber);
            return this;
        }

        public Builder productCode(String productCode) {
            instance.setProductCode(productCode);
            return this;
        }

        public Builder logicOfSettlement(String logicOfSettlement) {
            instance.setLogicOfSettlement(logicOfSettlement);
            return this;
        }

        public Builder maxSettlementPercentage(Long maxSettlementPercentage) {
            instance.setMaxSettlementPercentage(maxSettlementPercentage);
            return this;
        }

        public Builder maxSettlementAmount(Long maxSettlementAmount) {
            instance.setMaxSettlementAmount(maxSettlementAmount);
            return this;
        }

        public Builder repaymentAction(String repaymentAction) {
            instance.setRepaymentAction(repaymentAction);
            return this;
        }

        public Builder status(String status) {
            instance.setStatus(status);
            return this;
        }

        public Builder debitLock(String debitLock) {
            instance.setDebitLock(debitLock);
            return this;
        }

        public Builder processID(String processID) {
            instance.setProcessID(processID);
            return this;
        }

        public Builder slotReference(String slotReference) {
            instance.setSlotReference(slotReference);
            return this;
        }

        public Builder customerName(String customerName) {
            instance.setCustomerName(customerName);
            return this;
        }

        public Builder monthendSlot(String monthendSlot) {
            instance.setMonthendSlot(monthendSlot);
            return this;
        }

        public Builder virtualAccountNumber(String virtualAccountNumber) {
            instance.setVirtualAccountNumber(virtualAccountNumber);
            return this;
        }

        public Builder accountType(String accountType) {
            instance.setAccountType(accountType);
            return this;
        }

        public Builder counterpartyCrn(String counterpartyCrn) {
            instance.setCounterpartyCrn(counterpartyCrn);
            return this;
        }

        public FgRuleAlsDTO build() {
            return instance;
        }
    }
}
