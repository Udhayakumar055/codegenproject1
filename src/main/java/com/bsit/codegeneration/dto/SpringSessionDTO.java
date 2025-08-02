package com.bsit.codegeneration.dto;

import java.util.List;

public class SpringSessionDTO {

    private SpringSessionAttributesDTO sessionPrimary;

    private String primaryID;

    private String sessionID;

    private Long creationTime;

    private Long lastAccessTime;

    private Long maxInactiveInterval;

    private Long expiryTime;

    private String principalName;

    private List<SpringSessionAttributesDTO> springSessionAttributesList;

    public SpringSessionAttributesDTO getSessionPrimary() {
        return sessionPrimary;
    }

    public void setSessionPrimary(SpringSessionAttributesDTO sessionPrimary) {
        this.sessionPrimary = sessionPrimary;
    }

    public String getPrimaryID() {
        return primaryID;
    }

    public void setPrimaryID(String primaryID) {
        this.primaryID = primaryID;
    }

    public String getSessionID() {
        return sessionID;
    }

    public void setSessionID(String sessionID) {
        this.sessionID = sessionID;
    }

    public Long getCreationTime() {
        return creationTime;
    }

    public void setCreationTime(Long creationTime) {
        this.creationTime = creationTime;
    }

    public Long getLastAccessTime() {
        return lastAccessTime;
    }

    public void setLastAccessTime(Long lastAccessTime) {
        this.lastAccessTime = lastAccessTime;
    }

    public Long getMaxInactiveInterval() {
        return maxInactiveInterval;
    }

    public void setMaxInactiveInterval(Long maxInactiveInterval) {
        this.maxInactiveInterval = maxInactiveInterval;
    }

    public Long getExpiryTime() {
        return expiryTime;
    }

    public void setExpiryTime(Long expiryTime) {
        this.expiryTime = expiryTime;
    }

    public String getPrincipalName() {
        return principalName;
    }

    public void setPrincipalName(String principalName) {
        this.principalName = principalName;
    }

    public List<SpringSessionAttributesDTO> getSpringSessionAttributesList() {
        return springSessionAttributesList;
    }

    public void setSpringSessionAttributesList(List<SpringSessionAttributesDTO> springSessionAttributesList) {
        this.springSessionAttributesList = springSessionAttributesList;
    }

    public static class Builder {

        private SpringSessionDTO instance = new SpringSessionDTO();;

        public Builder sessionPrimary(SpringSessionAttributesDTO sessionPrimary) {
            instance.setSessionPrimary(sessionPrimary);
            return this;
        }

        public Builder primaryID(String primaryID) {
            instance.setPrimaryID(primaryID);
            return this;
        }

        public Builder sessionID(String sessionID) {
            instance.setSessionID(sessionID);
            return this;
        }

        public Builder creationTime(Long creationTime) {
            instance.setCreationTime(creationTime);
            return this;
        }

        public Builder lastAccessTime(Long lastAccessTime) {
            instance.setLastAccessTime(lastAccessTime);
            return this;
        }

        public Builder maxInactiveInterval(Long maxInactiveInterval) {
            instance.setMaxInactiveInterval(maxInactiveInterval);
            return this;
        }

        public Builder expiryTime(Long expiryTime) {
            instance.setExpiryTime(expiryTime);
            return this;
        }

        public Builder principalName(String principalName) {
            instance.setPrincipalName(principalName);
            return this;
        }

        public Builder springSessionAttributesList(List<SpringSessionAttributesDTO> springSessionAttributesList) {
            instance.setSpringSessionAttributesList(springSessionAttributesList);
            return this;
        }

        public SpringSessionDTO build() {
            return instance;
        }
    }
}
