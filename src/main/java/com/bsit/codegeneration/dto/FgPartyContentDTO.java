package com.bsit.codegeneration.dto;

public class FgPartyContentDTO {

    private Long ID;

    private Long partyID;

    private Long partyVersionID;

    private String partySubType;

    private String partyCode;

    private String contentTypeCode;

    private String contentSubTypeCode;

    private String contentDocNo;

    private String contentFileName;

    private String contentStorageCode;

    private String contentAttachmentID;

    private String contentDmsID;

    private String contentDmsURL;

    private String contentTags;

    private String comments;

    private String activeCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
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

    public String getPartySubType() {
        return partySubType;
    }

    public void setPartySubType(String partySubType) {
        this.partySubType = partySubType;
    }

    public String getPartyCode() {
        return partyCode;
    }

    public void setPartyCode(String partyCode) {
        this.partyCode = partyCode;
    }

    public String getContentTypeCode() {
        return contentTypeCode;
    }

    public void setContentTypeCode(String contentTypeCode) {
        this.contentTypeCode = contentTypeCode;
    }

    public String getContentSubTypeCode() {
        return contentSubTypeCode;
    }

    public void setContentSubTypeCode(String contentSubTypeCode) {
        this.contentSubTypeCode = contentSubTypeCode;
    }

    public String getContentDocNo() {
        return contentDocNo;
    }

    public void setContentDocNo(String contentDocNo) {
        this.contentDocNo = contentDocNo;
    }

    public String getContentFileName() {
        return contentFileName;
    }

    public void setContentFileName(String contentFileName) {
        this.contentFileName = contentFileName;
    }

    public String getContentStorageCode() {
        return contentStorageCode;
    }

    public void setContentStorageCode(String contentStorageCode) {
        this.contentStorageCode = contentStorageCode;
    }

    public String getContentAttachmentID() {
        return contentAttachmentID;
    }

    public void setContentAttachmentID(String contentAttachmentID) {
        this.contentAttachmentID = contentAttachmentID;
    }

    public String getContentDmsID() {
        return contentDmsID;
    }

    public void setContentDmsID(String contentDmsID) {
        this.contentDmsID = contentDmsID;
    }

    public String getContentDmsURL() {
        return contentDmsURL;
    }

    public void setContentDmsURL(String contentDmsURL) {
        this.contentDmsURL = contentDmsURL;
    }

    public String getContentTags() {
        return contentTags;
    }

    public void setContentTags(String contentTags) {
        this.contentTags = contentTags;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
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

    public static class Builder {

        private FgPartyContentDTO instance = new FgPartyContentDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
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

        public Builder partySubType(String partySubType) {
            instance.setPartySubType(partySubType);
            return this;
        }

        public Builder partyCode(String partyCode) {
            instance.setPartyCode(partyCode);
            return this;
        }

        public Builder contentTypeCode(String contentTypeCode) {
            instance.setContentTypeCode(contentTypeCode);
            return this;
        }

        public Builder contentSubTypeCode(String contentSubTypeCode) {
            instance.setContentSubTypeCode(contentSubTypeCode);
            return this;
        }

        public Builder contentDocNo(String contentDocNo) {
            instance.setContentDocNo(contentDocNo);
            return this;
        }

        public Builder contentFileName(String contentFileName) {
            instance.setContentFileName(contentFileName);
            return this;
        }

        public Builder contentStorageCode(String contentStorageCode) {
            instance.setContentStorageCode(contentStorageCode);
            return this;
        }

        public Builder contentAttachmentID(String contentAttachmentID) {
            instance.setContentAttachmentID(contentAttachmentID);
            return this;
        }

        public Builder contentDmsID(String contentDmsID) {
            instance.setContentDmsID(contentDmsID);
            return this;
        }

        public Builder contentDmsURL(String contentDmsURL) {
            instance.setContentDmsURL(contentDmsURL);
            return this;
        }

        public Builder contentTags(String contentTags) {
            instance.setContentTags(contentTags);
            return this;
        }

        public Builder comments(String comments) {
            instance.setComments(comments);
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

        public FgPartyContentDTO build() {
            return instance;
        }
    }
}
