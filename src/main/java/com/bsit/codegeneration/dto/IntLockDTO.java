package com.bsit.codegeneration.dto;

public class IntLockDTO {

    private String lockKey;

    private String region;

    private String clientID;

    private String createdDate;

    public String getLockKey() {
        return lockKey;
    }

    public void setLockKey(String lockKey) {
        this.lockKey = lockKey;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getClientID() {
        return clientID;
    }

    public void setClientID(String clientID) {
        this.clientID = clientID;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public static class Builder {

        private IntLockDTO instance = new IntLockDTO();;

        public Builder lockKey(String lockKey) {
            instance.setLockKey(lockKey);
            return this;
        }

        public Builder region(String region) {
            instance.setRegion(region);
            return this;
        }

        public Builder clientID(String clientID) {
            instance.setClientID(clientID);
            return this;
        }

        public Builder createdDate(String createdDate) {
            instance.setCreatedDate(createdDate);
            return this;
        }

        public IntLockDTO build() {
            return instance;
        }
    }
}
