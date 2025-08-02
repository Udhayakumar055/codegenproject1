package com.bsit.codegeneration.dto;

public class FgActHiJobLogDTO {

    private String ID_;

    private String timestamp_;

    private String jobID_;

    private String jobDuedate_;

    private Long jobRetries_;

    private Long jobPriority_;

    private String jobExceptionMsg_;

    private String jobExceptionStackID_;

    private Long jobState_;

    private String jobDefID_;

    private String jobDefType_;

    private String jobDefConfiguration_;

    private String actID_;

    private String executionID_;

    private String processInstanceID_;

    private String processDefID_;

    private String processDefKey_;

    private String deploymentID_;

    private Long sequenceCounter_;

    private String tenantID_;

    private String rootProcInstID_;

    private String removalTime_;

    private String hostname_;

    private String failedActID_;

    public String getID_() {
        return ID_;
    }

    public void setID_(String ID_) {
        this.ID_ = ID_;
    }

    public String getTimestamp_() {
        return timestamp_;
    }

    public void setTimestamp_(String timestamp_) {
        this.timestamp_ = timestamp_;
    }

    public String getJobID_() {
        return jobID_;
    }

    public void setJobID_(String jobID_) {
        this.jobID_ = jobID_;
    }

    public String getJobDuedate_() {
        return jobDuedate_;
    }

    public void setJobDuedate_(String jobDuedate_) {
        this.jobDuedate_ = jobDuedate_;
    }

    public Long getJobRetries_() {
        return jobRetries_;
    }

    public void setJobRetries_(Long jobRetries_) {
        this.jobRetries_ = jobRetries_;
    }

    public Long getJobPriority_() {
        return jobPriority_;
    }

    public void setJobPriority_(Long jobPriority_) {
        this.jobPriority_ = jobPriority_;
    }

    public String getJobExceptionMsg_() {
        return jobExceptionMsg_;
    }

    public void setJobExceptionMsg_(String jobExceptionMsg_) {
        this.jobExceptionMsg_ = jobExceptionMsg_;
    }

    public String getJobExceptionStackID_() {
        return jobExceptionStackID_;
    }

    public void setJobExceptionStackID_(String jobExceptionStackID_) {
        this.jobExceptionStackID_ = jobExceptionStackID_;
    }

    public Long getJobState_() {
        return jobState_;
    }

    public void setJobState_(Long jobState_) {
        this.jobState_ = jobState_;
    }

    public String getJobDefID_() {
        return jobDefID_;
    }

    public void setJobDefID_(String jobDefID_) {
        this.jobDefID_ = jobDefID_;
    }

    public String getJobDefType_() {
        return jobDefType_;
    }

    public void setJobDefType_(String jobDefType_) {
        this.jobDefType_ = jobDefType_;
    }

    public String getJobDefConfiguration_() {
        return jobDefConfiguration_;
    }

    public void setJobDefConfiguration_(String jobDefConfiguration_) {
        this.jobDefConfiguration_ = jobDefConfiguration_;
    }

    public String getActID_() {
        return actID_;
    }

    public void setActID_(String actID_) {
        this.actID_ = actID_;
    }

    public String getExecutionID_() {
        return executionID_;
    }

    public void setExecutionID_(String executionID_) {
        this.executionID_ = executionID_;
    }

    public String getProcessInstanceID_() {
        return processInstanceID_;
    }

    public void setProcessInstanceID_(String processInstanceID_) {
        this.processInstanceID_ = processInstanceID_;
    }

    public String getProcessDefID_() {
        return processDefID_;
    }

    public void setProcessDefID_(String processDefID_) {
        this.processDefID_ = processDefID_;
    }

    public String getProcessDefKey_() {
        return processDefKey_;
    }

    public void setProcessDefKey_(String processDefKey_) {
        this.processDefKey_ = processDefKey_;
    }

    public String getDeploymentID_() {
        return deploymentID_;
    }

    public void setDeploymentID_(String deploymentID_) {
        this.deploymentID_ = deploymentID_;
    }

    public Long getSequenceCounter_() {
        return sequenceCounter_;
    }

