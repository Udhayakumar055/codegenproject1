package com.bsit.codegeneration.dto;

public class FgProductWfActHistoryDTO {

    private String wfProcessID;

    private String wfDefinitionID;

    private String wfActivityID;

    private String wfActivityTypeCode;

    private String perfPartyCode;

    private String perfPartyUserCode;

    private String wfActivityStartDate;

    private String wfActivityEndDate;

    private String wfActivityResultCode;

    private String wfActivityActionCode;

    private String activeCode;

    private String statusCode;

    private Long createdBy;

    private String createdOn;

    private Long lastUpdatedBy;

    private String lastUpdatedOn;

    private Long lastAuthorisedBy;

    private String lastAuthorisedOn;

    private String stageCode;

    private String message;

    private String wfTaskName;

    private String entityRefID;

    private Long entityVersionID;

    private String entityTypeCode;

    private String entitySubTypeCode;

    private String ID;

    private String taskConsent;

    private Long isTaskConsent;

    public String getWfProcessID() {
        return wfProcessID;
    }

    public void setWfProcessID(String wfProcessID) {
        this.wfProcessID = wfProcessID;
    }

    public String getWfDefinitionID() {
        return wfDefinitionID;
    }

    public void setWfDefinitionID(String wfDefinitionID) {
        this.wfDefinitionID = wfDefinitionID;
    }

    public String getWfActivityID() {
        return wfActivityID;
    }

    public void setWfActivityID(String wfActivityID) {
        this.wfActivityID = wfActivityID;
    }

    public String getWfActivityTypeCode() {
        return wfActivityTypeCode;
    }

    public void setWfActivityTypeCode(String wfActivityTypeCode) {
        this.wfActivityTypeCode = wfActivityTypeCode;
    }

    public String getPerfPartyCode() {
        return perfPartyCode;
    }

    public void setPerfPartyCode(String perfPartyCode) {
        this.perfPartyCode = perfPartyCode;
    }

    public String getPerfPartyUserCode() {
        return perfPartyUserCode;
    }

    public void setPerfPartyUserCode(String perfPartyUserCode) {
        this.perfPartyUserCode = perfPartyUserCode;
    }

    public String getWfActivityStartDate() {
        return wfActivityStartDate;
    }

    public void setWfActivityStartDate(String wfActivityStartDate) {
        this.wfActivityStartDate = wfActivityStartDate;
    }

    public String getWfActivityEndDate() {
        return wfActivityEndDate;
    }

    public void setWfActivityEndDate(String wfActivityEndDate) {
        this.wfActivityEndDate = wfActivityEndDate;
    }

    public String getWfActivityResultCode() {
        return wfActivityResultCode;
    }

    public void setWfActivityResultCode(String wfActivityResultCode) {
        this.wfActivityResultCode = wfActivityResultCode;
    }

    public String getWfActivityActionCode() {
        return wfActivityActionCode;
    }

