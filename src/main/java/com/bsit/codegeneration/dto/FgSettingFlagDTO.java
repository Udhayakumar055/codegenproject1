package com.bsit.codegeneration.dto;

public class FgSettingFlagDTO {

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

    private String settingName;

    private String settingKey;

    private String settingCode;

    private String settingDescription;

    private String settingTag;

    private String ownerPartyCode;

    private String entitySubType;

    private String settingEnvironment;

    private String applicationType;

    private String propertyType;

    private String settingStatus;

    private String settingValue;

    private String settingDefaultValue;

    private String encryptionflag;

    private String processID;

    private String deploymentStatus;

    private String programSelect;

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

    public String getSettingName() {
        return settingName;
    }

    public void setSettingName(String settingName) {
        this.settingName = settingName;
    }

    public String getSettingKey() {
        return settingKey;
    }

    public void setSettingKey(String settingKey) {
        this.settingKey = settingKey;
    }

    public String getSettingCode() {
        return settingCode;
    }

    public void setSettingCode(String settingCode) {
        this.settingCode = settingCode;
    }

    public String getSettingDescription() {
        return settingDescription;
    }

    public void setSettingDescription(String settingDescription) {
        this.settingDescription = settingDescription;
    }

    public String getSettingTag() {
        return settingTag;
    }

    public void setSettingTag(String settingTag) {
        this.settingTag = settingTag;
    }

    public String getOwnerPartyCode() {
        return ownerPartyCode;
    }

    public void setOwnerPartyCode(String ownerPartyCode) {
        this.ownerPartyCode = ownerPartyCode;
    }

    public String getEntitySubType() {
        return entitySubType;
    }

    public void setEntitySubType(String entitySubType) {
        this.entitySubType = entitySubType;
    }

    public String getSettingEnvironment() {
        return settingEnvironment;
    }

    public void setSettingEnvironment(String settingEnvironment) {
        this.settingEnvironment = settingEnvironment;
    }

    public String getApplicationType() {
        return applicationType;
    }

    public void setApplicationType(String applicationType) {
        this.applicationType = applicationType;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public String getSettingStatus() {
        return settingStatus;
    }

    public void setSettingStatus(String settingStatus) {
        this.settingStatus = settingStatus;
    }

    public String getSettingValue() {
        return settingValue;
    }

    public void setSettingValue(String settingValue) {
        this.settingValue = settingValue;
    }

    public String getSettingDefaultValue() {
        return settingDefaultValue;
    }

    public void setSettingDefaultValue(String settingDefaultValue) {
        this.settingDefaultValue = settingDefaultValue;
    }

    public String getEncryptionflag() {
        return encryptionflag;
    }

    public void setEncryptionflag(String encryptionflag) {
        this.encryptionflag = encryptionflag;
    }

    public String getProcessID() {
        return processID;
    }

    public void setProcessID(String processID) {
        this.processID = processID;
    }

    public String getDeploymentStatus() {
        return deploymentStatus;
    }

    public void setDeploymentStatus(String deploymentStatus) {
        this.deploymentStatus = deploymentStatus;
    }

    public String getProgramSelect() {
        return programSelect;
    }

    public void setProgramSelect(String programSelect) {
        this.programSelect = programSelect;
    }

    public static class Builder {

        private FgSettingFlagDTO instance = new FgSettingFlagDTO();;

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

        public Builder settingName(String settingName) {
            instance.setSettingName(settingName);
            return this;
        }

        public Builder settingKey(String settingKey) {
            instance.setSettingKey(settingKey);
            return this;
        }

        public Builder settingCode(String settingCode) {
            instance.setSettingCode(settingCode);
            return this;
        }

        public Builder settingDescription(String settingDescription) {
            instance.setSettingDescription(settingDescription);
            return this;
        }

        public Builder settingTag(String settingTag) {
            instance.setSettingTag(settingTag);
            return this;
        }

        public Builder ownerPartyCode(String ownerPartyCode) {
            instance.setOwnerPartyCode(ownerPartyCode);
            return this;
        }

        public Builder entitySubType(String entitySubType) {
            instance.setEntitySubType(entitySubType);
            return this;
        }

        public Builder settingEnvironment(String settingEnvironment) {
            instance.setSettingEnvironment(settingEnvironment);
            return this;
        }

        public Builder applicationType(String applicationType) {
            instance.setApplicationType(applicationType);
            return this;
        }

        public Builder propertyType(String propertyType) {
            instance.setPropertyType(propertyType);
            return this;
        }

        public Builder settingStatus(String settingStatus) {
            instance.setSettingStatus(settingStatus);
            return this;
        }

        public Builder settingValue(String settingValue) {
            instance.setSettingValue(settingValue);
            return this;
        }

        public Builder settingDefaultValue(String settingDefaultValue) {
            instance.setSettingDefaultValue(settingDefaultValue);
            return this;
        }

        public Builder encryptionflag(String encryptionflag) {
            instance.setEncryptionflag(encryptionflag);
            return this;
        }

        public Builder processID(String processID) {
            instance.setProcessID(processID);
            return this;
        }

        public Builder deploymentStatus(String deploymentStatus) {
            instance.setDeploymentStatus(deploymentStatus);
            return this;
        }

        public Builder programSelect(String programSelect) {
            instance.setProgramSelect(programSelect);
            return this;
        }

        public FgSettingFlagDTO build() {
            return instance;
        }
    }
}
