package com.bsit.codegeneration.dto;

public class FgTrdPostingsDTO {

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

    private String customer;

    private String nostroReference;

    private String portalReference;

    private String postingRequest;

    private String status;

    private String postingResponse;

    private String tiMasterRef;

    private String tiProductCode;

    private String theirReference;

    private String product;

    private String tiStatus;

    private Long eventSerial;

    private String eventPrefix;

    private String billNo;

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

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getNostroReference() {
        return nostroReference;
    }

    public void setNostroReference(String nostroReference) {
        this.nostroReference = nostroReference;
    }

    public String getPortalReference() {
        return portalReference;
    }

    public void setPortalReference(String portalReference) {
        this.portalReference = portalReference;
    }

    public String getPostingRequest() {
        return postingRequest;
    }

    public void setPostingRequest(String postingRequest) {
        this.postingRequest = postingRequest;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPostingResponse() {
        return postingResponse;
    }

    public void setPostingResponse(String postingResponse) {
        this.postingResponse = postingResponse;
    }

    public String getTiMasterRef() {
        return tiMasterRef;
    }

    public void setTiMasterRef(String tiMasterRef) {
        this.tiMasterRef = tiMasterRef;
    }

    public String getTiProductCode() {
        return tiProductCode;
    }

    public void setTiProductCode(String tiProductCode) {
        this.tiProductCode = tiProductCode;
    }

    public String getTheirReference() {
        return theirReference;
    }

    public void setTheirReference(String theirReference) {
        this.theirReference = theirReference;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public String getTiStatus() {
        return tiStatus;
    }

    public void setTiStatus(String tiStatus) {
        this.tiStatus = tiStatus;
    }

    public Long getEventSerial() {
        return eventSerial;
    }

    public void setEventSerial(Long eventSerial) {
        this.eventSerial = eventSerial;
    }

    public String getEventPrefix() {
        return eventPrefix;
    }

    public void setEventPrefix(String eventPrefix) {
        this.eventPrefix = eventPrefix;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public static class Builder {

        private FgTrdPostingsDTO instance = new FgTrdPostingsDTO();;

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

        public Builder customer(String customer) {
            instance.setCustomer(customer);
            return this;
        }

        public Builder nostroReference(String nostroReference) {
            instance.setNostroReference(nostroReference);
            return this;
        }

        public Builder portalReference(String portalReference) {
            instance.setPortalReference(portalReference);
            return this;
        }

        public Builder postingRequest(String postingRequest) {
            instance.setPostingRequest(postingRequest);
            return this;
        }

        public Builder status(String status) {
            instance.setStatus(status);
            return this;
        }

        public Builder postingResponse(String postingResponse) {
            instance.setPostingResponse(postingResponse);
            return this;
        }

        public Builder tiMasterRef(String tiMasterRef) {
            instance.setTiMasterRef(tiMasterRef);
            return this;
        }

        public Builder tiProductCode(String tiProductCode) {
            instance.setTiProductCode(tiProductCode);
            return this;
        }

        public Builder theirReference(String theirReference) {
            instance.setTheirReference(theirReference);
            return this;
        }

        public Builder product(String product) {
            instance.setProduct(product);
            return this;
        }

        public Builder tiStatus(String tiStatus) {
            instance.setTiStatus(tiStatus);
            return this;
        }

        public Builder eventSerial(Long eventSerial) {
            instance.setEventSerial(eventSerial);
            return this;
        }

        public Builder eventPrefix(String eventPrefix) {
            instance.setEventPrefix(eventPrefix);
            return this;
        }

        public Builder billNo(String billNo) {
            instance.setBillNo(billNo);
            return this;
        }

        public FgTrdPostingsDTO build() {
            return instance;
        }
    }
}
