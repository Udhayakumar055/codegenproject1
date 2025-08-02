package com.bsit.codegeneration.dto;

public class ScfFileEventsDTO {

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

    private String anchorCrn;

    private String eventType;

    private String eventCode;

    private String eventName;

    private String eventSource;

    private String eventTarget;

    private String entityName;

    private Long recordCount;

    private String fileAttachRefNo;

    private String eventStatus;

    private String eventRemarks;

    private String fileName;

    private String fileMasterRefNo;

    private String eventBatchID;

    private String displaySource;

    private String displayTarget;

    private Long retriggerCount;

    private String eventFinpayID;

    private String fintechSource;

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

    public String getAnchorCrn() {
        return anchorCrn;
    }

    public void setAnchorCrn(String anchorCrn) {
        this.anchorCrn = anchorCrn;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getEventCode() {
        return eventCode;
    }

    public void setEventCode(String eventCode) {
        this.eventCode = eventCode;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getEventSource() {
        return eventSource;
    }

    public void setEventSource(String eventSource) {
        this.eventSource = eventSource;
    }

    public String getEventTarget() {
        return eventTarget;
    }

    public void setEventTarget(String eventTarget) {
        this.eventTarget = eventTarget;
    }

    public String getEntityName() {
        return entityName;
    }

    public void setEntityName(String entityName) {
        this.entityName = entityName;
    }

    public Long getRecordCount() {
        return recordCount;
    }

    public void setRecordCount(Long recordCount) {
        this.recordCount = recordCount;
    }

    public String getFileAttachRefNo() {
        return fileAttachRefNo;
    }

    public void setFileAttachRefNo(String fileAttachRefNo) {
        this.fileAttachRefNo = fileAttachRefNo;
    }

    public String getEventStatus() {
        return eventStatus;
    }

    public void setEventStatus(String eventStatus) {
        this.eventStatus = eventStatus;
    }

    public String getEventRemarks() {
        return eventRemarks;
    }

    public void setEventRemarks(String eventRemarks) {
        this.eventRemarks = eventRemarks;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileMasterRefNo() {
        return fileMasterRefNo;
    }

    public void setFileMasterRefNo(String fileMasterRefNo) {
        this.fileMasterRefNo = fileMasterRefNo;
    }

    public String getEventBatchID() {
        return eventBatchID;
    }

    public void setEventBatchID(String eventBatchID) {
        this.eventBatchID = eventBatchID;
    }

    public String getDisplaySource() {
        return displaySource;
    }

    public void setDisplaySource(String displaySource) {
        this.displaySource = displaySource;
    }

    public String getDisplayTarget() {
        return displayTarget;
    }

    public void setDisplayTarget(String displayTarget) {
        this.displayTarget = displayTarget;
    }

    public Long getRetriggerCount() {
        return retriggerCount;
    }

    public void setRetriggerCount(Long retriggerCount) {
        this.retriggerCount = retriggerCount;
    }

    public String getEventFinpayID() {
        return eventFinpayID;
    }

    public void setEventFinpayID(String eventFinpayID) {
        this.eventFinpayID = eventFinpayID;
    }

    public String getFintechSource() {
        return fintechSource;
    }

    public void setFintechSource(String fintechSource) {
        this.fintechSource = fintechSource;
    }

    public static class Builder {

        private ScfFileEventsDTO instance = new ScfFileEventsDTO();;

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

        public Builder anchorCrn(String anchorCrn) {
            instance.setAnchorCrn(anchorCrn);
            return this;
        }

        public Builder eventType(String eventType) {
            instance.setEventType(eventType);
            return this;
        }

        public Builder eventCode(String eventCode) {
            instance.setEventCode(eventCode);
            return this;
        }

        public Builder eventName(String eventName) {
            instance.setEventName(eventName);
            return this;
        }

        public Builder eventSource(String eventSource) {
            instance.setEventSource(eventSource);
            return this;
        }

        public Builder eventTarget(String eventTarget) {
            instance.setEventTarget(eventTarget);
            return this;
        }

        public Builder entityName(String entityName) {
            instance.setEntityName(entityName);
            return this;
        }

        public Builder recordCount(Long recordCount) {
            instance.setRecordCount(recordCount);
            return this;
        }

        public Builder fileAttachRefNo(String fileAttachRefNo) {
            instance.setFileAttachRefNo(fileAttachRefNo);
            return this;
        }

        public Builder eventStatus(String eventStatus) {
            instance.setEventStatus(eventStatus);
            return this;
        }

        public Builder eventRemarks(String eventRemarks) {
            instance.setEventRemarks(eventRemarks);
            return this;
        }

        public Builder fileName(String fileName) {
            instance.setFileName(fileName);
            return this;
        }

        public Builder fileMasterRefNo(String fileMasterRefNo) {
            instance.setFileMasterRefNo(fileMasterRefNo);
            return this;
        }

        public Builder eventBatchID(String eventBatchID) {
            instance.setEventBatchID(eventBatchID);
            return this;
        }

        public Builder displaySource(String displaySource) {
            instance.setDisplaySource(displaySource);
            return this;
        }

        public Builder displayTarget(String displayTarget) {
            instance.setDisplayTarget(displayTarget);
            return this;
        }

        public Builder retriggerCount(Long retriggerCount) {
            instance.setRetriggerCount(retriggerCount);
            return this;
        }

        public Builder eventFinpayID(String eventFinpayID) {
            instance.setEventFinpayID(eventFinpayID);
            return this;
        }

        public Builder fintechSource(String fintechSource) {
            instance.setFintechSource(fintechSource);
            return this;
        }

        public ScfFileEventsDTO build() {
            return instance;
        }
    }
}