    public void setWfActivityActionCode(String wfActivityActionCode) {
        this.wfActivityActionCode = wfActivityActionCode;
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

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public String getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(String createdOn) {
        this.createdOn = createdOn;
    }

    public Long getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    public void setLastUpdatedBy(Long lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy;
    }

    public String getLastUpdatedOn() {
        return lastUpdatedOn;
    }

    public void setLastUpdatedOn(String lastUpdatedOn) {
        this.lastUpdatedOn = lastUpdatedOn;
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

    public String getStageCode() {
        return stageCode;
    }

    public void setStageCode(String stageCode) {
        this.stageCode = stageCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getWfTaskName() {
        return wfTaskName;
    }

    public void setWfTaskName(String wfTaskName) {
        this.wfTaskName = wfTaskName;
    }

    public String getEntityRefID() {
        return entityRefID;
    }

    public void setEntityRefID(String entityRefID) {
        this.entityRefID = entityRefID;
    }

    public Long getEntityVersionID() {
        return entityVersionID;
    }

    public void setEntityVersionID(Long entityVersionID) {
        this.entityVersionID = entityVersionID;
    }

    public String getEntityTypeCode() {
        return entityTypeCode;
    }

    public void setEntityTypeCode(String entityTypeCode) {
        this.entityTypeCode = entityTypeCode;
    }

    public String getEntitySubTypeCode() {
        return entitySubTypeCode;
    }

    public void setEntitySubTypeCode(String entitySubTypeCode) {
        this.entitySubTypeCode = entitySubTypeCode;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getTaskConsent() {
        return taskConsent;
    }

    public void setTaskConsent(String taskConsent) {
        this.taskConsent = taskConsent;
    }

    public Long getIsTaskConsent() {
        return isTaskConsent;
    }

    public void setIsTaskConsent(Long isTaskConsent) {
        this.isTaskConsent = isTaskConsent;
    }

    public static class Builder {

        private FgProductWfActHistoryDTO instance = new FgProductWfActHistoryDTO();;

        public Builder wfProcessID(String wfProcessID) {
            instance.setWfProcessID(wfProcessID);
            return this;
        }

        public Builder wfDefinitionID(String wfDefinitionID) {
            instance.setWfDefinitionID(wfDefinitionID);
            return this;
        }

        public Builder wfActivityID(String wfActivityID) {
            instance.setWfActivityID(wfActivityID);
            return this;
        }

        public Builder wfActivityTypeCode(String wfActivityTypeCode) {
            instance.setWfActivityTypeCode(wfActivityTypeCode);
            return this;
        }

        public Builder perfPartyCode(String perfPartyCode) {
            instance.setPerfPartyCode(perfPartyCode);
            return this;
        }

        public Builder perfPartyUserCode(String perfPartyUserCode) {
            instance.setPerfPartyUserCode(perfPartyUserCode);
            return this;
        }

        public Builder wfActivityStartDate(String wfActivityStartDate) {
            instance.setWfActivityStartDate(wfActivityStartDate);
            return this;
        }

        public Builder wfActivityEndDate(String wfActivityEndDate) {
            instance.setWfActivityEndDate(wfActivityEndDate);
            return this;
        }

        public Builder wfActivityResultCode(String wfActivityResultCode) {
            instance.setWfActivityResultCode(wfActivityResultCode);
            return this;
        }

        public Builder wfActivityActionCode(String wfActivityActionCode) {
            instance.setWfActivityActionCode(wfActivityActionCode);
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

        public Builder createdBy(Long createdBy) {
            instance.setCreatedBy(createdBy);
            return this;
        }

        public Builder createdOn(String createdOn) {
            instance.setCreatedOn(createdOn);
            return this;
        }

        public Builder lastUpdatedBy(Long lastUpdatedBy) {
            instance.setLastUpdatedBy(lastUpdatedBy);
            return this;
        }

        public Builder lastUpdatedOn(String lastUpdatedOn) {
            instance.setLastUpdatedOn(lastUpdatedOn);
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

        public Builder stageCode(String stageCode) {
            instance.setStageCode(stageCode);
            return this;
        }

        public Builder message(String message) {
            instance.setMessage(message);
            return this;
        }

        public Builder wfTaskName(String wfTaskName) {
            instance.setWfTaskName(wfTaskName);
            return this;
        }

        public Builder entityRefID(String entityRefID) {
            instance.setEntityRefID(entityRefID);
            return this;
        }

        public Builder entityVersionID(Long entityVersionID) {
            instance.setEntityVersionID(entityVersionID);
            return this;
        }

        public Builder entityTypeCode(String entityTypeCode) {
            instance.setEntityTypeCode(entityTypeCode);
            return this;
        }

        public Builder entitySubTypeCode(String entitySubTypeCode) {
            instance.setEntitySubTypeCode(entitySubTypeCode);
            return this;
        }

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder taskConsent(String taskConsent) {
            instance.setTaskConsent(taskConsent);
            return this;
        }

        public Builder isTaskConsent(Long isTaskConsent) {
            instance.setIsTaskConsent(isTaskConsent);
            return this;
        }

        public FgProductWfActHistoryDTO build() {
            return instance;
        }
    }
}
