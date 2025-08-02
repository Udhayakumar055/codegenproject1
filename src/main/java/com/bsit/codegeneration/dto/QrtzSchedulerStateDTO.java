package com.bsit.codegeneration.dto;

public class QrtzSchedulerStateDTO {

    private String schedName;

    private String instanceName;

    private Long lastCheckinTime;

    private Long checkinInterval;

    public String getSchedName() {
        return schedName;
    }

    public void setSchedName(String schedName) {
        this.schedName = schedName;
    }

    public String getInstanceName() {
        return instanceName;
    }

    public void setInstanceName(String instanceName) {
        this.instanceName = instanceName;
    }

    public Long getLastCheckinTime() {
        return lastCheckinTime;
    }

    public void setLastCheckinTime(Long lastCheckinTime) {
        this.lastCheckinTime = lastCheckinTime;
    }

    public Long getCheckinInterval() {
        return checkinInterval;
    }

    public void setCheckinInterval(Long checkinInterval) {
        this.checkinInterval = checkinInterval;
    }

    public static class Builder {

        private QrtzSchedulerStateDTO instance = new QrtzSchedulerStateDTO();;

        public Builder schedName(String schedName) {
            instance.setSchedName(schedName);
            return this;
        }

        public Builder instanceName(String instanceName) {
            instance.setInstanceName(instanceName);
            return this;
        }

        public Builder lastCheckinTime(Long lastCheckinTime) {
            instance.setLastCheckinTime(lastCheckinTime);
            return this;
        }

        public Builder checkinInterval(Long checkinInterval) {
            instance.setCheckinInterval(checkinInterval);
            return this;
        }

        public QrtzSchedulerStateDTO build() {
            return instance;
        }
    }
}
