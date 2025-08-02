package com.bsit.codegeneration.dto;

public class QrtzBlobTriggersDTO {

    private QrtzTriggersDTO schedName;

    private QrtzTriggersDTO triggerName;

    private QrtzTriggersDTO triggerGroup;

    private String blobData;

    public QrtzTriggersDTO getSchedName() {
        return schedName;
    }

    public void setSchedName(QrtzTriggersDTO schedName) {
        this.schedName = schedName;
    }

    public QrtzTriggersDTO getTriggerName() {
        return triggerName;
    }

    public void setTriggerName(QrtzTriggersDTO triggerName) {
        this.triggerName = triggerName;
    }

    public QrtzTriggersDTO getTriggerGroup() {
        return triggerGroup;
    }

    public void setTriggerGroup(QrtzTriggersDTO triggerGroup) {
        this.triggerGroup = triggerGroup;
    }

    public String getBlobData() {
        return blobData;
    }

    public void setBlobData(String blobData) {
        this.blobData = blobData;
    }

    public static class Builder {

        private QrtzBlobTriggersDTO instance = new QrtzBlobTriggersDTO();;

        public Builder schedName(QrtzTriggersDTO schedName) {
            instance.setSchedName(schedName);
            return this;
        }

        public Builder triggerName(QrtzTriggersDTO triggerName) {
            instance.setTriggerName(triggerName);
            return this;
        }

        public Builder triggerGroup(QrtzTriggersDTO triggerGroup) {
            instance.setTriggerGroup(triggerGroup);
            return this;
        }

        public Builder blobData(String blobData) {
            instance.setBlobData(blobData);
            return this;
        }

        public QrtzBlobTriggersDTO build() {
            return instance;
        }
    }
}
