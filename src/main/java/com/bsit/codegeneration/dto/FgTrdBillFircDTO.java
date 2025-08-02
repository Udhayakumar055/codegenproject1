package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FgTrdBillFircDTO {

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

    private String fircNo;

    private java.time.LocalDateTime fircDate;

    private String fircCcy;

    private Long fircAmt;

    private Long fircUtilAmt;

    private Long fircOsAmt;

    private String adCode;

    private String ieCode;

    private String remitterName;

    private String remitterCountry;

    private String remitBankCountry;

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

    public String getFircNo() {
        return fircNo;
    }

    public void setFircNo(String fircNo) {
        this.fircNo = fircNo;
    }

    public java.time.LocalDateTime getFircDate() {
        return fircDate;
    }

    public void setFircDate(java.time.LocalDateTime fircDate) {
        this.fircDate = fircDate;
    }

    public String getFircCcy() {
        return fircCcy;
    }

    public void setFircCcy(String fircCcy) {
        this.fircCcy = fircCcy;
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

    public String getAdCode() {
        return adCode;
    }

    public void setAdCode(String adCode) {
        this.adCode = adCode;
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

        private FgTrdBillFircDTO instance = new FgTrdBillFircDTO();;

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

        public Builder fircNo(String fircNo) {
            instance.setFircNo(fircNo);
            return this;
        }

        public Builder fircDate(java.time.LocalDateTime fircDate) {
            instance.setFircDate(fircDate);
            return this;
        }

        public Builder fircCcy(String fircCcy) {
            instance.setFircCcy(fircCcy);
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

        public Builder adCode(String adCode) {
            instance.setAdCode(adCode);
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

        public FgTrdBillFircDTO build() {
            return instance;
        }
    }
}
