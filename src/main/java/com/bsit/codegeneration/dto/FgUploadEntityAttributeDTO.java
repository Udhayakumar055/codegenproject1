package com.bsit.codegeneration.dto;

public class FgUploadEntityAttributeDTO {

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

    private String relCategory;

    private String relEntityType;

    private String relEntityRefNo;

    private String relEntyRefVersion;

    private String relAttributeType;

    private String relAttributeKey;

    private String relAttributeValue;

    private String uploadRefNo;

    private String relEntitySubType;

    private String relEntityAttribute;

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

    public String getRelCategory() {
        return relCategory;
    }

    public void setRelCategory(String relCategory) {
        this.relCategory = relCategory;
    }

    public String getRelEntityType() {
        return relEntityType;
    }

    public void setRelEntityType(String relEntityType) {
        this.relEntityType = relEntityType;
    }

    public String getRelEntityRefNo() {
        return relEntityRefNo;
    }

    public void setRelEntityRefNo(String relEntityRefNo) {
        this.relEntityRefNo = relEntityRefNo;
    }

    public String getRelEntyRefVersion() {
        return relEntyRefVersion;
    }

    public void setRelEntyRefVersion(String relEntyRefVersion) {
        this.relEntyRefVersion = relEntyRefVersion;
    }

    public String getRelAttributeType() {
        return relAttributeType;
    }

    public void setRelAttributeType(String relAttributeType) {
        this.relAttributeType = relAttributeType;
    }

    public String getRelAttributeKey() {
        return relAttributeKey;
    }

    public void setRelAttributeKey(String relAttributeKey) {
        this.relAttributeKey = relAttributeKey;
    }

    public String getRelAttributeValue() {
        return relAttributeValue;
    }

    public void setRelAttributeValue(String relAttributeValue) {
        this.relAttributeValue = relAttributeValue;
    }

    public String getUploadRefNo() {
        return uploadRefNo;
    }

    public void setUploadRefNo(String uploadRefNo) {
        this.uploadRefNo = uploadRefNo;
    }

    public String getRelEntitySubType() {
        return relEntitySubType;
    }

    public void setRelEntitySubType(String relEntitySubType) {
        this.relEntitySubType = relEntitySubType;
    }

    public String getRelEntityAttribute() {
        return relEntityAttribute;
    }

    public void setRelEntityAttribute(String relEntityAttribute) {
        this.relEntityAttribute = relEntityAttribute;
    }

    public static class Builder {

        private FgUploadEntityAttributeDTO instance = new FgUploadEntityAttributeDTO();;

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

        public Builder relCategory(String relCategory) {
            instance.setRelCategory(relCategory);
            return this;
        }

        public Builder relEntityType(String relEntityType) {
            instance.setRelEntityType(relEntityType);
            return this;
        }

        public Builder relEntityRefNo(String relEntityRefNo) {
            instance.setRelEntityRefNo(relEntityRefNo);
            return this;
        }

        public Builder relEntyRefVersion(String relEntyRefVersion) {
            instance.setRelEntyRefVersion(relEntyRefVersion);
            return this;
        }

        public Builder relAttributeType(String relAttributeType) {
            instance.setRelAttributeType(relAttributeType);
            return this;
        }

        public Builder relAttributeKey(String relAttributeKey) {
            instance.setRelAttributeKey(relAttributeKey);
            return this;
        }

        public Builder relAttributeValue(String relAttributeValue) {
            instance.setRelAttributeValue(relAttributeValue);
            return this;
        }

        public Builder uploadRefNo(String uploadRefNo) {
            instance.setUploadRefNo(uploadRefNo);
            return this;
        }

        public Builder relEntitySubType(String relEntitySubType) {
            instance.setRelEntitySubType(relEntitySubType);
            return this;
        }

        public Builder relEntityAttribute(String relEntityAttribute) {
            instance.setRelEntityAttribute(relEntityAttribute);
            return this;
        }

        public FgUploadEntityAttributeDTO build() {
            return instance;
        }
    }
}
