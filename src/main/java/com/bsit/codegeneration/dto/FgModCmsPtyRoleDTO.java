package com.bsit.codegeneration.dto;

public class FgModCmsPtyRoleDTO {

    private Long ID;

    private String partyTypeCode;

    private String partySubTypeCode;

    private String partyRefNo;

    private Long partyVersionID;

    private String partyRole;

    private String spaceRefNo;

    private Long spaceVersionID;

    private Long createdBy;

    private String createdOn;

    private Long lastUpdatedBy;

    private String lastUpdatedOn;

    private Long lastAuthorisedBy;

    private String lastAuthorisedOn;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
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

    public String getPartyRefNo() {
        return partyRefNo;
    }

    public void setPartyRefNo(String partyRefNo) {
        this.partyRefNo = partyRefNo;
    }

    public Long getPartyVersionID() {
        return partyVersionID;
    }

    public void setPartyVersionID(Long partyVersionID) {
        this.partyVersionID = partyVersionID;
    }

    public String getPartyRole() {
        return partyRole;
    }

    public void setPartyRole(String partyRole) {
        this.partyRole = partyRole;
    }

    public String getSpaceRefNo() {
        return spaceRefNo;
    }

    public void setSpaceRefNo(String spaceRefNo) {
        this.spaceRefNo = spaceRefNo;
    }

    public Long getSpaceVersionID() {
        return spaceVersionID;
    }

    public void setSpaceVersionID(Long spaceVersionID) {
        this.spaceVersionID = spaceVersionID;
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

    public static class Builder {

        private FgModCmsPtyRoleDTO instance = new FgModCmsPtyRoleDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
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

        public Builder partyRefNo(String partyRefNo) {
            instance.setPartyRefNo(partyRefNo);
            return this;
        }

        public Builder partyVersionID(Long partyVersionID) {
            instance.setPartyVersionID(partyVersionID);
            return this;
        }

        public Builder partyRole(String partyRole) {
            instance.setPartyRole(partyRole);
            return this;
        }

        public Builder spaceRefNo(String spaceRefNo) {
            instance.setSpaceRefNo(spaceRefNo);
            return this;
        }

        public Builder spaceVersionID(Long spaceVersionID) {
            instance.setSpaceVersionID(spaceVersionID);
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

        public FgModCmsPtyRoleDTO build() {
            return instance;
        }
    }
}
