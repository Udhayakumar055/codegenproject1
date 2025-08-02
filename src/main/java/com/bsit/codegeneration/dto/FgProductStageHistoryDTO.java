package com.bsit.codegeneration.dto;

public class FgProductStageHistoryDTO {

    private String entityTypeCode;

    private String entitySubTypeCode;

    private String wfProcessID;

    private String wfDefinitionID;

    private String entityRefID;

    private Long entityVersionNo;

    private String stageCode;

    private String perfPtySubtypCode;

    private String perfPtyTypCode;

    private String partyCode;

    private String perfPtyRoleCode;

    private Long stp;

    private Long stageOrderIdx;

    private String stageStartTime;

    private String stageEndTime;

    private String wfProcessStatusCode;

    private String activeCode;

    private String statusCode;

    private Long createdBy;

    private String createdOn;

    private Long lastUpdatedBy;

    private String lastUpdatedOn;

    private Long lastAuthorisedBy;

    private String lastAuthorisedOn;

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

    public String getWfProcessID() {
        return wfProcessID;
    }

    public void setWfProcessID(String wfProcessID) {
        this.wfProcessID = wfProcessID;
    }

    public String getWfDefinitionID() {
        return wfDefinitionID;
    }

    public void setWfDefinitionID(String wfDefinitionID) {
        this.wfDefinitionID = wfDefinitionID;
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

    public String getPartyCode() {
        return partyCode;
    }

    public void setPartyCode(String partyCode) {
        this.partyCode = partyCode;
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

    public String getStageStartTime() {
        return stageStartTime;
    }

    public void setStageStartTime(String stageStartTime) {
        this.stageStartTime = stageStartTime;
    }

    public String getStageEndTime() {
        return stageEndTime;
    }

    public void setStageEndTime(String stageEndTime) {
        this.stageEndTime = stageEndTime;
    }

    public String getWfProcessStatusCode() {
        return wfProcessStatusCode;
    }

    public void setWfProcessStatusCode(String wfProcessStatusCode) {
        this.wfProcessStatusCode = wfProcessStatusCode;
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

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public String getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(String createdOn) {
        this.createdOn = createdOn;
    }

    public Long getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    public void setLastUpdatedBy(Long lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy;
    }

    public String getLastUpdatedOn() {
        return lastUpdatedOn;
    }

    public void setLastUpdatedOn(String lastUpdatedOn) {
        this.lastUpdatedOn = lastUpdatedOn;
    }

    public Long getLastAuthorisedBy() {
        return lastAuthorisedBy;
    }

    public void setLastAuthorisedBy(Long lastAuthorisedBy) {
        this.lastAuthorisedBy = lastAuthorisedBy;
    }

    public String getLastAuthorisedOn() {
        return lastAuthorisedOn;
    }

    public void setLastAuthorisedOn(String lastAuthorisedOn) {
        this.lastAuthorisedOn = lastAuthorisedOn;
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

        private FgProductStageHistoryDTO instance = new FgProductStageHistoryDTO();;

        public Builder entityTypeCode(String entityTypeCode) {
            instance.setEntityTypeCode(entityTypeCode);
            return this;
        }

        public Builder entitySubTypeCode(String entitySubTypeCode) {
            instance.setEntitySubTypeCode(entitySubTypeCode);
            return this;
        }

        public Builder wfProcessID(String wfProcessID) {
            instance.setWfProcessID(wfProcessID);
            return this;
        }

        public Builder wfDefinitionID(String wfDefinitionID) {
            instance.setWfDefinitionID(wfDefinitionID);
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

        public Builder partyCode(String partyCode) {
            instance.setPartyCode(partyCode);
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

        public Builder stageStartTime(String stageStartTime) {
            instance.setStageStartTime(stageStartTime);
            return this;
        }

        public Builder stageEndTime(String stageEndTime) {
            instance.setStageEndTime(stageEndTime);
            return this;
        }

        public Builder wfProcessStatusCode(String wfProcessStatusCode) {
            instance.setWfProcessStatusCode(wfProcessStatusCode);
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

        public Builder createdBy(Long createdBy) {
            instance.setCreatedBy(createdBy);
            return this;
        }

        public Builder createdOn(String createdOn) {
            instance.setCreatedOn(createdOn);
            return this;
        }

        public Builder lastUpdatedBy(Long lastUpdatedBy) {
            instance.setLastUpdatedBy(lastUpdatedBy);
            return this;
        }

        public Builder lastUpdatedOn(String lastUpdatedOn) {
            instance.setLastUpdatedOn(lastUpdatedOn);
            return this;
        }

        public Builder lastAuthorisedBy(Long lastAuthorisedBy) {
            instance.setLastAuthorisedBy(lastAuthorisedBy);
            return this;
        }

        public Builder lastAuthorisedOn(String lastAuthorisedOn) {
            instance.setLastAuthorisedOn(lastAuthorisedOn);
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

        public FgProductStageHistoryDTO build() {
            return instance;
        }
    }
}
