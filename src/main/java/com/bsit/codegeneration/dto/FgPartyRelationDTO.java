package com.bsit.codegeneration.dto;

public class FgPartyRelationDTO {

    private FgPartyDTO fromParty;

    private FgPartyDTO toParty;

    private FgPartyDTO fromPartyVersion;

    private FgPartyDTO toPartyVersion;

    private Long ID;

    private String partyFromRoleCode;

    private String partyToRoleCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String fromPartyUserCode;

    private Long fromPartyUserID;

    private Long fromPartyUserVersionID;

    public FgPartyDTO getFromParty() {
        return fromParty;
    }

    public void setFromParty(FgPartyDTO fromParty) {
        this.fromParty = fromParty;
    }

    public FgPartyDTO getToParty() {
        return toParty;
    }

    public void setToParty(FgPartyDTO toParty) {
        this.toParty = toParty;
    }

    public FgPartyDTO getFromPartyVersion() {
        return fromPartyVersion;
    }

    public void setFromPartyVersion(FgPartyDTO fromPartyVersion) {
        this.fromPartyVersion = fromPartyVersion;
    }

    public FgPartyDTO getToPartyVersion() {
        return toPartyVersion;
    }

    public void setToPartyVersion(FgPartyDTO toPartyVersion) {
        this.toPartyVersion = toPartyVersion;
    }

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getPartyFromRoleCode() {
        return partyFromRoleCode;
    }

    public void setPartyFromRoleCode(String partyFromRoleCode) {
        this.partyFromRoleCode = partyFromRoleCode;
    }

    public String getPartyToRoleCode() {
        return partyToRoleCode;
    }

    public void setPartyToRoleCode(String partyToRoleCode) {
        this.partyToRoleCode = partyToRoleCode;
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

    public String getFromPartyUserCode() {
        return fromPartyUserCode;
    }

    public void setFromPartyUserCode(String fromPartyUserCode) {
        this.fromPartyUserCode = fromPartyUserCode;
    }

    public Long getFromPartyUserID() {
        return fromPartyUserID;
    }

    public void setFromPartyUserID(Long fromPartyUserID) {
        this.fromPartyUserID = fromPartyUserID;
    }

    public Long getFromPartyUserVersionID() {
        return fromPartyUserVersionID;
    }

    public void setFromPartyUserVersionID(Long fromPartyUserVersionID) {
        this.fromPartyUserVersionID = fromPartyUserVersionID;
    }

    public static class Builder {

        private FgPartyRelationDTO instance = new FgPartyRelationDTO();;

        public Builder fromParty(FgPartyDTO fromParty) {
            instance.setFromParty(fromParty);
            return this;
        }

        public Builder toParty(FgPartyDTO toParty) {
            instance.setToParty(toParty);
            return this;
        }

        public Builder fromPartyVersion(FgPartyDTO fromPartyVersion) {
            instance.setFromPartyVersion(fromPartyVersion);
            return this;
        }

        public Builder toPartyVersion(FgPartyDTO toPartyVersion) {
            instance.setToPartyVersion(toPartyVersion);
            return this;
        }

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder partyFromRoleCode(String partyFromRoleCode) {
            instance.setPartyFromRoleCode(partyFromRoleCode);
            return this;
        }

        public Builder partyToRoleCode(String partyToRoleCode) {
            instance.setPartyToRoleCode(partyToRoleCode);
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

        public Builder fromPartyUserCode(String fromPartyUserCode) {
            instance.setFromPartyUserCode(fromPartyUserCode);
            return this;
        }

        public Builder fromPartyUserID(Long fromPartyUserID) {
            instance.setFromPartyUserID(fromPartyUserID);
            return this;
        }

        public Builder fromPartyUserVersionID(Long fromPartyUserVersionID) {
            instance.setFromPartyUserVersionID(fromPartyUserVersionID);
            return this;
        }

        public FgPartyRelationDTO build() {
            return instance;
        }
    }
}
