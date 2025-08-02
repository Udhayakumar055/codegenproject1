package com.bsit.codegeneration.dto;

public class QrtzPausedTriggerGrpsDTO {

    private String schedName;

    private String triggerGroup;

    public String getSchedName() {
        return schedName;
    }

    public void setSchedName(String schedName) {
        this.schedName = schedName;
    }

    public String getTriggerGroup() {
        return triggerGroup;
    }

    public void setTriggerGroup(String triggerGroup) {
        this.triggerGroup = triggerGroup;
    }

    public static class Builder {

        private QrtzPausedTriggerGrpsDTO instance = new QrtzPausedTriggerGrpsDTO();;

        public Builder schedName(String schedName) {
            instance.setSchedName(schedName);
            return this;
        }

        public Builder triggerGroup(String triggerGroup) {
            instance.setTriggerGroup(triggerGroup);
            return this;
        }

        public QrtzPausedTriggerGrpsDTO build() {
            return instance;
        }
    }
}
