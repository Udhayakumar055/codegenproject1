package com.bsit.codegeneration.dto;

public class FgApplicationDTO {

    private Long ID;

    private String code;

    private String name;

    private String subTitle;

    private String icon;

    private String description;

    private String navigationSchema;

    private Long isSecured;

    private String activeCode;

    private String applicationType;

    private String uuid;

    private String tags;

    private String appTitle;

    private String deviceChannel;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String masterTemplate;

    private String masterContentHash;

    private Long isMasterVersion;

    private String versionID;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSubTitle() {
        return subTitle;
    }

    public void setSubTitle(String subTitle) {
        this.subTitle = subTitle;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getNavigationSchema() {
        return navigationSchema;
    }

    public void setNavigationSchema(String navigationSchema) {
        this.navigationSchema = navigationSchema;
    }

    public Long getIsSecured() {
        return isSecured;
    }

    public void setIsSecured(Long isSecured) {
        this.isSecured = isSecured;
    }

    public String getActiveCode() {
        return activeCode;
    }

    public void setActiveCode(String activeCode) {
        this.activeCode = activeCode;
    }

    public String getApplicationType() {
        return applicationType;
    }

    public void setApplicationType(String applicationType) {
        this.applicationType = applicationType;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public String getAppTitle() {
        return appTitle;
    }

    public void setAppTitle(String appTitle) {
        this.appTitle = appTitle;
    }

    public String getDeviceChannel() {
        return deviceChannel;
    }

    public void setDeviceChannel(String deviceChannel) {
        this.deviceChannel = deviceChannel;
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

    public String getMasterTemplate() {
        return masterTemplate;
    }

    public void setMasterTemplate(String masterTemplate) {
        this.masterTemplate = masterTemplate;
    }

    public String getMasterContentHash() {
        return masterContentHash;
    }

    public void setMasterContentHash(String masterContentHash) {
        this.masterContentHash = masterContentHash;
    }

    public Long getIsMasterVersion() {
        return isMasterVersion;
    }

    public void setIsMasterVersion(Long isMasterVersion) {
        this.isMasterVersion = isMasterVersion;
    }

    public String getVersionID() {
        return versionID;
    }

    public void setVersionID(String versionID) {
        this.versionID = versionID;
    }

    public static class Builder {

        private FgApplicationDTO instance = new FgApplicationDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder code(String code) {
            instance.setCode(code);
            return this;
        }

        public Builder name(String name) {
            instance.setName(name);
            return this;
        }

        public Builder subTitle(String subTitle) {
            instance.setSubTitle(subTitle);
            return this;
        }

        public Builder icon(String icon) {
            instance.setIcon(icon);
            return this;
        }

        public Builder description(String description) {
            instance.setDescription(description);
            return this;
        }

        public Builder navigationSchema(String navigationSchema) {
            instance.setNavigationSchema(navigationSchema);
            return this;
        }

        public Builder isSecured(Long isSecured) {
            instance.setIsSecured(isSecured);
            return this;
        }

        public Builder activeCode(String activeCode) {
            instance.setActiveCode(activeCode);
            return this;
        }

        public Builder applicationType(String applicationType) {
            instance.setApplicationType(applicationType);
            return this;
        }

        public Builder uuid(String uuid) {
            instance.setUuid(uuid);
            return this;
        }

        public Builder tags(String tags) {
            instance.setTags(tags);
            return this;
        }

        public Builder appTitle(String appTitle) {
            instance.setAppTitle(appTitle);
            return this;
        }

        public Builder deviceChannel(String deviceChannel) {
            instance.setDeviceChannel(deviceChannel);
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

        public Builder masterTemplate(String masterTemplate) {
            instance.setMasterTemplate(masterTemplate);
            return this;
        }

        public Builder masterContentHash(String masterContentHash) {
            instance.setMasterContentHash(masterContentHash);
            return this;
        }

        public Builder isMasterVersion(Long isMasterVersion) {
            instance.setIsMasterVersion(isMasterVersion);
            return this;
        }

        public Builder versionID(String versionID) {
            instance.setVersionID(versionID);
            return this;
        }

        public FgApplicationDTO build() {
            return instance;
        }
    }
}
