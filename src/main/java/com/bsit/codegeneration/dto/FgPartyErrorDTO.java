package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FgPartyErrorDTO {

    private Long ignore;

    private String category;

    private String severity;

    private String typeCode;

    private String subTypeCode;

    private String partyReferenceID;

    private String partyCode;

    private String message;

    private String details;

    private java.time.LocalDateTime createdOn;

    private java.time.LocalDateTime lastUpdatedOn;

    private String parentPartyCode;

    public Long getIgnore() {
        return ignore;
    }

    public void setIgnore(Long ignore) {
        this.ignore = ignore;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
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

    public String getPartyReferenceID() {
        return partyReferenceID;
    }

    public void setPartyReferenceID(String partyReferenceID) {
        this.partyReferenceID = partyReferenceID;
    }

    public String getPartyCode() {
        return partyCode;
    }

    public void setPartyCode(String partyCode) {
        this.partyCode = partyCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public java.time.LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(java.time.LocalDateTime createdOn) {
        this.createdOn = createdOn;
    }

    public java.time.LocalDateTime getLastUpdatedOn() {
        return lastUpdatedOn;
    }

    public void setLastUpdatedOn(java.time.LocalDateTime lastUpdatedOn) {
        this.lastUpdatedOn = lastUpdatedOn;
    }

    public String getParentPartyCode() {
        return parentPartyCode;
    }

    public void setParentPartyCode(String parentPartyCode) {
        this.parentPartyCode = parentPartyCode;
    }

    public static class Builder {

        private FgPartyErrorDTO instance = new FgPartyErrorDTO();;

        public Builder ignore(Long ignore) {
            instance.setIgnore(ignore);
            return this;
        }

        public Builder category(String category) {
            instance.setCategory(category);
            return this;
        }

        public Builder severity(String severity) {
            instance.setSeverity(severity);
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

        public Builder partyReferenceID(String partyReferenceID) {
            instance.setPartyReferenceID(partyReferenceID);
            return this;
        }

        public Builder partyCode(String partyCode) {
            instance.setPartyCode(partyCode);
            return this;
        }

        public Builder message(String message) {
            instance.setMessage(message);
            return this;
        }

        public Builder details(String details) {
            instance.setDetails(details);
            return this;
        }

        public Builder createdOn(java.time.LocalDateTime createdOn) {
            instance.setCreatedOn(createdOn);
            return this;
        }

        public Builder lastUpdatedOn(java.time.LocalDateTime lastUpdatedOn) {
            instance.setLastUpdatedOn(lastUpdatedOn);
            return this;
        }

        public Builder parentPartyCode(String parentPartyCode) {
            instance.setParentPartyCode(parentPartyCode);
            return this;
        }

        public FgPartyErrorDTO build() {
            return instance;
        }
    }
}
