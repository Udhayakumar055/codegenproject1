package com.bsit.codegeneration.dto;

public class FgPartyProfileDTO {

    private FgPartyDTO org;

    private FgPartyDTO orgVersion;

    private Long ID;

    private String orgCode;

    private String profileTypeCode;

    private String profileText;

    private String template;

    private String userID;

    private Long userVersionID;

    private String statusCode;

    private String authStatusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    public FgPartyDTO getOrg() {
        return org;
    }

    public void setOrg(FgPartyDTO org) {
        this.org = org;
    }

    public FgPartyDTO getOrgVersion() {
        return orgVersion;
    }

    public void setOrgVersion(FgPartyDTO orgVersion) {
        this.orgVersion = orgVersion;
    }

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getOrgCode() {
        return orgCode;
    }

    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }

    public String getProfileTypeCode() {
        return profileTypeCode;
    }

    public void setProfileTypeCode(String profileTypeCode) {
        this.profileTypeCode = profileTypeCode;
    }

    public String getProfileText() {
        return profileText;
    }

    public void setProfileText(String profileText) {
        this.profileText = profileText;
    }

    public String getTemplate() {
        return template;
    }

    public void setTemplate(String template) {
        this.template = template;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public Long getUserVersionID() {
        return userVersionID;
    }

    public void setUserVersionID(Long userVersionID) {
        this.userVersionID = userVersionID;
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

    public static class Builder {

        private FgPartyProfileDTO instance = new FgPartyProfileDTO();;

        public Builder org(FgPartyDTO org) {
            instance.setOrg(org);
            return this;
        }

        public Builder orgVersion(FgPartyDTO orgVersion) {
            instance.setOrgVersion(orgVersion);
            return this;
        }

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder orgCode(String orgCode) {
            instance.setOrgCode(orgCode);
            return this;
        }

        public Builder profileTypeCode(String profileTypeCode) {
            instance.setProfileTypeCode(profileTypeCode);
            return this;
        }

        public Builder profileText(String profileText) {
            instance.setProfileText(profileText);
            return this;
        }

        public Builder template(String template) {
            instance.setTemplate(template);
            return this;
        }

        public Builder userID(String userID) {
            instance.setUserID(userID);
            return this;
        }

        public Builder userVersionID(Long userVersionID) {
            instance.setUserVersionID(userVersionID);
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

        public FgPartyProfileDTO build() {
            return instance;
        }
    }
}
