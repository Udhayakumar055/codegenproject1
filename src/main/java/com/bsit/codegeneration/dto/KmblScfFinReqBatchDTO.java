package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class KmblScfFinReqBatchDTO {

    private String ID;

    private String referenceID;

    private String typeCode;

    private String subTypeCode;

    private String activeCode;

    private String stageCode;

    private String statusCode;

    private String processID;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String template;

    private String applicantParty;

    private String fulfillmentParty;

    private Long isTemplate;

    private String partyType;

    private String customerCrn;

    private String programLayout;

    private java.time.LocalDateTime batchValueDate;

    private String loanRefID;

    private java.time.LocalDateTime loanDueDate;

    private Long requestAmount;

    private String ccy;

    private String returnText;

    private Long batchAmount;

    private String limitNodeReference;

    private Long snapshotLimit;

    private String remarks;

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

    public String getProcessID() {
        return processID;
    }

    public void setProcessID(String processID) {
        this.processID = processID;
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

    public String getApplicantParty() {
        return applicantParty;
    }

    public void setApplicantParty(String applicantParty) {
        this.applicantParty = applicantParty;
    }

    public String getFulfillmentParty() {
        return fulfillmentParty;
    }

    public void setFulfillmentParty(String fulfillmentParty) {
        this.fulfillmentParty = fulfillmentParty;
    }

    public Long getIsTemplate() {
        return isTemplate;
    }

    public void setIsTemplate(Long isTemplate) {
        this.isTemplate = isTemplate;
    }

    public String getPartyType() {
        return partyType;
    }

    public void setPartyType(String partyType) {
        this.partyType = partyType;
    }

    public String getCustomerCrn() {
        return customerCrn;
    }

    public void setCustomerCrn(String customerCrn) {
        this.customerCrn = customerCrn;
    }

    public String getProgramLayout() {
        return programLayout;
    }

    public void setProgramLayout(String programLayout) {
        this.programLayout = programLayout;
    }

    public java.time.LocalDateTime getBatchValueDate() {
        return batchValueDate;
    }

    public void setBatchValueDate(java.time.LocalDateTime batchValueDate) {
        this.batchValueDate = batchValueDate;
    }

    public String getLoanRefID() {
        return loanRefID;
    }

    public void setLoanRefID(String loanRefID) {
        this.loanRefID = loanRefID;
    }

    public java.time.LocalDateTime getLoanDueDate() {
        return loanDueDate;
    }

    public void setLoanDueDate(java.time.LocalDateTime loanDueDate) {
        this.loanDueDate = loanDueDate;
    }

    public Long getRequestAmount() {
        return requestAmount;
    }

    public void setRequestAmount(Long requestAmount) {
        this.requestAmount = requestAmount;
    }

    public String getCcy() {
        return ccy;
    }

    public void setCcy(String ccy) {
        this.ccy = ccy;
    }

    public String getReturnText() {
        return returnText;
    }

    public void setReturnText(String returnText) {
        this.returnText = returnText;
    }

    public Long getBatchAmount() {
        return batchAmount;
    }

    public void setBatchAmount(Long batchAmount) {
        this.batchAmount = batchAmount;
    }

    public String getLimitNodeReference() {
        return limitNodeReference;
    }

    public void setLimitNodeReference(String limitNodeReference) {
        this.limitNodeReference = limitNodeReference;
    }

    public Long getSnapshotLimit() {
        return snapshotLimit;
    }

    public void setSnapshotLimit(Long snapshotLimit) {
        this.snapshotLimit = snapshotLimit;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public static class Builder {

        private KmblScfFinReqBatchDTO instance = new KmblScfFinReqBatchDTO();;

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

        public Builder processID(String processID) {
            instance.setProcessID(processID);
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

        public Builder applicantParty(String applicantParty) {
            instance.setApplicantParty(applicantParty);
            return this;
        }

        public Builder fulfillmentParty(String fulfillmentParty) {
            instance.setFulfillmentParty(fulfillmentParty);
            return this;
        }

        public Builder isTemplate(Long isTemplate) {
            instance.setIsTemplate(isTemplate);
            return this;
        }

        public Builder partyType(String partyType) {
            instance.setPartyType(partyType);
            return this;
        }

        public Builder customerCrn(String customerCrn) {
            instance.setCustomerCrn(customerCrn);
            return this;
        }

        public Builder programLayout(String programLayout) {
            instance.setProgramLayout(programLayout);
            return this;
        }

        public Builder batchValueDate(java.time.LocalDateTime batchValueDate) {
            instance.setBatchValueDate(batchValueDate);
            return this;
        }

        public Builder loanRefID(String loanRefID) {
            instance.setLoanRefID(loanRefID);
            return this;
        }

        public Builder loanDueDate(java.time.LocalDateTime loanDueDate) {
            instance.setLoanDueDate(loanDueDate);
            return this;
        }

        public Builder requestAmount(Long requestAmount) {
            instance.setRequestAmount(requestAmount);
            return this;
        }

        public Builder ccy(String ccy) {
            instance.setCcy(ccy);
            return this;
        }

        public Builder returnText(String returnText) {
            instance.setReturnText(returnText);
            return this;
        }

        public Builder batchAmount(Long batchAmount) {
            instance.setBatchAmount(batchAmount);
            return this;
        }

        public Builder limitNodeReference(String limitNodeReference) {
            instance.setLimitNodeReference(limitNodeReference);
            return this;
        }

        public Builder snapshotLimit(Long snapshotLimit) {
            instance.setSnapshotLimit(snapshotLimit);
            return this;
        }

        public Builder remarks(String remarks) {
            instance.setRemarks(remarks);
            return this;
        }

        public KmblScfFinReqBatchDTO build() {
            return instance;
        }
    }
}
