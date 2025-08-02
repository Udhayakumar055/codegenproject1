package com.bsit.codegeneration.dto;

public class FgPartyEntityDTO {

    private Long ID;

    private String parentPartyCode;

    private String partyCode;

    private String partyTypeCode;

    private String partySubTypeCode;

    private String entityRefCode;

    private String entityTypeCode;

    private String entitySubTypeCode;

    private Long mask;

    private Long granting;

    private Long isMaster;

    private Long versionNo;

    private String initiateBy;

    private Long isTransaction;

    private Long isView;

    private String activeCode;

    private String statusCode;

    private String authStatusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private Long parentPartyID;

    private Long parentPartyVersionID;

    private Long partyID;

    private Long partyVersionID;

    private Long entityID;

    private Long entityVersionID;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getParentPartyCode() {
        return parentPartyCode;
    }

    public void setParentPartyCode(String parentPartyCode) {
        this.parentPartyCode = parentPartyCode;
    }

    public String getPartyCode() {
        return partyCode;
    }

    public void setPartyCode(String partyCode) {
        this.partyCode = partyCode;
    }

    public String getPartyTypeCode() {
        return partyTypeCode;
    }

    public void setPartyTypeCode(String partyTypeCode) {
        this.partyTypeCode = partyTypeCode;
    }

    public String getPartySubTypeCode() {
        return partySubTypeCode;
    }

    public void setPartySubTypeCode(String partySubTypeCode) {
        this.partySubTypeCode = partySubTypeCode;
    }

    public String getEntityRefCode() {
        return entityRefCode;
    }

    public void setEntityRefCode(String entityRefCode) {
        this.entityRefCode = entityRefCode;
    }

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

    public Long getMask() {
        return mask;
    }

    public void setMask(Long mask) {
        this.mask = mask;
    }

    public Long getGranting() {
        return granting;
    }

    public void setGranting(Long granting) {
        this.granting = granting;
    }

    public Long getIsMaster() {
        return isMaster;
    }

    public void setIsMaster(Long isMaster) {
        this.isMaster = isMaster;
    }

    public Long getVersionNo() {
        return versionNo;
    }

    public void setVersionNo(Long versionNo) {
        this.versionNo = versionNo;
    }

    public String getInitiateBy() {
        return initiateBy;
    }

    public void setInitiateBy(String initiateBy) {
        this.initiateBy = initiateBy;
    }

    public Long getIsTransaction() {
        return isTransaction;
    }

    public void setIsTransaction(Long isTransaction) {
        this.isTransaction = isTransaction;
    }

    public Long getIsView() {
        return isView;
    }

    public void setIsView(Long isView) {
        this.isView = isView;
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

    public String getAuthStatusCode() {
        return authStatusCode;
    }

    public void setAuthStatusCode(String authStatusCode) {
        this.authStatusCode = authStatusCode;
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

    public Long getParentPartyID() {
        return parentPartyID;
    }

    public void setParentPartyID(Long parentPartyID) {
        this.parentPartyID = parentPartyID;
    }

    public Long getParentPartyVersionID() {
        return parentPartyVersionID;
    }

    public void setParentPartyVersionID(Long parentPartyVersionID) {
        this.parentPartyVersionID = parentPartyVersionID;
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

    public Long getEntityID() {
        return entityID;
    }

    public void setEntityID(Long entityID) {
        this.entityID = entityID;
    }

    public Long getEntityVersionID() {
        return entityVersionID;
    }

    public void setEntityVersionID(Long entityVersionID) {
        this.entityVersionID = entityVersionID;
    }

    public static class Builder {

        private FgPartyEntityDTO instance = new FgPartyEntityDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder parentPartyCode(String parentPartyCode) {
            instance.setParentPartyCode(parentPartyCode);
            return this;
        }

        public Builder partyCode(String partyCode) {
            instance.setPartyCode(partyCode);
            return this;
        }

        public Builder partyTypeCode(String partyTypeCode) {
            instance.setPartyTypeCode(partyTypeCode);
            return this;
        }

        public Builder partySubTypeCode(String partySubTypeCode) {
            instance.setPartySubTypeCode(partySubTypeCode);
            return this;
        }

        public Builder entityRefCode(String entityRefCode) {
            instance.setEntityRefCode(entityRefCode);
            return this;
        }

        public Builder entityTypeCode(String entityTypeCode) {
            instance.setEntityTypeCode(entityTypeCode);
            return this;
        }

        public Builder entitySubTypeCode(String entitySubTypeCode) {
            instance.setEntitySubTypeCode(entitySubTypeCode);
            return this;
        }

        public Builder mask(Long mask) {
            instance.setMask(mask);
            return this;
        }

        public Builder granting(Long granting) {
            instance.setGranting(granting);
            return this;
        }

        public Builder isMaster(Long isMaster) {
            instance.setIsMaster(isMaster);
            return this;
        }

        public Builder versionNo(Long versionNo) {
            instance.setVersionNo(versionNo);
            return this;
        }

        public Builder initiateBy(String initiateBy) {
            instance.setInitiateBy(initiateBy);
            return this;
        }

        public Builder isTransaction(Long isTransaction) {
            instance.setIsTransaction(isTransaction);
            return this;
        }

        public Builder isView(Long isView) {
            instance.setIsView(isView);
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

        public Builder authStatusCode(String authStatusCode) {
            instance.setAuthStatusCode(authStatusCode);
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

        public Builder parentPartyID(Long parentPartyID) {
            instance.setParentPartyID(parentPartyID);
            return this;
        }

        public Builder parentPartyVersionID(Long parentPartyVersionID) {
            instance.setParentPartyVersionID(parentPartyVersionID);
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

        public Builder entityID(Long entityID) {
            instance.setEntityID(entityID);
            return this;
        }

        public Builder entityVersionID(Long entityVersionID) {
            instance.setEntityVersionID(entityVersionID);
            return this;
        }

        public FgPartyEntityDTO build() {
            return instance;
        }
    }
}
