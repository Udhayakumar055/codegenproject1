package com.bsit.codegeneration.dto;

public class FgPreferencesRelationDTO {

    private Long ID;

    private String prefCategoryCode;

    private String prefTypeCode;

    private String prefCode;

    private String scopeCode;

    private String scopeValue;

    private String description;

    private String activeCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private Long lastAuthorisedBy;

    private String lastAuthorisedOn;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getPrefCategoryCode() {
        return prefCategoryCode;
    }

    public void setPrefCategoryCode(String prefCategoryCode) {
        this.prefCategoryCode = prefCategoryCode;
    }

    public String getPrefTypeCode() {
        return prefTypeCode;
    }

    public void setPrefTypeCode(String prefTypeCode) {
        this.prefTypeCode = prefTypeCode;
    }

    public String getPrefCode() {
        return prefCode;
    }

    public void setPrefCode(String prefCode) {
        this.prefCode = prefCode;
    }

    public String getScopeCode() {
        return scopeCode;
    }

    public void setScopeCode(String scopeCode) {
        this.scopeCode = scopeCode;
    }

    public String getScopeValue() {
        return scopeValue;
    }

    public void setScopeValue(String scopeValue) {
        this.scopeValue = scopeValue;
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

    public Long getLastAuthorisedBy() {
        return lastAuthorisedBy;
    }

    public void setLastAuthorisedBy(Long lastAuthorisedBy) {
        this.lastAuthorisedBy = lastAuthorisedBy;
    }

    public String getLastAuthorisedOn() {
        return lastAuthorisedOn;
    }

    public void setLastAuthorisedOn(String lastAuthorisedOn) {
        this.lastAuthorisedOn = lastAuthorisedOn;
    }

    public static class Builder {

        private FgPreferencesRelationDTO instance = new FgPreferencesRelationDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder prefCategoryCode(String prefCategoryCode) {
            instance.setPrefCategoryCode(prefCategoryCode);
            return this;
        }

        public Builder prefTypeCode(String prefTypeCode) {
            instance.setPrefTypeCode(prefTypeCode);
            return this;
        }

        public Builder prefCode(String prefCode) {
            instance.setPrefCode(prefCode);
            return this;
        }

        public Builder scopeCode(String scopeCode) {
            instance.setScopeCode(scopeCode);
            return this;
        }

        public Builder scopeValue(String scopeValue) {
            instance.setScopeValue(scopeValue);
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

        public Builder lastAuthorisedBy(Long lastAuthorisedBy) {
            instance.setLastAuthorisedBy(lastAuthorisedBy);
            return this;
        }

        public Builder lastAuthorisedOn(String lastAuthorisedOn) {
            instance.setLastAuthorisedOn(lastAuthorisedOn);
            return this;
        }

        public FgPreferencesRelationDTO build() {
            return instance;
        }
    }
}
