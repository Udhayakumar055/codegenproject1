package com.bsit.codegeneration.dto;

import java.util.List;

public class FgUserDTO {

    private FgPartyDTO party;

    private FgPartyDTO partyVersion;

    private FgUserRoleDTO user;

    private Long ID;

    private String userPassword;

    private String userSecret;

    private String userTypeCode;

    private Long isUsing2fa;

    private Long firstTimeLogin;

    private Long loginAttempts;

    private String activeCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private Long isAuthoriseOwnTnx;

    private String lastLoginTime;

    private String currentLoginTime;

    private String lastLogoutTime;

    private String currSessionID;

    private String lastSessionID;

    private List<FgUserRoleDTO> fgUserRoleList;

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

    public FgUserRoleDTO getUser() {
        return user;
    }

    public void setUser(FgUserRoleDTO user) {
        this.user = user;
    }

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public String getUserSecret() {
        return userSecret;
    }

    public void setUserSecret(String userSecret) {
        this.userSecret = userSecret;
    }

    public String getUserTypeCode() {
        return userTypeCode;
    }

    public void setUserTypeCode(String userTypeCode) {
        this.userTypeCode = userTypeCode;
    }

    public Long getIsUsing2fa() {
        return isUsing2fa;
    }

    public void setIsUsing2fa(Long isUsing2fa) {
        this.isUsing2fa = isUsing2fa;
    }

    public Long getFirstTimeLogin() {
        return firstTimeLogin;
    }

    public void setFirstTimeLogin(Long firstTimeLogin) {
        this.firstTimeLogin = firstTimeLogin;
    }

    public Long getLoginAttempts() {
        return loginAttempts;
    }

    public void setLoginAttempts(Long loginAttempts) {
        this.loginAttempts = loginAttempts;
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

    public Long getIsAuthoriseOwnTnx() {
        return isAuthoriseOwnTnx;
    }

    public void setIsAuthoriseOwnTnx(Long isAuthoriseOwnTnx) {
        this.isAuthoriseOwnTnx = isAuthoriseOwnTnx;
    }

    public String getLastLoginTime() {
        return lastLoginTime;
    }

    public void setLastLoginTime(String lastLoginTime) {
        this.lastLoginTime = lastLoginTime;
    }

    public String getCurrentLoginTime() {
        return currentLoginTime;
    }

    public void setCurrentLoginTime(String currentLoginTime) {
        this.currentLoginTime = currentLoginTime;
    }

    public String getLastLogoutTime() {
        return lastLogoutTime;
    }

    public void setLastLogoutTime(String lastLogoutTime) {
        this.lastLogoutTime = lastLogoutTime;
    }

    public String getCurrSessionID() {
        return currSessionID;
    }

    public void setCurrSessionID(String currSessionID) {
        this.currSessionID = currSessionID;
    }

    public String getLastSessionID() {
        return lastSessionID;
    }

    public void setLastSessionID(String lastSessionID) {
        this.lastSessionID = lastSessionID;
    }

    public List<FgUserRoleDTO> getFgUserRoleList() {
        return fgUserRoleList;
    }

    public void setFgUserRoleList(List<FgUserRoleDTO> fgUserRoleList) {
        this.fgUserRoleList = fgUserRoleList;
    }

    public static class Builder {

        private FgUserDTO instance = new FgUserDTO();;

        public Builder party(FgPartyDTO party) {
            instance.setParty(party);
            return this;
        }

        public Builder partyVersion(FgPartyDTO partyVersion) {
            instance.setPartyVersion(partyVersion);
            return this;
        }

        public Builder user(FgUserRoleDTO user) {
            instance.setUser(user);
            return this;
        }

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder userPassword(String userPassword) {
            instance.setUserPassword(userPassword);
            return this;
        }

        public Builder userSecret(String userSecret) {
            instance.setUserSecret(userSecret);
            return this;
        }

        public Builder userTypeCode(String userTypeCode) {
            instance.setUserTypeCode(userTypeCode);
            return this;
        }

        public Builder isUsing2fa(Long isUsing2fa) {
            instance.setIsUsing2fa(isUsing2fa);
            return this;
        }

        public Builder firstTimeLogin(Long firstTimeLogin) {
            instance.setFirstTimeLogin(firstTimeLogin);
            return this;
        }

        public Builder loginAttempts(Long loginAttempts) {
            instance.setLoginAttempts(loginAttempts);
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

        public Builder isAuthoriseOwnTnx(Long isAuthoriseOwnTnx) {
            instance.setIsAuthoriseOwnTnx(isAuthoriseOwnTnx);
            return this;
        }

        public Builder lastLoginTime(String lastLoginTime) {
            instance.setLastLoginTime(lastLoginTime);
            return this;
        }

        public Builder currentLoginTime(String currentLoginTime) {
            instance.setCurrentLoginTime(currentLoginTime);
            return this;
        }

        public Builder lastLogoutTime(String lastLogoutTime) {
            instance.setLastLogoutTime(lastLogoutTime);
            return this;
        }

        public Builder currSessionID(String currSessionID) {
            instance.setCurrSessionID(currSessionID);
            return this;
        }

        public Builder lastSessionID(String lastSessionID) {
            instance.setLastSessionID(lastSessionID);
            return this;
        }

        public Builder fgUserRoleList(List<FgUserRoleDTO> fgUserRoleList) {
            instance.setFgUserRoleList(fgUserRoleList);
            return this;
        }

        public FgUserDTO build() {
            return instance;
        }
    }
}
