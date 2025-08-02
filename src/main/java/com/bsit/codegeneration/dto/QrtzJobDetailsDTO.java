package com.bsit.codegeneration.dto;

import java.util.List;

public class QrtzJobDetailsDTO {

    private QrtzTriggersDTO schedName;

    private QrtzTriggersDTO jobName;

    private QrtzTriggersDTO jobGroup;

    private String description;

    private String jobClassName;

    private String isDurable;

    private String isNonconcurrent;

    private String isUpdateData;

    private String requestsRecovery;

    private String jobData;

    private List<QrtzTriggersDTO> qrtzTriggersList;

    public QrtzTriggersDTO getSchedName() {
        return schedName;
    }

    public void setSchedName(QrtzTriggersDTO schedName) {
        this.schedName = schedName;
    }

    public QrtzTriggersDTO getJobName() {
        return jobName;
    }

    public void setJobName(QrtzTriggersDTO jobName) {
        this.jobName = jobName;
    }

    public QrtzTriggersDTO getJobGroup() {
        return jobGroup;
    }

    public void setJobGroup(QrtzTriggersDTO jobGroup) {
        this.jobGroup = jobGroup;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getJobClassName() {
        return jobClassName;
    }

    public void setJobClassName(String jobClassName) {
        this.jobClassName = jobClassName;
    }

    public String getIsDurable() {
        return isDurable;
    }

    public void setIsDurable(String isDurable) {
        this.isDurable = isDurable;
    }

    public String getIsNonconcurrent() {
        return isNonconcurrent;
    }

    public void setIsNonconcurrent(String isNonconcurrent) {
        this.isNonconcurrent = isNonconcurrent;
    }

    public String getIsUpdateData() {
        return isUpdateData;
    }

    public void setIsUpdateData(String isUpdateData) {
        this.isUpdateData = isUpdateData;
    }

    public String getRequestsRecovery() {
        return requestsRecovery;
    }

    public void setRequestsRecovery(String requestsRecovery) {
        this.requestsRecovery = requestsRecovery;
    }

    public String getJobData() {
        return jobData;
    }

    public void setJobData(String jobData) {
        this.jobData = jobData;
    }

    public List<QrtzTriggersDTO> getQrtzTriggersList() {
        return qrtzTriggersList;
    }

    public void setQrtzTriggersList(List<QrtzTriggersDTO> qrtzTriggersList) {
        this.qrtzTriggersList = qrtzTriggersList;
    }

    public static class Builder {

        private QrtzJobDetailsDTO instance = new QrtzJobDetailsDTO();;

        public Builder schedName(QrtzTriggersDTO schedName) {
            instance.setSchedName(schedName);
            return this;
        }

        public Builder jobName(QrtzTriggersDTO jobName) {
            instance.setJobName(jobName);
            return this;
        }

        public Builder jobGroup(QrtzTriggersDTO jobGroup) {
            instance.setJobGroup(jobGroup);
            return this;
        }

        public Builder description(String description) {
            instance.setDescription(description);
            return this;
        }

        public Builder jobClassName(String jobClassName) {
            instance.setJobClassName(jobClassName);
            return this;
        }

        public Builder isDurable(String isDurable) {
            instance.setIsDurable(isDurable);
            return this;
        }

        public Builder isNonconcurrent(String isNonconcurrent) {
            instance.setIsNonconcurrent(isNonconcurrent);
            return this;
        }

        public Builder isUpdateData(String isUpdateData) {
            instance.setIsUpdateData(isUpdateData);
            return this;
        }

        public Builder requestsRecovery(String requestsRecovery) {
            instance.setRequestsRecovery(requestsRecovery);
            return this;
        }

        public Builder jobData(String jobData) {
            instance.setJobData(jobData);
            return this;
        }

        public Builder qrtzTriggersList(List<QrtzTriggersDTO> qrtzTriggersList) {
            instance.setQrtzTriggersList(qrtzTriggersList);
            return this;
        }

        public QrtzJobDetailsDTO build() {
            return instance;
        }
    }
}
