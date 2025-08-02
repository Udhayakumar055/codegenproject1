package com.bsit.codegeneration.dto;

public class FgModProductEventDTO {

    private Long ID;

    private Long versionID;

    private Long isMasterVersion;

    private String referenceID;

    private String parentRefID;

    private Long parentVersionID;

    private String typeCode;

    private String subTypeCode;

    private String eventCode;

    private String eventStageCode;

    private Long eventFormID;

    private String eventBoRefNo;

    private String eventBoCode;

    private String entityRefID;

    private Long entityVersionNo;

    private String entityTypeCode;

    private String entitySubTypeCode;

    private String entityBoRefNo;

    private String entityBoCode;

    private String template;

    private String stageCode;

    private String activeCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String processID;

    private String eventStatusCode;

    private String eventTypeCode;

    private String eventSubTypeCode;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public Long getVersionID() {
        return versionID;
    }

    public void setVersionID(Long versionID) {
        this.versionID = versionID;
    }

    public Long getIsMasterVersion() {
        return isMasterVersion;
    }

    public void setIsMasterVersion(Long isMasterVersion) {
        this.isMasterVersion = isMasterVersion;
    }

    public String getReferenceID() {
        return referenceID;
    }

    public void setReferenceID(String referenceID) {
        this.referenceID = referenceID;
    }

    public String getParentRefID() {
        return parentRefID;
    }

    public void setParentRefID(String parentRefID) {
        this.parentRefID = parentRefID;
    }

    public Long getParentVersionID() {
        return parentVersionID;
    }

    public void setParentVersionID(Long parentVersionID) {
        this.parentVersionID = parentVersionID;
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

    public String getEventCode() {
        return eventCode;
    }

    public void setEventCode(String eventCode) {
        this.eventCode = eventCode;
    }

    public String getEventStageCode() {
        return eventStageCode;
    }

    public void setEventStageCode(String eventStageCode) {
        this.eventStageCode = eventStageCode;
    }

    public Long getEventFormID() {
        return eventFormID;
    }

    public void setEventFormID(Long eventFormID) {
        this.eventFormID = eventFormID;
    }

    public String getEventBoRefNo() {
        return eventBoRefNo;
    }

    public void setEventBoRefNo(String eventBoRefNo) {
        this.eventBoRefNo = eventBoRefNo;
    }

    public String getEventBoCode() {
        return eventBoCode;
    }

    public void setEventBoCode(String eventBoCode) {
        this.eventBoCode = eventBoCode;
    }

    public String getEntityRefID() {
        return entityRefID;
    }

    public void setEntityRefID(String entityRefID) {
        this.entityRefID = entityRefID;
    }

    public Long getEntityVersionNo() {
        return entityVersionNo;
    }

    public void setEntityVersionNo(Long entityVersionNo) {
        this.entityVersionNo = entityVersionNo;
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

    public String getEntityBoRefNo() {
        return entityBoRefNo;
    }

    public void setEntityBoRefNo(String entityBoRefNo) {
        this.entityBoRefNo = entityBoRefNo;
    }

    public String getEntityBoCode() {
        return entityBoCode;
    }

    public void setEntityBoCode(String entityBoCode) {
        this.entityBoCode = entityBoCode;
    }

    public String getTemplate() {
        return template;
    }

    public void setTemplate(String template) {
        this.template = template;
    }

    public String getStageCode() {
        return stageCode;
    }

    public void setStageCode(String stageCode) {
        this.stageCode = stageCode;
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

    public String getProcessID() {
        return processID;
    }

    public void setProcessID(String processID) {
        this.processID = processID;
    }

    public String getEventStatusCode() {
        return eventStatusCode;
    }

    public void setEventStatusCode(String eventStatusCode) {
        this.eventStatusCode = eventStatusCode;
    }

    public String getEventTypeCode() {
        return eventTypeCode;
    }

    public void setEventTypeCode(String eventTypeCode) {
        this.eventTypeCode = eventTypeCode;
    }

    public String getEventSubTypeCode() {
        return eventSubTypeCode;
    }

    public void setEventSubTypeCode(String eventSubTypeCode) {
        this.eventSubTypeCode = eventSubTypeCode;
    }

    public static class Builder {

        private FgModProductEventDTO instance = new FgModProductEventDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder versionID(Long versionID) {
            instance.setVersionID(versionID);
            return this;
        }

        public Builder isMasterVersion(Long isMasterVersion) {
            instance.setIsMasterVersion(isMasterVersion);
            return this;
        }

        public Builder referenceID(String referenceID) {
            instance.setReferenceID(referenceID);
            return this;
        }

        public Builder parentRefID(String parentRefID) {
            instance.setParentRefID(parentRefID);
            return this;
        }

        public Builder parentVersionID(Long parentVersionID) {
            instance.setParentVersionID(parentVersionID);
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

        public Builder eventCode(String eventCode) {
            instance.setEventCode(eventCode);
            return this;
        }

        public Builder eventStageCode(String eventStageCode) {
            instance.setEventStageCode(eventStageCode);
            return this;
        }

        public Builder eventFormID(Long eventFormID) {
            instance.setEventFormID(eventFormID);
            return this;
        }

        public Builder eventBoRefNo(String eventBoRefNo) {
            instance.setEventBoRefNo(eventBoRefNo);
            return this;
        }

        public Builder eventBoCode(String eventBoCode) {
            instance.setEventBoCode(eventBoCode);
            return this;
        }

        public Builder entityRefID(String entityRefID) {
            instance.setEntityRefID(entityRefID);
            return this;
        }

        public Builder entityVersionNo(Long entityVersionNo) {
            instance.setEntityVersionNo(entityVersionNo);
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

        public Builder entityBoRefNo(String entityBoRefNo) {
            instance.setEntityBoRefNo(entityBoRefNo);
            return this;
        }

        public Builder entityBoCode(String entityBoCode) {
            instance.setEntityBoCode(entityBoCode);
            return this;
        }

        public Builder template(String template) {
            instance.setTemplate(template);
            return this;
        }

        public Builder stageCode(String stageCode) {
            instance.setStageCode(stageCode);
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

        public Builder processID(String processID) {
            instance.setProcessID(processID);
            return this;
        }

        public Builder eventStatusCode(String eventStatusCode) {
            instance.setEventStatusCode(eventStatusCode);
            return this;
        }

        public Builder eventTypeCode(String eventTypeCode) {
            instance.setEventTypeCode(eventTypeCode);
            return this;
        }

        public Builder eventSubTypeCode(String eventSubTypeCode) {
            instance.setEventSubTypeCode(eventSubTypeCode);
            return this;
        }

        public FgModProductEventDTO build() {
            return instance;
        }
    }
}
