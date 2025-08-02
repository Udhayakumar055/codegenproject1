package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FgEdpmsSbInvDTO {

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

    private String billNo;

    private String shipbillno;

    private String formno;

    private String invSlNo;

    private String invNo;

    private java.time.LocalDateTime invDate;

    private String fobcurrcode;

    private Long fobAmt;

    private String frieghtcurrcode;

    private Long frieghtAmt;

    private String inscurrcode;

    private Long insAmt;

    private String ieCode;

    private String parentRefID;

    private Long parentVersionID;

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

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getShipbillno() {
        return shipbillno;
    }

    public void setShipbillno(String shipbillno) {
        this.shipbillno = shipbillno;
    }

    public String getFormno() {
        return formno;
    }

    public void setFormno(String formno) {
        this.formno = formno;
    }

    public String getInvSlNo() {
        return invSlNo;
    }

    public void setInvSlNo(String invSlNo) {
        this.invSlNo = invSlNo;
    }

    public String getInvNo() {
        return invNo;
    }

    public void setInvNo(String invNo) {
        this.invNo = invNo;
    }

    public java.time.LocalDateTime getInvDate() {
        return invDate;
    }

    public void setInvDate(java.time.LocalDateTime invDate) {
        this.invDate = invDate;
    }

    public String getFobcurrcode() {
        return fobcurrcode;
    }

    public void setFobcurrcode(String fobcurrcode) {
        this.fobcurrcode = fobcurrcode;
    }

    public Long getFobAmt() {
        return fobAmt;
    }

    public void setFobAmt(Long fobAmt) {
        this.fobAmt = fobAmt;
    }

    public String getFrieghtcurrcode() {
        return frieghtcurrcode;
    }

    public void setFrieghtcurrcode(String frieghtcurrcode) {
        this.frieghtcurrcode = frieghtcurrcode;
    }

    public Long getFrieghtAmt() {
        return frieghtAmt;
    }

    public void setFrieghtAmt(Long frieghtAmt) {
        this.frieghtAmt = frieghtAmt;
    }

    public String getInscurrcode() {
        return inscurrcode;
    }

    public void setInscurrcode(String inscurrcode) {
        this.inscurrcode = inscurrcode;
    }

    public Long getInsAmt() {
        return insAmt;
    }

    public void setInsAmt(Long insAmt) {
        this.insAmt = insAmt;
    }

    public String getIeCode() {
        return ieCode;
    }

    public void setIeCode(String ieCode) {
        this.ieCode = ieCode;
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

    public static class Builder {

        private FgEdpmsSbInvDTO instance = new FgEdpmsSbInvDTO();;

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

        public Builder billNo(String billNo) {
            instance.setBillNo(billNo);
            return this;
        }

        public Builder shipbillno(String shipbillno) {
            instance.setShipbillno(shipbillno);
            return this;
        }

        public Builder formno(String formno) {
            instance.setFormno(formno);
            return this;
        }

        public Builder invSlNo(String invSlNo) {
            instance.setInvSlNo(invSlNo);
            return this;
        }

        public Builder invNo(String invNo) {
            instance.setInvNo(invNo);
            return this;
        }

        public Builder invDate(java.time.LocalDateTime invDate) {
            instance.setInvDate(invDate);
            return this;
        }

        public Builder fobcurrcode(String fobcurrcode) {
            instance.setFobcurrcode(fobcurrcode);
            return this;
        }

        public Builder fobAmt(Long fobAmt) {
            instance.setFobAmt(fobAmt);
            return this;
        }

        public Builder frieghtcurrcode(String frieghtcurrcode) {
            instance.setFrieghtcurrcode(frieghtcurrcode);
            return this;
        }

        public Builder frieghtAmt(Long frieghtAmt) {
            instance.setFrieghtAmt(frieghtAmt);
            return this;
        }

        public Builder inscurrcode(String inscurrcode) {
            instance.setInscurrcode(inscurrcode);
            return this;
        }

        public Builder insAmt(Long insAmt) {
            instance.setInsAmt(insAmt);
            return this;
        }

        public Builder ieCode(String ieCode) {
            instance.setIeCode(ieCode);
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

        public FgEdpmsSbInvDTO build() {
            return instance;
        }
    }
}
