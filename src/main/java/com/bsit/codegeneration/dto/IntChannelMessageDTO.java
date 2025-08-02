package com.bsit.codegeneration.dto;

public class IntChannelMessageDTO {

    private String messageID;

    private String groupKey;

    private Long createdDate;

    private Long messagePriority;

    private Long messageSequence;

    private String messageBytes;

    private String region;

    public String getMessageID() {
        return messageID;
    }

    public void setMessageID(String messageID) {
        this.messageID = messageID;
    }

    public String getGroupKey() {
        return groupKey;
    }

    public void setGroupKey(String groupKey) {
        this.groupKey = groupKey;
    }

    public Long getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Long createdDate) {
        this.createdDate = createdDate;
    }

    public Long getMessagePriority() {
        return messagePriority;
    }

    public void setMessagePriority(Long messagePriority) {
        this.messagePriority = messagePriority;
    }

    public Long getMessageSequence() {
        return messageSequence;
    }

    public void setMessageSequence(Long messageSequence) {
        this.messageSequence = messageSequence;
    }

    public String getMessageBytes() {
        return messageBytes;
    }

    public void setMessageBytes(String messageBytes) {
        this.messageBytes = messageBytes;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public static class Builder {

        private IntChannelMessageDTO instance = new IntChannelMessageDTO();;

        public Builder messageID(String messageID) {
            instance.setMessageID(messageID);
            return this;
        }

        public Builder groupKey(String groupKey) {
            instance.setGroupKey(groupKey);
            return this;
        }

        public Builder createdDate(Long createdDate) {
            instance.setCreatedDate(createdDate);
            return this;
        }

        public Builder messagePriority(Long messagePriority) {
            instance.setMessagePriority(messagePriority);
            return this;
        }

        public Builder messageSequence(Long messageSequence) {
            instance.setMessageSequence(messageSequence);
            return this;
        }

        public Builder messageBytes(String messageBytes) {
            instance.setMessageBytes(messageBytes);
            return this;
        }

        public Builder region(String region) {
            instance.setRegion(region);
            return this;
        }

        public IntChannelMessageDTO build() {
            return instance;
        }
    }
}
