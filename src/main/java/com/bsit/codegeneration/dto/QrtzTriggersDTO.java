package com.bsit.codegeneration.dto;

import java.util.List;

public class QrtzTriggersDTO {

    private QrtzJobDetailsDTO schedName;

    private QrtzJobDetailsDTO jobName;

    private QrtzJobDetailsDTO jobGroup;

    private String triggerName;

    private String triggerGroup;

    private String description;

    private Long nextFireTime;

    private Long prevFireTime;

    private Long priority;

    private String triggerState;

    private String triggerType;

    private Long startTime;

    private Long endTime;

    private String calendarName;

    private Long misfireInstr;

    private String jobData;

    private List<QrtzBlobTriggersDTO> qrtzBlobTriggersList;

    private List<QrtzCronTriggersDTO> qrtzCronTriggersList;

    private List<QrtzSimpleTriggersDTO> qrtzSimpleTriggersList;

    private List<QrtzSimpropTriggersDTO> qrtzSimpropTriggersList;

    public QrtzJobDetailsDTO getSchedName() {
        return schedName;
    }

    public void setSchedName(QrtzJobDetailsDTO schedName) {
        this.schedName = schedName;
    }

    public QrtzJobDetailsDTO getJobName() {
        return jobName;
    }

    public void setJobName(QrtzJobDetailsDTO jobName) {
        this.jobName = jobName;
    }

    public QrtzJobDetailsDTO getJobGroup() {
        return jobGroup;
    }

    public void setJobGroup(QrtzJobDetailsDTO jobGroup) {
        this.jobGroup = jobGroup;
    }

    public String getTriggerName() {
        return triggerName;
    }

    public void setTriggerName(String triggerName) {
        this.triggerName = triggerName;
    }

    public String getTriggerGroup() {
        return triggerGroup;
    }

    public void setTriggerGroup(String triggerGroup) {
        this.triggerGroup = triggerGroup;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getNextFireTime() {
        return nextFireTime;
    }

    public void setNextFireTime(Long nextFireTime) {
        this.nextFireTime = nextFireTime;
    }

    public Long getPrevFireTime() {
        return prevFireTime;
    }

    public void setPrevFireTime(Long prevFireTime) {
        this.prevFireTime = prevFireTime;
    }

    public Long getPriority() {
        return priority;
    }

    public void setPriority(Long priority) {
        this.priority = priority;
    }

    public String getTriggerState() {
        return triggerState;
    }

    public void setTriggerState(String triggerState) {
        this.triggerState = triggerState;
    }

    public String getTriggerType() {
        return triggerType;
    }

    public void setTriggerType(String triggerType) {
        this.triggerType = triggerType;
    }

    public Long getStartTime() {
        return startTime;
    }

    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }

    public Long getEndTime() {
        return endTime;
    }

    public void setEndTime(Long endTime) {
        this.endTime = endTime;
    }

    public String getCalendarName() {
        return calendarName;
    }

    public void setCalendarName(String calendarName) {
        this.calendarName = calendarName;
    }

    public Long getMisfireInstr() {
        return misfireInstr;
    }

    public void setMisfireInstr(Long misfireInstr) {
        this.misfireInstr = misfireInstr;
    }

    public String getJobData() {
        return jobData;
    }

    public void setJobData(String jobData) {
        this.jobData = jobData;
    }

    public List<QrtzBlobTriggersDTO> getQrtzBlobTriggersList() {
        return qrtzBlobTriggersList;
    }

    public void setQrtzBlobTriggersList(List<QrtzBlobTriggersDTO> qrtzBlobTriggersList) {
        this.qrtzBlobTriggersList = qrtzBlobTriggersList;
    }

    public List<QrtzCronTriggersDTO> getQrtzCronTriggersList() {
        return qrtzCronTriggersList;
    }

    public void setQrtzCronTriggersList(List<QrtzCronTriggersDTO> qrtzCronTriggersList) {
        this.qrtzCronTriggersList = qrtzCronTriggersList;
    }

    public List<QrtzSimpleTriggersDTO> getQrtzSimpleTriggersList() {
        return qrtzSimpleTriggersList;
    }

    public void setQrtzSimpleTriggersList(List<QrtzSimpleTriggersDTO> qrtzSimpleTriggersList) {
        this.qrtzSimpleTriggersList = qrtzSimpleTriggersList;
    }

    public List<QrtzSimpropTriggersDTO> getQrtzSimpropTriggersList() {
        return qrtzSimpropTriggersList;
    }

    public void setQrtzSimpropTriggersList(List<QrtzSimpropTriggersDTO> qrtzSimpropTriggersList) {
        this.qrtzSimpropTriggersList = qrtzSimpropTriggersList;
    }

    public static class Builder {

        private QrtzTriggersDTO instance = new QrtzTriggersDTO();;

        public Builder schedName(QrtzJobDetailsDTO schedName) {
            instance.setSchedName(schedName);
            return this;
        }

        public Builder jobName(QrtzJobDetailsDTO jobName) {
            instance.setJobName(jobName);
            return this;
        }

        public Builder jobGroup(QrtzJobDetailsDTO jobGroup) {
            instance.setJobGroup(jobGroup);
            return this;
        }

        public Builder triggerName(String triggerName) {
            instance.setTriggerName(triggerName);
            return this;
        }

        public Builder triggerGroup(String triggerGroup) {
            instance.setTriggerGroup(triggerGroup);
            return this;
        }

        public Builder description(String description) {
            instance.setDescription(description);
            return this;
        }

        public Builder nextFireTime(Long nextFireTime) {
            instance.setNextFireTime(nextFireTime);
            return this;
        }

        public Builder prevFireTime(Long prevFireTime) {
            instance.setPrevFireTime(prevFireTime);
            return this;
        }

        public Builder priority(Long priority) {
            instance.setPriority(priority);
            return this;
        }

        public Builder triggerState(String triggerState) {
            instance.setTriggerState(triggerState);
            return this;
        }

        public Builder triggerType(String triggerType) {
            instance.setTriggerType(triggerType);
            return this;
        }

        public Builder startTime(Long startTime) {
            instance.setStartTime(startTime);
            return this;
        }

        public Builder endTime(Long endTime) {
            instance.setEndTime(endTime);
            return this;
        }

        public Builder calendarName(String calendarName) {
            instance.setCalendarName(calendarName);
            return this;
        }

        public Builder misfireInstr(Long misfireInstr) {
            instance.setMisfireInstr(misfireInstr);
            return this;
        }

        public Builder jobData(String jobData) {
            instance.setJobData(jobData);
            return this;
        }

        public Builder qrtzBlobTriggersList(List<QrtzBlobTriggersDTO> qrtzBlobTriggersList) {
            instance.setQrtzBlobTriggersList(qrtzBlobTriggersList);
            return this;
        }

        public Builder qrtzCronTriggersList(List<QrtzCronTriggersDTO> qrtzCronTriggersList) {
            instance.setQrtzCronTriggersList(qrtzCronTriggersList);
            return this;
        }

        public Builder qrtzSimpleTriggersList(List<QrtzSimpleTriggersDTO> qrtzSimpleTriggersList) {
            instance.setQrtzSimpleTriggersList(qrtzSimpleTriggersList);
            return this;
        }

        public Builder qrtzSimpropTriggersList(List<QrtzSimpropTriggersDTO> qrtzSimpropTriggersList) {
            instance.setQrtzSimpropTriggersList(qrtzSimpropTriggersList);
            return this;
        }

        public QrtzTriggersDTO build() {
            return instance;
        }
    }
}
