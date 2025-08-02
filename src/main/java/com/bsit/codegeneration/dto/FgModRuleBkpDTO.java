package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FgModRuleBkpDTO {

    private Long ID;

    private String partyTypeCode;

    private String partySubTypeCode;

    private String ruleTypeCode;

    private String partyCode;

    private String name;

    private String referenceID;

    private String ruleObject;

    private String description;

    private String activeCode;

    private String statusCode;

    private String deploymentID;

    private java.time.LocalDateTime deploymentTime;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String typeCode;

    private String subTypeCode;

    private String code;

    private String stageCode;

    private String authorisedRule;

    private Long isSync;

    private String syncTargetSubTypeCode;

    private String syncSourceSubTypeCode;

    private String lastSyncedOn;

    private String applicantParty;

    private String ownerPartyCode;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getPartyTypeCode() {
        return partyTypeCode;
    }

    public void setPartyTypeCode(String partyTypeCode) {
        this.partyTypeCode = partyTypeCode;
    }

    public String getPartySubTypeCode() {
        return partySubTypeCode;
    }

    public void setPartySubTypeCode(String partySubTypeCode) {
        this.partySubTypeCode = partySubTypeCode;
    }

    public String getRuleTypeCode() {
        return ruleTypeCode;
    }

    public void setRuleTypeCode(String ruleTypeCode) {
        this.ruleTypeCode = ruleTypeCode;
    }

    public String getPartyCode() {
        return partyCode;
    }

    public void setPartyCode(String partyCode) {
        this.partyCode = partyCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getReferenceID() {
        return referenceID;
    }

    public void setReferenceID(String referenceID) {
        this.referenceID = referenceID;
    }

    public String getRuleObject() {
        return ruleObject;
    }

    public void setRuleObject(String ruleObject) {
        this.ruleObject = ruleObject;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getActiveCode() {
        return activeCode;
    }

    public void setActiveCode(String activeCode) {
        this.activeCode = activeCode;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getDeploymentID() {
        return deploymentID;
    }

    public void setDeploymentID(String deploymentID) {
        this.deploymentID = deploymentID;
    }

    public java.time.LocalDateTime getDeploymentTime() {
        return deploymentTime;
    }

    public void setDeploymentTime(java.time.LocalDateTime deploymentTime) {
        this.deploymentTime = deploymentTime;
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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getStageCode() {
        return stageCode;
    }

    public void setStageCode(String stageCode) {
        this.stageCode = stageCode;
    }

    public String getAuthorisedRule() {
        return authorisedRule;
    }

    public void setAuthorisedRule(String authorisedRule) {
        this.authorisedRule = authorisedRule;
    }

    public Long getIsSync() {
        return isSync;
    }

    public void setIsSync(Long isSync) {
        this.isSync = isSync;
    }

    public String getSyncTargetSubTypeCode() {
        return syncTargetSubTypeCode;
    }

    public void setSyncTargetSubTypeCode(String syncTargetSubTypeCode) {
        this.syncTargetSubTypeCode = syncTargetSubTypeCode;
    }

    public String getSyncSourceSubTypeCode() {
        return syncSourceSubTypeCode;
    }

    public void setSyncSourceSubTypeCode(String syncSourceSubTypeCode) {
        this.syncSourceSubTypeCode = syncSourceSubTypeCode;
    }

    public String getLastSyncedOn() {
        return lastSyncedOn;
    }

    public void setLastSyncedOn(String lastSyncedOn) {
        this.lastSyncedOn = lastSyncedOn;
    }

    public String getApplicantParty() {
        return applicantParty;
    }

    public void setApplicantParty(String applicantParty) {
        this.applicantParty = applicantParty;
    }

    public String getOwnerPartyCode() {
        return ownerPartyCode;
    }

    public void setOwnerPartyCode(String ownerPartyCode) {
        this.ownerPartyCode = ownerPartyCode;
    }

    public static class Builder {

        private FgModRuleBkpDTO instance = new FgModRuleBkpDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder partyTypeCode(String partyTypeCode) {
            instance.setPartyTypeCode(partyTypeCode);
            return this;
        }

        public Builder partySubTypeCode(String partySubTypeCode) {
            instance.setPartySubTypeCode(partySubTypeCode);
            return this;
        }

        public Builder ruleTypeCode(String ruleTypeCode) {
            instance.setRuleTypeCode(ruleTypeCode);
            return this;
        }

        public Builder partyCode(String partyCode) {
            instance.setPartyCode(partyCode);
            return this;
        }

        public Builder name(String name) {
            instance.setName(name);
            return this;
        }

        public Builder referenceID(String referenceID) {
            instance.setReferenceID(referenceID);
            return this;
        }

        public Builder ruleObject(String ruleObject) {
            instance.setRuleObject(ruleObject);
            return this;
        }

        public Builder description(String description) {
            instance.setDescription(description);
            return this;
        }

        public Builder activeCode(String activeCode) {
            instance.setActiveCode(activeCode);
            return this;
        }

        public Builder statusCode(String statusCode) {
            instance.setStatusCode(statusCode);
            return this;
        }

        public Builder deploymentID(String deploymentID) {
            instance.setDeploymentID(deploymentID);
            return this;
        }

        public Builder deploymentTime(java.time.LocalDateTime deploymentTime) {
            instance.setDeploymentTime(deploymentTime);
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

        public Builder typeCode(String typeCode) {
            instance.setTypeCode(typeCode);
            return this;
        }

        public Builder subTypeCode(String subTypeCode) {
            instance.setSubTypeCode(subTypeCode);
            return this;
        }

        public Builder code(String code) {
            instance.setCode(code);
            return this;
        }

        public Builder stageCode(String stageCode) {
            instance.setStageCode(stageCode);
            return this;
        }

        public Builder authorisedRule(String authorisedRule) {
            instance.setAuthorisedRule(authorisedRule);
            return this;
        }

        public Builder isSync(Long isSync) {
            instance.setIsSync(isSync);
            return this;
        }

        public Builder syncTargetSubTypeCode(String syncTargetSubTypeCode) {
            instance.setSyncTargetSubTypeCode(syncTargetSubTypeCode);
            return this;
        }

        public Builder syncSourceSubTypeCode(String syncSourceSubTypeCode) {
            instance.setSyncSourceSubTypeCode(syncSourceSubTypeCode);
            return this;
        }

        public Builder lastSyncedOn(String lastSyncedOn) {
            instance.setLastSyncedOn(lastSyncedOn);
            return this;
        }

        public Builder applicantParty(String applicantParty) {
            instance.setApplicantParty(applicantParty);
            return this;
        }

        public Builder ownerPartyCode(String ownerPartyCode) {
            instance.setOwnerPartyCode(ownerPartyCode);
            return this;
        }

        public FgModRuleBkpDTO build() {
            return instance;
        }
    }
}
