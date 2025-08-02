package com.bsit.codegeneration.dto;

public class IntGroupToMessageDTO {

    private String groupKey;

    private String messageID;

    private String region;

    public String getGroupKey() {
        return groupKey;
    }

    public void setGroupKey(String groupKey) {
        this.groupKey = groupKey;
    }

    public String getMessageID() {
        return messageID;
    }

    public void setMessageID(String messageID) {
        this.messageID = messageID;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public static class Builder {

        private IntGroupToMessageDTO instance = new IntGroupToMessageDTO();;

        public Builder groupKey(String groupKey) {
            instance.setGroupKey(groupKey);
            return this;
        }

        public Builder messageID(String messageID) {
            instance.setMessageID(messageID);
            return this;
        }

        public Builder region(String region) {
            instance.setRegion(region);
            return this;
        }

        public IntGroupToMessageDTO build() {
            return instance;
        }
    }
}
