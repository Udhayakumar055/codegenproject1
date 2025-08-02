package com.bsit.codegeneration.dto;

public class FgProductStageDTO {

    private String entityTypeCode;

    private String entitySubTypeCode;

    private String stageCode;

    private String perfPtySubtypCode;

    private String perfPtyTypCode;

    private String perfPtyRoleCode;

    private Long stp;

    private Long stageOrderIdx;

    private Long autoSubmit;

    private String activeCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String entityRefID;

    private String authStatusCode;

    private String tnxStatusCode;

    private String authorization;

    private Long entityVersionID;

    private Long autoAuthorise;

    private String perfPtyFieldCode;

    private String uploadRefID;

    private String ID;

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

    public String getStageCode() {
        return stageCode;
    }

    public void setStageCode(String stageCode) {
        this.stageCode = stageCode;
    }

    public String getPerfPtySubtypCode() {
        return perfPtySubtypCode;
    }

    public void setPerfPtySubtypCode(String perfPtySubtypCode) {
        this.perfPtySubtypCode = perfPtySubtypCode;
    }

    public String getPerfPtyTypCode() {
        return perfPtyTypCode;
    }

    public void setPerfPtyTypCode(String perfPtyTypCode) {
        this.perfPtyTypCode = perfPtyTypCode;
    }

    public String getPerfPtyRoleCode() {
        return perfPtyRoleCode;
    }

    public void setPerfPtyRoleCode(String perfPtyRoleCode) {
        this.perfPtyRoleCode = perfPtyRoleCode;
    }

    public Long getStp() {
        return stp;
    }

    public void setStp(Long stp) {
        this.stp = stp;
    }

    public Long getStageOrderIdx() {
        return stageOrderIdx;
    }

    public void setStageOrderIdx(Long stageOrderIdx) {
        this.stageOrderIdx = stageOrderIdx;
    }

    public Long getAutoSubmit() {
        return autoSubmit;
    }

    public void setAutoSubmit(Long autoSubmit) {
        this.autoSubmit = autoSubmit;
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

    public String getEntityRefID() {
        return entityRefID;
    }

    public void setEntityRefID(String entityRefID) {
        this.entityRefID = entityRefID;
    }

    public String getAuthStatusCode() {
        return authStatusCode;
    }

    public void setAuthStatusCode(String authStatusCode) {
        this.authStatusCode = authStatusCode;
    }

    public String getTnxStatusCode() {
        return tnxStatusCode;
    }

    public void setTnxStatusCode(String tnxStatusCode) {
        this.tnxStatusCode = tnxStatusCode;
    }

    public String getAuthorization() {
        return authorization;
    }

    public void setAuthorization(String authorization) {
        this.authorization = authorization;
    }

    public Long getEntityVersionID() {
        return entityVersionID;
    }

    public void setEntityVersionID(Long entityVersionID) {
        this.entityVersionID = entityVersionID;
    }

    public Long getAutoAuthorise() {
        return autoAuthorise;
    }

    public void setAutoAuthorise(Long autoAuthorise) {
        this.autoAuthorise = autoAuthorise;
    }

    public String getPerfPtyFieldCode() {
        return perfPtyFieldCode;
    }

    public void setPerfPtyFieldCode(String perfPtyFieldCode) {
        this.perfPtyFieldCode = perfPtyFieldCode;
    }

    public String getUploadRefID() {
        return uploadRefID;
    }

    public void setUploadRefID(String uploadRefID) {
        this.uploadRefID = uploadRefID;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public static class Builder {

        private FgProductStageDTO instance = new FgProductStageDTO();;

        public Builder entityTypeCode(String entityTypeCode) {
            instance.setEntityTypeCode(entityTypeCode);
            return this;
        }

        public Builder entitySubTypeCode(String entitySubTypeCode) {
            instance.setEntitySubTypeCode(entitySubTypeCode);
            return this;
        }

        public Builder stageCode(String stageCode) {
            instance.setStageCode(stageCode);
            return this;
        }

        public Builder perfPtySubtypCode(String perfPtySubtypCode) {
            instance.setPerfPtySubtypCode(perfPtySubtypCode);
            return this;
        }

        public Builder perfPtyTypCode(String perfPtyTypCode) {
            instance.setPerfPtyTypCode(perfPtyTypCode);
            return this;
        }

        public Builder perfPtyRoleCode(String perfPtyRoleCode) {
            instance.setPerfPtyRoleCode(perfPtyRoleCode);
            return this;
        }

        public Builder stp(Long stp) {
            instance.setStp(stp);
            return this;
        }

        public Builder stageOrderIdx(Long stageOrderIdx) {
            instance.setStageOrderIdx(stageOrderIdx);
            return this;
        }

        public Builder autoSubmit(Long autoSubmit) {
            instance.setAutoSubmit(autoSubmit);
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

        public Builder entityRefID(String entityRefID) {
            instance.setEntityRefID(entityRefID);
            return this;
        }

        public Builder authStatusCode(String authStatusCode) {
            instance.setAuthStatusCode(authStatusCode);
            return this;
        }

        public Builder tnxStatusCode(String tnxStatusCode) {
            instance.setTnxStatusCode(tnxStatusCode);
            return this;
        }

        public Builder authorization(String authorization) {
            instance.setAuthorization(authorization);
            return this;
        }

        public Builder entityVersionID(Long entityVersionID) {
            instance.setEntityVersionID(entityVersionID);
            return this;
        }

        public Builder autoAuthorise(Long autoAuthorise) {
            instance.setAutoAuthorise(autoAuthorise);
            return this;
        }

        public Builder perfPtyFieldCode(String perfPtyFieldCode) {
            instance.setPerfPtyFieldCode(perfPtyFieldCode);
            return this;
        }

        public Builder uploadRefID(String uploadRefID) {
            instance.setUploadRefID(uploadRefID);
            return this;
        }

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public FgProductStageDTO build() {
            return instance;
        }
    }
}
