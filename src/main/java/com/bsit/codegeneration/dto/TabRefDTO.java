package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class TabRefDTO {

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

    private String tdCode1;

    private java.time.LocalDateTime tdCode2;

    private String tdCode3;

    private String tdCode4;

    private String tdCode5;

    private String tdCode6;

    private String tdCode7;

    private String tdCode8;

    private String tdCode9;

    private String tdCode10;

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

    public String getTdCode1() {
        return tdCode1;
    }

    public void setTdCode1(String tdCode1) {
        this.tdCode1 = tdCode1;
    }

    public java.time.LocalDateTime getTdCode2() {
        return tdCode2;
    }

    public void setTdCode2(java.time.LocalDateTime tdCode2) {
        this.tdCode2 = tdCode2;
    }

    public String getTdCode3() {
        return tdCode3;
    }

    public void setTdCode3(String tdCode3) {
        this.tdCode3 = tdCode3;
    }

    public String getTdCode4() {
        return tdCode4;
    }

    public void setTdCode4(String tdCode4) {
        this.tdCode4 = tdCode4;
    }

    public String getTdCode5() {
        return tdCode5;
    }

    public void setTdCode5(String tdCode5) {
        this.tdCode5 = tdCode5;
    }

    public String getTdCode6() {
        return tdCode6;
    }

    public void setTdCode6(String tdCode6) {
        this.tdCode6 = tdCode6;
    }

    public String getTdCode7() {
        return tdCode7;
    }

    public void setTdCode7(String tdCode7) {
        this.tdCode7 = tdCode7;
    }

    public String getTdCode8() {
        return tdCode8;
    }

    public void setTdCode8(String tdCode8) {
        this.tdCode8 = tdCode8;
    }

    public String getTdCode9() {
        return tdCode9;
    }

    public void setTdCode9(String tdCode9) {
        this.tdCode9 = tdCode9;
    }

    public String getTdCode10() {
        return tdCode10;
    }

    public void setTdCode10(String tdCode10) {
        this.tdCode10 = tdCode10;
    }

    public static class Builder {

        private TabRefDTO instance = new TabRefDTO();;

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

        public Builder tdCode1(String tdCode1) {
            instance.setTdCode1(tdCode1);
            return this;
        }

        public Builder tdCode2(java.time.LocalDateTime tdCode2) {
            instance.setTdCode2(tdCode2);
            return this;
        }

        public Builder tdCode3(String tdCode3) {
            instance.setTdCode3(tdCode3);
            return this;
        }

        public Builder tdCode4(String tdCode4) {
            instance.setTdCode4(tdCode4);
            return this;
        }

        public Builder tdCode5(String tdCode5) {
            instance.setTdCode5(tdCode5);
            return this;
        }

        public Builder tdCode6(String tdCode6) {
            instance.setTdCode6(tdCode6);
            return this;
        }

        public Builder tdCode7(String tdCode7) {
            instance.setTdCode7(tdCode7);
            return this;
        }

        public Builder tdCode8(String tdCode8) {
            instance.setTdCode8(tdCode8);
            return this;
        }

        public Builder tdCode9(String tdCode9) {
            instance.setTdCode9(tdCode9);
            return this;
        }

        public Builder tdCode10(String tdCode10) {
            instance.setTdCode10(tdCode10);
            return this;
        }

        public TabRefDTO build() {
            return instance;
        }
    }
}
