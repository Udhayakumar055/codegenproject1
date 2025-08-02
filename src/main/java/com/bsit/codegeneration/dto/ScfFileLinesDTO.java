package com.bsit.codegeneration.dto;

public class ScfFileLinesDTO {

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

    private String fileMasterRefNo;

    private Long lineNo;

    private String lineContent;

    private String lineContentHashValue;

    private String lineRecordType;

    private String lineStatus;

    private String lineStatusRemarks;

    private String lineHashValStatus;

    private String lineHashValRemarks;

    private String fileEventRefNo;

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

    public String getFileMasterRefNo() {
        return fileMasterRefNo;
    }

    public void setFileMasterRefNo(String fileMasterRefNo) {
        this.fileMasterRefNo = fileMasterRefNo;
    }

    public Long getLineNo() {
        return lineNo;
    }

    public void setLineNo(Long lineNo) {
        this.lineNo = lineNo;
    }

    public String getLineContent() {
        return lineContent;
    }

    public void setLineContent(String lineContent) {
        this.lineContent = lineContent;
    }

    public String getLineContentHashValue() {
        return lineContentHashValue;
    }

    public void setLineContentHashValue(String lineContentHashValue) {
        this.lineContentHashValue = lineContentHashValue;
    }

    public String getLineRecordType() {
        return lineRecordType;
    }

    public void setLineRecordType(String lineRecordType) {
        this.lineRecordType = lineRecordType;
    }

    public String getLineStatus() {
        return lineStatus;
    }

    public void setLineStatus(String lineStatus) {
        this.lineStatus = lineStatus;
    }

    public String getLineStatusRemarks() {
        return lineStatusRemarks;
    }

    public void setLineStatusRemarks(String lineStatusRemarks) {
        this.lineStatusRemarks = lineStatusRemarks;
    }

    public String getLineHashValStatus() {
        return lineHashValStatus;
    }

    public void setLineHashValStatus(String lineHashValStatus) {
        this.lineHashValStatus = lineHashValStatus;
    }

    public String getLineHashValRemarks() {
        return lineHashValRemarks;
    }

    public void setLineHashValRemarks(String lineHashValRemarks) {
        this.lineHashValRemarks = lineHashValRemarks;
    }

    public String getFileEventRefNo() {
        return fileEventRefNo;
    }

    public void setFileEventRefNo(String fileEventRefNo) {
        this.fileEventRefNo = fileEventRefNo;
    }

    public static class Builder {

        private ScfFileLinesDTO instance = new ScfFileLinesDTO();;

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

        public Builder fileMasterRefNo(String fileMasterRefNo) {
            instance.setFileMasterRefNo(fileMasterRefNo);
            return this;
        }

        public Builder lineNo(Long lineNo) {
            instance.setLineNo(lineNo);
            return this;
        }

        public Builder lineContent(String lineContent) {
            instance.setLineContent(lineContent);
            return this;
        }

        public Builder lineContentHashValue(String lineContentHashValue) {
            instance.setLineContentHashValue(lineContentHashValue);
            return this;
        }

        public Builder lineRecordType(String lineRecordType) {
            instance.setLineRecordType(lineRecordType);
            return this;
        }

        public Builder lineStatus(String lineStatus) {
            instance.setLineStatus(lineStatus);
            return this;
        }

        public Builder lineStatusRemarks(String lineStatusRemarks) {
            instance.setLineStatusRemarks(lineStatusRemarks);
            return this;
        }

        public Builder lineHashValStatus(String lineHashValStatus) {
            instance.setLineHashValStatus(lineHashValStatus);
            return this;
        }

        public Builder lineHashValRemarks(String lineHashValRemarks) {
            instance.setLineHashValRemarks(lineHashValRemarks);
            return this;
        }

        public Builder fileEventRefNo(String fileEventRefNo) {
            instance.setFileEventRefNo(fileEventRefNo);
            return this;
        }

        public ScfFileLinesDTO build() {
            return instance;
        }
    }
}
