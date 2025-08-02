package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FgCaseAttachmentDTO {

    private Long ID;

    private String referenceID;

    private String applicantPartyCode;

    private String applicantRefID;

    private String issuingPartyCode;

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

    private Long versionID;

    private Long isMasterVersion;

    private String processID;

    private String uploadRefID;

    private String fgFileTitle;

    private String fgDocPurpose;

    private String fgFilename;

    private String fgFiletype;

    private String fgFilesize;

    private java.time.LocalDateTime fgFileCreatedOn;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getReferenceID() {
        return referenceID;
    }

    public void setReferenceID(String referenceID) {
        this.referenceID = referenceID;
    }

    public String getApplicantPartyCode() {
        return applicantPartyCode;
    }

    public void setApplicantPartyCode(String applicantPartyCode) {
        this.applicantPartyCode = applicantPartyCode;
    }

    public String getApplicantRefID() {
        return applicantRefID;
    }

    public void setApplicantRefID(String applicantRefID) {
        this.applicantRefID = applicantRefID;
    }

    public String getIssuingPartyCode() {
        return issuingPartyCode;
    }

    public void setIssuingPartyCode(String issuingPartyCode) {
        this.issuingPartyCode = issuingPartyCode;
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

    public String getProcessID() {
        return processID;
    }

    public void setProcessID(String processID) {
        this.processID = processID;
    }

    public String getUploadRefID() {
        return uploadRefID;
    }

    public void setUploadRefID(String uploadRefID) {
        this.uploadRefID = uploadRefID;
    }

    public String getFgFileTitle() {
        return fgFileTitle;
    }

    public void setFgFileTitle(String fgFileTitle) {
        this.fgFileTitle = fgFileTitle;
    }

    public String getFgDocPurpose() {
        return fgDocPurpose;
    }

    public void setFgDocPurpose(String fgDocPurpose) {
        this.fgDocPurpose = fgDocPurpose;
    }

    public String getFgFilename() {
        return fgFilename;
    }

    public void setFgFilename(String fgFilename) {
        this.fgFilename = fgFilename;
    }

    public String getFgFiletype() {
        return fgFiletype;
    }

    public void setFgFiletype(String fgFiletype) {
        this.fgFiletype = fgFiletype;
    }

    public String getFgFilesize() {
        return fgFilesize;
    }

    public void setFgFilesize(String fgFilesize) {
        this.fgFilesize = fgFilesize;
    }

    public java.time.LocalDateTime getFgFileCreatedOn() {
        return fgFileCreatedOn;
    }

    public void setFgFileCreatedOn(java.time.LocalDateTime fgFileCreatedOn) {
        this.fgFileCreatedOn = fgFileCreatedOn;
    }

    public static class Builder {

        private FgCaseAttachmentDTO instance = new FgCaseAttachmentDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder referenceID(String referenceID) {
            instance.setReferenceID(referenceID);
            return this;
        }

        public Builder applicantPartyCode(String applicantPartyCode) {
            instance.setApplicantPartyCode(applicantPartyCode);
            return this;
        }

        public Builder applicantRefID(String applicantRefID) {
            instance.setApplicantRefID(applicantRefID);
            return this;
        }

        public Builder issuingPartyCode(String issuingPartyCode) {
            instance.setIssuingPartyCode(issuingPartyCode);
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

        public Builder versionID(Long versionID) {
            instance.setVersionID(versionID);
            return this;
        }

        public Builder isMasterVersion(Long isMasterVersion) {
            instance.setIsMasterVersion(isMasterVersion);
            return this;
        }

        public Builder processID(String processID) {
            instance.setProcessID(processID);
            return this;
        }

        public Builder uploadRefID(String uploadRefID) {
            instance.setUploadRefID(uploadRefID);
            return this;
        }

        public Builder fgFileTitle(String fgFileTitle) {
            instance.setFgFileTitle(fgFileTitle);
            return this;
        }

        public Builder fgDocPurpose(String fgDocPurpose) {
            instance.setFgDocPurpose(fgDocPurpose);
            return this;
        }

        public Builder fgFilename(String fgFilename) {
            instance.setFgFilename(fgFilename);
            return this;
        }

        public Builder fgFiletype(String fgFiletype) {
            instance.setFgFiletype(fgFiletype);
            return this;
        }

        public Builder fgFilesize(String fgFilesize) {
            instance.setFgFilesize(fgFilesize);
            return this;
        }

        public Builder fgFileCreatedOn(java.time.LocalDateTime fgFileCreatedOn) {
            instance.setFgFileCreatedOn(fgFileCreatedOn);
            return this;
        }

        public FgCaseAttachmentDTO build() {
            return instance;
        }
    }
}
