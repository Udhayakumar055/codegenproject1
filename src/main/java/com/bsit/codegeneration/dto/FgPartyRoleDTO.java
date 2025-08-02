package com.bsit.codegeneration.dto;

public class FgPartyRoleDTO {

    private FgPartyDTO party;

    private FgPartyDTO partyVersion;

    private FgRoleDTO roleVersion;

    private FgRoleDTO role;

    private Long ID;

    private String activeCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private Long lastAuthorisedBy;

    private String lastAuthorisedOn;

    public FgPartyDTO getParty() {
        return party;
    }

    public void setParty(FgPartyDTO party) {
        this.party = party;
    }

    public FgPartyDTO getPartyVersion() {
        return partyVersion;
    }

    public void setPartyVersion(FgPartyDTO partyVersion) {
        this.partyVersion = partyVersion;
    }

    public FgRoleDTO getRoleVersion() {
        return roleVersion;
    }

    public void setRoleVersion(FgRoleDTO roleVersion) {
        this.roleVersion = roleVersion;
    }

    public FgRoleDTO getRole() {
        return role;
    }

    public void setRole(FgRoleDTO role) {
        this.role = role;
    }

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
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

        private FgPartyRoleDTO instance = new FgPartyRoleDTO();;

        public Builder party(FgPartyDTO party) {
            instance.setParty(party);
            return this;
        }

        public Builder partyVersion(FgPartyDTO partyVersion) {
            instance.setPartyVersion(partyVersion);
            return this;
        }

        public Builder roleVersion(FgRoleDTO roleVersion) {
            instance.setRoleVersion(roleVersion);
            return this;
        }

        public Builder role(FgRoleDTO role) {
            instance.setRole(role);
            return this;
        }

        public Builder ID(Long ID) {
            instance.setID(ID);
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

        public Builder lastAuthorisedBy(Long lastAuthorisedBy) {
            instance.setLastAuthorisedBy(lastAuthorisedBy);
            return this;
        }

        public Builder lastAuthorisedOn(String lastAuthorisedOn) {
            instance.setLastAuthorisedOn(lastAuthorisedOn);
            return this;
        }

        public FgPartyRoleDTO build() {
            return instance;
        }
    }
}
