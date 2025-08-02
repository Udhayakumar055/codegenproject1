package com.bsit.codegeneration.dto;

public class FgModTagRelDTO {

    private Long ID;

    private String tagReferenceNo;

    private String targetEntityTypeCode;

    private String targetEntitySubTypeCode;

    private String targetEntityRefNo;

    private Long targetEntityVersionid;

    private Long createdBy;

    private String createdOn;

    private Long lastUpdatedBy;

    private String lastUpdatedOn;

    private Long lastAuthorisedBy;

    private String lastAuthorisedOn;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getTagReferenceNo() {
        return tagReferenceNo;
    }

    public void setTagReferenceNo(String tagReferenceNo) {
        this.tagReferenceNo = tagReferenceNo;
    }

    public String getTargetEntityTypeCode() {
        return targetEntityTypeCode;
    }

    public void setTargetEntityTypeCode(String targetEntityTypeCode) {
        this.targetEntityTypeCode = targetEntityTypeCode;
    }

    public String getTargetEntitySubTypeCode() {
        return targetEntitySubTypeCode;
    }

    public void setTargetEntitySubTypeCode(String targetEntitySubTypeCode) {
        this.targetEntitySubTypeCode = targetEntitySubTypeCode;
    }

    public String getTargetEntityRefNo() {
        return targetEntityRefNo;
    }

    public void setTargetEntityRefNo(String targetEntityRefNo) {
        this.targetEntityRefNo = targetEntityRefNo;
    }

    public Long getTargetEntityVersionid() {
        return targetEntityVersionid;
    }

    public void setTargetEntityVersionid(Long targetEntityVersionid) {
        this.targetEntityVersionid = targetEntityVersionid;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public String getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(String createdOn) {
        this.createdOn = createdOn;
    }

    public Long getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    public void setLastUpdatedBy(Long lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy;
    }

    public String getLastUpdatedOn() {
        return lastUpdatedOn;
    }

    public void setLastUpdatedOn(String lastUpdatedOn) {
        this.lastUpdatedOn = lastUpdatedOn;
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

        private FgModTagRelDTO instance = new FgModTagRelDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder tagReferenceNo(String tagReferenceNo) {
            instance.setTagReferenceNo(tagReferenceNo);
            return this;
        }

        public Builder targetEntityTypeCode(String targetEntityTypeCode) {
            instance.setTargetEntityTypeCode(targetEntityTypeCode);
            return this;
        }

        public Builder targetEntitySubTypeCode(String targetEntitySubTypeCode) {
            instance.setTargetEntitySubTypeCode(targetEntitySubTypeCode);
            return this;
        }

        public Builder targetEntityRefNo(String targetEntityRefNo) {
            instance.setTargetEntityRefNo(targetEntityRefNo);
            return this;
        }

        public Builder targetEntityVersionid(Long targetEntityVersionid) {
            instance.setTargetEntityVersionid(targetEntityVersionid);
            return this;
        }

        public Builder createdBy(Long createdBy) {
            instance.setCreatedBy(createdBy);
            return this;
        }

        public Builder createdOn(String createdOn) {
            instance.setCreatedOn(createdOn);
            return this;
        }

        public Builder lastUpdatedBy(Long lastUpdatedBy) {
            instance.setLastUpdatedBy(lastUpdatedBy);
            return this;
        }

        public Builder lastUpdatedOn(String lastUpdatedOn) {
            instance.setLastUpdatedOn(lastUpdatedOn);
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

        public FgModTagRelDTO build() {
            return instance;
        }
    }
}