    public void setSequenceCounter_(Long sequenceCounter_) {
        this.sequenceCounter_ = sequenceCounter_;
    }

    public String getTenantID_() {
        return tenantID_;
    }

    public void setTenantID_(String tenantID_) {
        this.tenantID_ = tenantID_;
    }

    public String getRootProcInstID_() {
        return rootProcInstID_;
    }

    public void setRootProcInstID_(String rootProcInstID_) {
        this.rootProcInstID_ = rootProcInstID_;
    }

    public String getRemovalTime_() {
        return removalTime_;
    }

    public void setRemovalTime_(String removalTime_) {
        this.removalTime_ = removalTime_;
    }

    public String getHostname_() {
        return hostname_;
    }

    public void setHostname_(String hostname_) {
        this.hostname_ = hostname_;
    }

    public String getFailedActID_() {
        return failedActID_;
    }

    public void setFailedActID_(String failedActID_) {
        this.failedActID_ = failedActID_;
    }

    public static class Builder {

        private FgActHiJobLogDTO instance = new FgActHiJobLogDTO();;

        public Builder ID_(String ID_) {
            instance.setID_(ID_);
            return this;
        }

        public Builder timestamp_(String timestamp_) {
            instance.setTimestamp_(timestamp_);
            return this;
        }

        public Builder jobID_(String jobID_) {
            instance.setJobID_(jobID_);
            return this;
        }

        public Builder jobDuedate_(String jobDuedate_) {
            instance.setJobDuedate_(jobDuedate_);
            return this;
        }

        public Builder jobRetries_(Long jobRetries_) {
            instance.setJobRetries_(jobRetries_);
            return this;
        }

        public Builder jobPriority_(Long jobPriority_) {
            instance.setJobPriority_(jobPriority_);
            return this;
        }

        public Builder jobExceptionMsg_(String jobExceptionMsg_) {
            instance.setJobExceptionMsg_(jobExceptionMsg_);
            return this;
        }

        public Builder jobExceptionStackID_(String jobExceptionStackID_) {
            instance.setJobExceptionStackID_(jobExceptionStackID_);
            return this;
        }

        public Builder jobState_(Long jobState_) {
            instance.setJobState_(jobState_);
            return this;
        }

        public Builder jobDefID_(String jobDefID_) {
            instance.setJobDefID_(jobDefID_);
            return this;
        }

        public Builder jobDefType_(String jobDefType_) {
            instance.setJobDefType_(jobDefType_);
            return this;
        }

        public Builder jobDefConfiguration_(String jobDefConfiguration_) {
            instance.setJobDefConfiguration_(jobDefConfiguration_);
            return this;
        }

        public Builder actID_(String actID_) {
            instance.setActID_(actID_);
            return this;
        }

        public Builder executionID_(String executionID_) {
            instance.setExecutionID_(executionID_);
            return this;
        }

        public Builder processInstanceID_(String processInstanceID_) {
            instance.setProcessInstanceID_(processInstanceID_);
            return this;
        }

        public Builder processDefID_(String processDefID_) {
            instance.setProcessDefID_(processDefID_);
            return this;
        }

        public Builder processDefKey_(String processDefKey_) {
            instance.setProcessDefKey_(processDefKey_);
            return this;
        }

        public Builder deploymentID_(String deploymentID_) {
            instance.setDeploymentID_(deploymentID_);
            return this;
        }

        public Builder sequenceCounter_(Long sequenceCounter_) {
            instance.setSequenceCounter_(sequenceCounter_);
            return this;
        }

        public Builder tenantID_(String tenantID_) {
            instance.setTenantID_(tenantID_);
            return this;
        }

        public Builder rootProcInstID_(String rootProcInstID_) {
            instance.setRootProcInstID_(rootProcInstID_);
            return this;
        }

        public Builder removalTime_(String removalTime_) {
            instance.setRemovalTime_(removalTime_);
            return this;
        }

        public Builder hostname_(String hostname_) {
            instance.setHostname_(hostname_);
            return this;
        }

        public Builder failedActID_(String failedActID_) {
            instance.setFailedActID_(failedActID_);
            return this;
        }

        public FgActHiJobLogDTO build() {
            return instance;
        }
    }
}
