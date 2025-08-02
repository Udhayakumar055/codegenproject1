package com.bsit.codegeneration.dto;

public class FgTokenDTO {

    private String ID;

    private String domainCode;

    private String userName;

    private String loginID;

    private String tokenName;

    private Long status;

    private String reqSystem;

    private String issuedOn;

    private String accessedOn;

    private Long valDuration;

    private String reqTime;

    private String expiresOn;

    private String createdDate;

    private Long createdBy;

    private Long lastUpdatedBy;

    private Long lastAuthorisedBy;

    private String createdOn;

    private String lastUpdatedOn;

    private String lastAuthorisedOn;

    private String tokenValue;

    private String channel;

    private String channelType;

    private String externalToken;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getDomainCode() {
        return domainCode;
    }

    public void setDomainCode(String domainCode) {
        this.domainCode = domainCode;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getLoginID() {
        return loginID;
    }

    public void setLoginID(String loginID) {
        this.loginID = loginID;
    }

    public String getTokenName() {
        return tokenName;
    }

    public void setTokenName(String tokenName) {
        this.tokenName = tokenName;
    }

    public Long getStatus() {
        return status;
    }

    public void setStatus(Long status) {
        this.status = status;
    }

    public String getReqSystem() {
        return reqSystem;
    }

    public void setReqSystem(String reqSystem) {
        this.reqSystem = reqSystem;
    }

    public String getIssuedOn() {
        return issuedOn;
    }

    public void setIssuedOn(String issuedOn) {
        this.issuedOn = issuedOn;
    }

    public String getAccessedOn() {
        return accessedOn;
    }

    public void setAccessedOn(String accessedOn) {
        this.accessedOn = accessedOn;
    }

    public Long getValDuration() {
        return valDuration;
    }

    public void setValDuration(Long valDuration) {
        this.valDuration = valDuration;
    }

    public String getReqTime() {
        return reqTime;
    }

    public void setReqTime(String reqTime) {
        this.reqTime = reqTime;
    }

    public String getExpiresOn() {
        return expiresOn;
    }

    public void setExpiresOn(String expiresOn) {
        this.expiresOn = expiresOn;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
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

    public String getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(String createdOn) {
        this.createdOn = createdOn;
    }

    public String getLastUpdatedOn() {
        return lastUpdatedOn;
    }

    public void setLastUpdatedOn(String lastUpdatedOn) {
        this.lastUpdatedOn = lastUpdatedOn;
    }

    public String getLastAuthorisedOn() {
        return lastAuthorisedOn;
    }

    public void setLastAuthorisedOn(String lastAuthorisedOn) {
        this.lastAuthorisedOn = lastAuthorisedOn;
    }

    public String getTokenValue() {
        return tokenValue;
    }

    public void setTokenValue(String tokenValue) {
        this.tokenValue = tokenValue;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getChannelType() {
        return channelType;
    }

    public void setChannelType(String channelType) {
        this.channelType = channelType;
    }

    public String getExternalToken() {
        return externalToken;
    }

    public void setExternalToken(String externalToken) {
        this.externalToken = externalToken;
    }

    public static class Builder {

        private FgTokenDTO instance = new FgTokenDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder domainCode(String domainCode) {
            instance.setDomainCode(domainCode);
            return this;
        }

        public Builder userName(String userName) {
            instance.setUserName(userName);
            return this;
        }

        public Builder loginID(String loginID) {
            instance.setLoginID(loginID);
            return this;
        }

        public Builder tokenName(String tokenName) {
            instance.setTokenName(tokenName);
            return this;
        }

        public Builder status(Long status) {
            instance.setStatus(status);
            return this;
        }

        public Builder reqSystem(String reqSystem) {
            instance.setReqSystem(reqSystem);
            return this;
        }

        public Builder issuedOn(String issuedOn) {
            instance.setIssuedOn(issuedOn);
            return this;
        }

        public Builder accessedOn(String accessedOn) {
            instance.setAccessedOn(accessedOn);
            return this;
        }

        public Builder valDuration(Long valDuration) {
            instance.setValDuration(valDuration);
            return this;
        }

        public Builder reqTime(String reqTime) {
            instance.setReqTime(reqTime);
            return this;
        }

        public Builder expiresOn(String expiresOn) {
            instance.setExpiresOn(expiresOn);
            return this;
        }

        public Builder createdDate(String createdDate) {
            instance.setCreatedDate(createdDate);
            return this;
        }

        public Builder createdBy(Long createdBy) {
            instance.setCreatedBy(createdBy);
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

        public Builder createdOn(String createdOn) {
            instance.setCreatedOn(createdOn);
            return this;
        }

        public Builder lastUpdatedOn(String lastUpdatedOn) {
            instance.setLastUpdatedOn(lastUpdatedOn);
            return this;
        }

        public Builder lastAuthorisedOn(String lastAuthorisedOn) {
            instance.setLastAuthorisedOn(lastAuthorisedOn);
            return this;
        }

        public Builder tokenValue(String tokenValue) {
            instance.setTokenValue(tokenValue);
            return this;
        }

        public Builder channel(String channel) {
            instance.setChannel(channel);
            return this;
        }

        public Builder channelType(String channelType) {
            instance.setChannelType(channelType);
            return this;
        }

        public Builder externalToken(String externalToken) {
            instance.setExternalToken(externalToken);
            return this;
        }

        public FgTokenDTO build() {
            return instance;
        }
    }
}
