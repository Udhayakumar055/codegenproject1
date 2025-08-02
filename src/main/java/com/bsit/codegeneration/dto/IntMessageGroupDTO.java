package com.bsit.codegeneration.dto;

public class IntMessageGroupDTO {

    private String groupKey;

    private String region;

    private Long marked;

    private Long complete;

    private Long lastReleasedSequence;

    private String createdDate;

    private String updatedDate;

    public String getGroupKey() {
        return groupKey;
    }

    public void setGroupKey(String groupKey) {
        this.groupKey = groupKey;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public Long getMarked() {
        return marked;
    }

    public void setMarked(Long marked) {
        this.marked = marked;
    }

    public Long getComplete() {
        return complete;
    }

    public void setComplete(Long complete) {
        this.complete = complete;
    }

    public Long getLastReleasedSequence() {
        return lastReleasedSequence;
    }

    public void setLastReleasedSequence(Long lastReleasedSequence) {
        this.lastReleasedSequence = lastReleasedSequence;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public String getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(String updatedDate) {
        this.updatedDate = updatedDate;
    }

    public static class Builder {

        private IntMessageGroupDTO instance = new IntMessageGroupDTO();;

        public Builder groupKey(String groupKey) {
            instance.setGroupKey(groupKey);
            return this;
        }

        public Builder region(String region) {
            instance.setRegion(region);
            return this;
        }

        public Builder marked(Long marked) {
            instance.setMarked(marked);
            return this;
        }

        public Builder complete(Long complete) {
            instance.setComplete(complete);
            return this;
        }

        public Builder lastReleasedSequence(Long lastReleasedSequence) {
            instance.setLastReleasedSequence(lastReleasedSequence);
            return this;
        }

        public Builder createdDate(String createdDate) {
            instance.setCreatedDate(createdDate);
            return this;
        }

        public Builder updatedDate(String updatedDate) {
            instance.setUpdatedDate(updatedDate);
            return this;
        }

        public IntMessageGroupDTO build() {
            return instance;
        }
    }
}
