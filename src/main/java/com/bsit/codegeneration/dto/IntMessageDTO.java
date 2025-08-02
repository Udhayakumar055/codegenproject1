package com.bsit.codegeneration.dto;

public class IntMessageDTO {

    private String messageID;

    private String region;

    private String createdDate;

    private String messageBytes;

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

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public String getMessageBytes() {
        return messageBytes;
    }

    public void setMessageBytes(String messageBytes) {
        this.messageBytes = messageBytes;
    }

    public static class Builder {

        private IntMessageDTO instance = new IntMessageDTO();;

        public Builder messageID(String messageID) {
            instance.setMessageID(messageID);
            return this;
        }

        public Builder region(String region) {
            instance.setRegion(region);
            return this;
        }

        public Builder createdDate(String createdDate) {
            instance.setCreatedDate(createdDate);
            return this;
        }

        public Builder messageBytes(String messageBytes) {
            instance.setMessageBytes(messageBytes);
            return this;
        }

        public IntMessageDTO build() {
            return instance;
        }
    }
}
