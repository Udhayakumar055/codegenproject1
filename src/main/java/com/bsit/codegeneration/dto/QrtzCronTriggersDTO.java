package com.bsit.codegeneration.dto;

public class QrtzCronTriggersDTO {

    private QrtzTriggersDTO schedName;

    private QrtzTriggersDTO triggerName;

    private QrtzTriggersDTO triggerGroup;

    private String cronExpression;

    private String timeZoneID;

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

    public String getCronExpression() {
        return cronExpression;
    }

    public void setCronExpression(String cronExpression) {
        this.cronExpression = cronExpression;
    }

    public String getTimeZoneID() {
        return timeZoneID;
    }

    public void setTimeZoneID(String timeZoneID) {
        this.timeZoneID = timeZoneID;
    }

    public static class Builder {

        private QrtzCronTriggersDTO instance = new QrtzCronTriggersDTO();;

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

        public Builder cronExpression(String cronExpression) {
            instance.setCronExpression(cronExpression);
            return this;
        }

        public Builder timeZoneID(String timeZoneID) {
            instance.setTimeZoneID(timeZoneID);
            return this;
        }

        public QrtzCronTriggersDTO build() {
            return instance;
        }
    }
}
