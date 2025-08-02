package com.bsit.codegeneration.dto;

public class FgModEiEventDTO {

    private Long ID;

    private String fileRefID;

    private String eventCode;

    private String eventDirectionCode;

    private String eventStatusCode;

    private String sourceEndpointCode;

    private String targetEndpointCode;

    private String eventReqFileName;

    private String eventRequestDate;

    private String eventRequest;

    private String eventResFileName;

    private String eventResponseDate;

    private String eventResponse;

    private String eventErrorFileName;

    private String eventErrorDate;

    private String eventError;

    private String activeCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private Long modEiFileID;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getFileRefID() {
        return fileRefID;
    }

    public void setFileRefID(String fileRefID) {
        this.fileRefID = fileRefID;
    }

    public String getEventCode() {
        return eventCode;
    }

    public void setEventCode(String eventCode) {
        this.eventCode = eventCode;
    }

    public String getEventDirectionCode() {
        return eventDirectionCode;
    }

    public void setEventDirectionCode(String eventDirectionCode) {
        this.eventDirectionCode = eventDirectionCode;
    }

    public String getEventStatusCode() {
        return eventStatusCode;
    }

    public void setEventStatusCode(String eventStatusCode) {
        this.eventStatusCode = eventStatusCode;
    }

    public String getSourceEndpointCode() {
        return sourceEndpointCode;
    }

    public void setSourceEndpointCode(String sourceEndpointCode) {
        this.sourceEndpointCode = sourceEndpointCode;
    }

    public String getTargetEndpointCode() {
        return targetEndpointCode;
    }

    public void setTargetEndpointCode(String targetEndpointCode) {
        this.targetEndpointCode = targetEndpointCode;
    }

    public String getEventReqFileName() {
        return eventReqFileName;
    }

    public void setEventReqFileName(String eventReqFileName) {
        this.eventReqFileName = eventReqFileName;
    }

    public String getEventRequestDate() {
        return eventRequestDate;
    }

    public void setEventRequestDate(String eventRequestDate) {
        this.eventRequestDate = eventRequestDate;
    }

    public String getEventRequest() {
        return eventRequest;
    }

    public void setEventRequest(String eventRequest) {
        this.eventRequest = eventRequest;
    }

    public String getEventResFileName() {
        return eventResFileName;
    }

    public void setEventResFileName(String eventResFileName) {
        this.eventResFileName = eventResFileName;
    }

    public String getEventResponseDate() {
        return eventResponseDate;
    }

    public void setEventResponseDate(String eventResponseDate) {
        this.eventResponseDate = eventResponseDate;
    }

    public String getEventResponse() {
        return eventResponse;
    }

    public void setEventResponse(String eventResponse) {
        this.eventResponse = eventResponse;
    }

    public String getEventErrorFileName() {
        return eventErrorFileName;
    }

    public void setEventErrorFileName(String eventErrorFileName) {
        this.eventErrorFileName = eventErrorFileName;
    }

    public String getEventErrorDate() {
        return eventErrorDate;
    }

    public void setEventErrorDate(String eventErrorDate) {
        this.eventErrorDate = eventErrorDate;
    }

    public String getEventError() {
        return eventError;
    }

    public void setEventError(String eventError) {
        this.eventError = eventError;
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

    public Long getModEiFileID() {
        return modEiFileID;
    }

    public void setModEiFileID(Long modEiFileID) {
        this.modEiFileID = modEiFileID;
    }

    public static class Builder {

        private FgModEiEventDTO instance = new FgModEiEventDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder fileRefID(String fileRefID) {
            instance.setFileRefID(fileRefID);
            return this;
        }

        public Builder eventCode(String eventCode) {
            instance.setEventCode(eventCode);
            return this;
        }

        public Builder eventDirectionCode(String eventDirectionCode) {
            instance.setEventDirectionCode(eventDirectionCode);
            return this;
        }

        public Builder eventStatusCode(String eventStatusCode) {
            instance.setEventStatusCode(eventStatusCode);
            return this;
        }

        public Builder sourceEndpointCode(String sourceEndpointCode) {
            instance.setSourceEndpointCode(sourceEndpointCode);
            return this;
        }

        public Builder targetEndpointCode(String targetEndpointCode) {
            instance.setTargetEndpointCode(targetEndpointCode);
            return this;
        }

        public Builder eventReqFileName(String eventReqFileName) {
            instance.setEventReqFileName(eventReqFileName);
            return this;
        }

        public Builder eventRequestDate(String eventRequestDate) {
            instance.setEventRequestDate(eventRequestDate);
            return this;
        }

        public Builder eventRequest(String eventRequest) {
            instance.setEventRequest(eventRequest);
            return this;
        }

        public Builder eventResFileName(String eventResFileName) {
            instance.setEventResFileName(eventResFileName);
            return this;
        }

        public Builder eventResponseDate(String eventResponseDate) {
            instance.setEventResponseDate(eventResponseDate);
            return this;
        }

        public Builder eventResponse(String eventResponse) {
            instance.setEventResponse(eventResponse);
            return this;
        }

        public Builder eventErrorFileName(String eventErrorFileName) {
            instance.setEventErrorFileName(eventErrorFileName);
            return this;
        }

        public Builder eventErrorDate(String eventErrorDate) {
            instance.setEventErrorDate(eventErrorDate);
            return this;
        }

        public Builder eventError(String eventError) {
            instance.setEventError(eventError);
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

        public Builder modEiFileID(Long modEiFileID) {
            instance.setModEiFileID(modEiFileID);
            return this;
        }

        public FgModEiEventDTO build() {
            return instance;
        }
    }
}
