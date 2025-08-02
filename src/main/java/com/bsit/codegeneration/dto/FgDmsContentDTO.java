package com.bsit.codegeneration.dto;

import java.util.List;

public class FgDmsContentDTO {

    private FgDmsTagDTO dmsContent;

    private Long ID;

    private String dmsDocPath;

    private String dmsDocReferenceID;

    private String fileContent;

    private String fileName;

    private String fileSize;

    private String fileType;

    private String title;

    private Long dmsEventID;

    private String description;

    private String filePurposeCode;

    private String dmsReference;

    private String activeCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private List<FgDmsTagDTO> fgDmsTagList;

    public FgDmsTagDTO getDmsContent() {
        return dmsContent;
    }

    public void setDmsContent(FgDmsTagDTO dmsContent) {
        this.dmsContent = dmsContent;
    }

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getDmsDocPath() {
        return dmsDocPath;
    }

    public void setDmsDocPath(String dmsDocPath) {
        this.dmsDocPath = dmsDocPath;
    }

    public String getDmsDocReferenceID() {
        return dmsDocReferenceID;
    }

    public void setDmsDocReferenceID(String dmsDocReferenceID) {
        this.dmsDocReferenceID = dmsDocReferenceID;
    }

    public String getFileContent() {
        return fileContent;
    }

    public void setFileContent(String fileContent) {
        this.fileContent = fileContent;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileSize() {
        return fileSize;
    }

    public void setFileSize(String fileSize) {
        this.fileSize = fileSize;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getDmsEventID() {
        return dmsEventID;
    }

    public void setDmsEventID(Long dmsEventID) {
        this.dmsEventID = dmsEventID;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFilePurposeCode() {
        return filePurposeCode;
    }

    public void setFilePurposeCode(String filePurposeCode) {
        this.filePurposeCode = filePurposeCode;
    }

    public String getDmsReference() {
        return dmsReference;
    }

    public void setDmsReference(String dmsReference) {
        this.dmsReference = dmsReference;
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

    public List<FgDmsTagDTO> getFgDmsTagList() {
        return fgDmsTagList;
    }

    public void setFgDmsTagList(List<FgDmsTagDTO> fgDmsTagList) {
        this.fgDmsTagList = fgDmsTagList;
    }

    public static class Builder {

        private FgDmsContentDTO instance = new FgDmsContentDTO();;

        public Builder dmsContent(FgDmsTagDTO dmsContent) {
            instance.setDmsContent(dmsContent);
            return this;
        }

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder dmsDocPath(String dmsDocPath) {
            instance.setDmsDocPath(dmsDocPath);
            return this;
        }

        public Builder dmsDocReferenceID(String dmsDocReferenceID) {
            instance.setDmsDocReferenceID(dmsDocReferenceID);
            return this;
        }

        public Builder fileContent(String fileContent) {
            instance.setFileContent(fileContent);
            return this;
        }

        public Builder fileName(String fileName) {
            instance.setFileName(fileName);
            return this;
        }

        public Builder fileSize(String fileSize) {
            instance.setFileSize(fileSize);
            return this;
        }

        public Builder fileType(String fileType) {
            instance.setFileType(fileType);
            return this;
        }

        public Builder title(String title) {
            instance.setTitle(title);
            return this;
        }

        public Builder dmsEventID(Long dmsEventID) {
            instance.setDmsEventID(dmsEventID);
            return this;
        }

        public Builder description(String description) {
            instance.setDescription(description);
            return this;
        }

        public Builder filePurposeCode(String filePurposeCode) {
            instance.setFilePurposeCode(filePurposeCode);
            return this;
        }

        public Builder dmsReference(String dmsReference) {
            instance.setDmsReference(dmsReference);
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

        public Builder fgDmsTagList(List<FgDmsTagDTO> fgDmsTagList) {
            instance.setFgDmsTagList(fgDmsTagList);
            return this;
        }

        public FgDmsContentDTO build() {
            return instance;
        }
    }
}
