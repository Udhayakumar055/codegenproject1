package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FgOrmDataDTO {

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

    private String ormNumber;

    private String adCode;

    private Long ormAmount;

    private Long ormUtilizedAmt;

    private Long ormOsAmt;

    private String ormCcy;

    private java.time.LocalDateTime ormDate;

    private String ieName;

    private String ieCode;

    private String beneName;

    private String beneCountry;

    private String remitterBankName;

    private String purOfRemit;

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

    public String getOrmNumber() {
        return ormNumber;
    }

    public void setOrmNumber(String ormNumber) {
        this.ormNumber = ormNumber;
    }

    public String getAdCode() {
        return adCode;
    }

    public void setAdCode(String adCode) {
        this.adCode = adCode;
    }

    public Long getOrmAmount() {
        return ormAmount;
    }

    public void setOrmAmount(Long ormAmount) {
        this.ormAmount = ormAmount;
    }

    public Long getOrmUtilizedAmt() {
        return ormUtilizedAmt;
    }

    public void setOrmUtilizedAmt(Long ormUtilizedAmt) {
        this.ormUtilizedAmt = ormUtilizedAmt;
    }

    public Long getOrmOsAmt() {
        return ormOsAmt;
    }

    public void setOrmOsAmt(Long ormOsAmt) {
        this.ormOsAmt = ormOsAmt;
    }

    public String getOrmCcy() {
        return ormCcy;
    }

    public void setOrmCcy(String ormCcy) {
        this.ormCcy = ormCcy;
    }

    public java.time.LocalDateTime getOrmDate() {
        return ormDate;
    }

    public void setOrmDate(java.time.LocalDateTime ormDate) {
        this.ormDate = ormDate;
    }

    public String getIeName() {
        return ieName;
    }

    public void setIeName(String ieName) {
        this.ieName = ieName;
    }

    public String getIeCode() {
        return ieCode;
    }

    public void setIeCode(String ieCode) {
        this.ieCode = ieCode;
    }

    public String getBeneName() {
        return beneName;
    }

    public void setBeneName(String beneName) {
        this.beneName = beneName;
    }

    public String getBeneCountry() {
        return beneCountry;
    }

    public void setBeneCountry(String beneCountry) {
        this.beneCountry = beneCountry;
    }

    public String getRemitterBankName() {
        return remitterBankName;
    }

    public void setRemitterBankName(String remitterBankName) {
        this.remitterBankName = remitterBankName;
    }

    public String getPurOfRemit() {
        return purOfRemit;
    }

    public void setPurOfRemit(String purOfRemit) {
        this.purOfRemit = purOfRemit;
    }

    public static class Builder {

        private FgOrmDataDTO instance = new FgOrmDataDTO();;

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

        public Builder ormNumber(String ormNumber) {
            instance.setOrmNumber(ormNumber);
            return this;
        }

        public Builder adCode(String adCode) {
            instance.setAdCode(adCode);
            return this;
        }

        public Builder ormAmount(Long ormAmount) {
            instance.setOrmAmount(ormAmount);
            return this;
        }

        public Builder ormUtilizedAmt(Long ormUtilizedAmt) {
            instance.setOrmUtilizedAmt(ormUtilizedAmt);
            return this;
        }

        public Builder ormOsAmt(Long ormOsAmt) {
            instance.setOrmOsAmt(ormOsAmt);
            return this;
        }

        public Builder ormCcy(String ormCcy) {
            instance.setOrmCcy(ormCcy);
            return this;
        }

        public Builder ormDate(java.time.LocalDateTime ormDate) {
            instance.setOrmDate(ormDate);
            return this;
        }

        public Builder ieName(String ieName) {
            instance.setIeName(ieName);
            return this;
        }

        public Builder ieCode(String ieCode) {
            instance.setIeCode(ieCode);
            return this;
        }

        public Builder beneName(String beneName) {
            instance.setBeneName(beneName);
            return this;
        }

        public Builder beneCountry(String beneCountry) {
            instance.setBeneCountry(beneCountry);
            return this;
        }

        public Builder remitterBankName(String remitterBankName) {
            instance.setRemitterBankName(remitterBankName);
            return this;
        }

        public Builder purOfRemit(String purOfRemit) {
            instance.setPurOfRemit(purOfRemit);
            return this;
        }

        public FgOrmDataDTO build() {
            return instance;
        }
    }
}
