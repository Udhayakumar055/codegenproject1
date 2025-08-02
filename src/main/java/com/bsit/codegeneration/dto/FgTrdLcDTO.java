package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FgTrdLcDTO {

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

    private String kotakBillRefID;

    private String issBankLcRefID;

    private String tenor;

    private String curCode;

    private java.time.LocalDateTime lodgeDate;

    private Long outstandingAmt;

    private Long dspAmt;

    private Long deduction;

    private String reason;

    private String parentRefID;

    private Long parentVersionID;

    private String irReferenceID;

    private String applicantName;

    private String elcRefID;

    private String applicantParty;

    private String billRefID;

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

    public String getKotakBillRefID() {
        return kotakBillRefID;
    }

    public void setKotakBillRefID(String kotakBillRefID) {
        this.kotakBillRefID = kotakBillRefID;
    }

    public String getIssBankLcRefID() {
        return issBankLcRefID;
    }

    public void setIssBankLcRefID(String issBankLcRefID) {
        this.issBankLcRefID = issBankLcRefID;
    }

    public String getTenor() {
        return tenor;
    }

    public void setTenor(String tenor) {
        this.tenor = tenor;
    }

    public String getCurCode() {
        return curCode;
    }

    public void setCurCode(String curCode) {
        this.curCode = curCode;
    }

    public java.time.LocalDateTime getLodgeDate() {
        return lodgeDate;
    }

    public void setLodgeDate(java.time.LocalDateTime lodgeDate) {
        this.lodgeDate = lodgeDate;
    }

    public Long getOutstandingAmt() {
        return outstandingAmt;
    }

    public void setOutstandingAmt(Long outstandingAmt) {
        this.outstandingAmt = outstandingAmt;
    }

    public Long getDspAmt() {
        return dspAmt;
    }

    public void setDspAmt(Long dspAmt) {
        this.dspAmt = dspAmt;
    }

    public Long getDeduction() {
        return deduction;
    }

    public void setDeduction(Long deduction) {
        this.deduction = deduction;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getParentRefID() {
        return parentRefID;
    }

    public void setParentRefID(String parentRefID) {
        this.parentRefID = parentRefID;
    }

    public Long getParentVersionID() {
        return parentVersionID;
    }

    public void setParentVersionID(Long parentVersionID) {
        this.parentVersionID = parentVersionID;
    }

    public String getIrReferenceID() {
        return irReferenceID;
    }

    public void setIrReferenceID(String irReferenceID) {
        this.irReferenceID = irReferenceID;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public String getElcRefID() {
        return elcRefID;
    }

    public void setElcRefID(String elcRefID) {
        this.elcRefID = elcRefID;
    }

    public String getApplicantParty() {
        return applicantParty;
    }

    public void setApplicantParty(String applicantParty) {
        this.applicantParty = applicantParty;
    }

    public String getBillRefID() {
        return billRefID;
    }

    public void setBillRefID(String billRefID) {
        this.billRefID = billRefID;
    }

    public static class Builder {

        private FgTrdLcDTO instance = new FgTrdLcDTO();;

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

        public Builder kotakBillRefID(String kotakBillRefID) {
            instance.setKotakBillRefID(kotakBillRefID);
            return this;
        }

        public Builder issBankLcRefID(String issBankLcRefID) {
            instance.setIssBankLcRefID(issBankLcRefID);
            return this;
        }

        public Builder tenor(String tenor) {
            instance.setTenor(tenor);
            return this;
        }

        public Builder curCode(String curCode) {
            instance.setCurCode(curCode);
            return this;
        }

        public Builder lodgeDate(java.time.LocalDateTime lodgeDate) {
            instance.setLodgeDate(lodgeDate);
            return this;
        }

        public Builder outstandingAmt(Long outstandingAmt) {
            instance.setOutstandingAmt(outstandingAmt);
            return this;
        }

        public Builder dspAmt(Long dspAmt) {
            instance.setDspAmt(dspAmt);
            return this;
        }

        public Builder deduction(Long deduction) {
            instance.setDeduction(deduction);
            return this;
        }

        public Builder reason(String reason) {
            instance.setReason(reason);
            return this;
        }

        public Builder parentRefID(String parentRefID) {
            instance.setParentRefID(parentRefID);
            return this;
        }

        public Builder parentVersionID(Long parentVersionID) {
            instance.setParentVersionID(parentVersionID);
            return this;
        }

        public Builder irReferenceID(String irReferenceID) {
            instance.setIrReferenceID(irReferenceID);
            return this;
        }

        public Builder applicantName(String applicantName) {
            instance.setApplicantName(applicantName);
            return this;
        }

        public Builder elcRefID(String elcRefID) {
            instance.setElcRefID(elcRefID);
            return this;
        }

        public Builder applicantParty(String applicantParty) {
            instance.setApplicantParty(applicantParty);
            return this;
        }

        public Builder billRefID(String billRefID) {
            instance.setBillRefID(billRefID);
            return this;
        }

        public FgTrdLcDTO build() {
            return instance;
        }
    }
}
