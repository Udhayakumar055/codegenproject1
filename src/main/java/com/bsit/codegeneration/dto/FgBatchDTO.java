package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FgBatchDTO {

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

    private String recordIdentifier;

    private Long totInstruments;

    private Long totalAmount;

    private String batchRefNo;

    private java.time.LocalDateTime batchDate;

    private String productCode;

    private String uploadRefID;

    private String pmntHdrIdentifier;

    private java.time.LocalDateTime pmntDateForFile;

    private Long countOfInstruction;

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

    public String getRecordIdentifier() {
        return recordIdentifier;
    }

    public void setRecordIdentifier(String recordIdentifier) {
        this.recordIdentifier = recordIdentifier;
    }

    public Long getTotInstruments() {
        return totInstruments;
    }

    public void setTotInstruments(Long totInstruments) {
        this.totInstruments = totInstruments;
    }

    public Long getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Long totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getBatchRefNo() {
        return batchRefNo;
    }

    public void setBatchRefNo(String batchRefNo) {
        this.batchRefNo = batchRefNo;
    }

    public java.time.LocalDateTime getBatchDate() {
        return batchDate;
    }

    public void setBatchDate(java.time.LocalDateTime batchDate) {
        this.batchDate = batchDate;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getUploadRefID() {
        return uploadRefID;
    }

    public void setUploadRefID(String uploadRefID) {
        this.uploadRefID = uploadRefID;
    }

    public String getPmntHdrIdentifier() {
        return pmntHdrIdentifier;
    }

    public void setPmntHdrIdentifier(String pmntHdrIdentifier) {
        this.pmntHdrIdentifier = pmntHdrIdentifier;
    }

    public java.time.LocalDateTime getPmntDateForFile() {
        return pmntDateForFile;
    }

    public void setPmntDateForFile(java.time.LocalDateTime pmntDateForFile) {
        this.pmntDateForFile = pmntDateForFile;
    }

    public Long getCountOfInstruction() {
        return countOfInstruction;
    }

    public void setCountOfInstruction(Long countOfInstruction) {
        this.countOfInstruction = countOfInstruction;
    }

    public static class Builder {

        private FgBatchDTO instance = new FgBatchDTO();;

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

        public Builder recordIdentifier(String recordIdentifier) {
            instance.setRecordIdentifier(recordIdentifier);
            return this;
        }

        public Builder totInstruments(Long totInstruments) {
            instance.setTotInstruments(totInstruments);
            return this;
        }

        public Builder totalAmount(Long totalAmount) {
            instance.setTotalAmount(totalAmount);
            return this;
        }

        public Builder batchRefNo(String batchRefNo) {
            instance.setBatchRefNo(batchRefNo);
            return this;
        }

        public Builder batchDate(java.time.LocalDateTime batchDate) {
            instance.setBatchDate(batchDate);
            return this;
        }

        public Builder productCode(String productCode) {
            instance.setProductCode(productCode);
            return this;
        }

        public Builder uploadRefID(String uploadRefID) {
            instance.setUploadRefID(uploadRefID);
            return this;
        }

        public Builder pmntHdrIdentifier(String pmntHdrIdentifier) {
            instance.setPmntHdrIdentifier(pmntHdrIdentifier);
            return this;
        }

        public Builder pmntDateForFile(java.time.LocalDateTime pmntDateForFile) {
            instance.setPmntDateForFile(pmntDateForFile);
            return this;
        }

        public Builder countOfInstruction(Long countOfInstruction) {
            instance.setCountOfInstruction(countOfInstruction);
            return this;
        }

        public FgBatchDTO build() {
            return instance;
        }
    }
}
