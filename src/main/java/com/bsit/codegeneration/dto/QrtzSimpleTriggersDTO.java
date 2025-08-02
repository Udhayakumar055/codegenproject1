package com.bsit.codegeneration.dto;

public class QrtzSimpleTriggersDTO {

    private QrtzTriggersDTO schedName;

    private QrtzTriggersDTO triggerName;

    private QrtzTriggersDTO triggerGroup;

    private Long repeatCount;

    private Long repeatInterval;

    private Long timesTriggered;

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

    public Long getRepeatCount() {
        return repeatCount;
    }

    public void setRepeatCount(Long repeatCount) {
        this.repeatCount = repeatCount;
    }

    public Long getRepeatInterval() {
        return repeatInterval;
    }

    public void setRepeatInterval(Long repeatInterval) {
        this.repeatInterval = repeatInterval;
    }

    public Long getTimesTriggered() {
        return timesTriggered;
    }

    public void setTimesTriggered(Long timesTriggered) {
        this.timesTriggered = timesTriggered;
    }

    public static class Builder {

        private QrtzSimpleTriggersDTO instance = new QrtzSimpleTriggersDTO();;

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

        public Builder repeatCount(Long repeatCount) {
            instance.setRepeatCount(repeatCount);
            return this;
        }

        public Builder repeatInterval(Long repeatInterval) {
            instance.setRepeatInterval(repeatInterval);
            return this;
        }

        public Builder timesTriggered(Long timesTriggered) {
            instance.setTimesTriggered(timesTriggered);
            return this;
        }

        public QrtzSimpleTriggersDTO build() {
            return instance;
        }
    }
}
