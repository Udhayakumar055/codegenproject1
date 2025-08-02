package com.bsit.codegeneration.dto;

public class FgPartyEntityTypeDTO {

    private Long ID;

    private Long isEnabled;

    private String partyReferenceID;

    private String entityCategoryCode;

    private String entityTypeCode;

    private String userObjectType;

    private String userObjectReferenceID;

    private String activeCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String entityTypeName;

    private Long partyID;

    private Long partyVersionID;

    private Long userObjectID;

    private Long userObjectVersionID;

    private String template;

    private String entityAction;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public Long getIsEnabled() {
        return isEnabled;
    }

    public void setIsEnabled(Long isEnabled) {
        this.isEnabled = isEnabled;
    }

    public String getPartyReferenceID() {
        return partyReferenceID;
    }

    public void setPartyReferenceID(String partyReferenceID) {
        this.partyReferenceID = partyReferenceID;
    }

    public String getEntityCategoryCode() {
        return entityCategoryCode;
    }

    public void setEntityCategoryCode(String entityCategoryCode) {
        this.entityCategoryCode = entityCategoryCode;
    }

    public String getEntityTypeCode() {
        return entityTypeCode;
    }

    public void setEntityTypeCode(String entityTypeCode) {
        this.entityTypeCode = entityTypeCode;
    }

    public String getUserObjectType() {
        return userObjectType;
    }

    public void setUserObjectType(String userObjectType) {
        this.userObjectType = userObjectType;
    }

    public String getUserObjectReferenceID() {
        return userObjectReferenceID;
    }

    public void setUserObjectReferenceID(String userObjectReferenceID) {
        this.userObjectReferenceID = userObjectReferenceID;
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

    public String getEntityTypeName() {
        return entityTypeName;
    }

    public void setEntityTypeName(String entityTypeName) {
        this.entityTypeName = entityTypeName;
    }

    public Long getPartyID() {
        return partyID;
    }

    public void setPartyID(Long partyID) {
        this.partyID = partyID;
    }

    public Long getPartyVersionID() {
        return partyVersionID;
    }

    public void setPartyVersionID(Long partyVersionID) {
        this.partyVersionID = partyVersionID;
    }

    public Long getUserObjectID() {
        return userObjectID;
    }

    public void setUserObjectID(Long userObjectID) {
        this.userObjectID = userObjectID;
    }

    public Long getUserObjectVersionID() {
        return userObjectVersionID;
    }

    public void setUserObjectVersionID(Long userObjectVersionID) {
        this.userObjectVersionID = userObjectVersionID;
    }

    public String getTemplate() {
        return template;
    }

    public void setTemplate(String template) {
        this.template = template;
    }

    public String getEntityAction() {
        return entityAction;
    }

    public void setEntityAction(String entityAction) {
        this.entityAction = entityAction;
    }

    public static class Builder {

        private FgPartyEntityTypeDTO instance = new FgPartyEntityTypeDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder isEnabled(Long isEnabled) {
            instance.setIsEnabled(isEnabled);
            return this;
        }

        public Builder partyReferenceID(String partyReferenceID) {
            instance.setPartyReferenceID(partyReferenceID);
            return this;
        }

        public Builder entityCategoryCode(String entityCategoryCode) {
            instance.setEntityCategoryCode(entityCategoryCode);
            return this;
        }

        public Builder entityTypeCode(String entityTypeCode) {
            instance.setEntityTypeCode(entityTypeCode);
            return this;
        }

        public Builder userObjectType(String userObjectType) {
            instance.setUserObjectType(userObjectType);
            return this;
        }

        public Builder userObjectReferenceID(String userObjectReferenceID) {
            instance.setUserObjectReferenceID(userObjectReferenceID);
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

        public Builder entityTypeName(String entityTypeName) {
            instance.setEntityTypeName(entityTypeName);
            return this;
        }

        public Builder partyID(Long partyID) {
            instance.setPartyID(partyID);
            return this;
        }

        public Builder partyVersionID(Long partyVersionID) {
            instance.setPartyVersionID(partyVersionID);
            return this;
        }

        public Builder userObjectID(Long userObjectID) {
            instance.setUserObjectID(userObjectID);
            return this;
        }

        public Builder userObjectVersionID(Long userObjectVersionID) {
            instance.setUserObjectVersionID(userObjectVersionID);
            return this;
        }

        public Builder template(String template) {
            instance.setTemplate(template);
            return this;
        }

        public Builder entityAction(String entityAction) {
            instance.setEntityAction(entityAction);
            return this;
        }

        public FgPartyEntityTypeDTO build() {
            return instance;
        }
    }
}
