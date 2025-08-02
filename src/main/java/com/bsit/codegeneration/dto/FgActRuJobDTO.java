package com.bsit.codegeneration.dto;

public class FgActRuJobDTO {

    private FgActGeBytearrayDTO exceptionStackID_;

    private String ID_;

    private Long rev_;

    private String type_;

    private String lockExpTime_;

    private String lockOwner_;

    private Long exclusive_;

    private String executionID_;

    private String processInstanceID_;

    private String processDefID_;

    private String processDefKey_;

    private Long retries_;

    private String exceptionMsg_;

    private String duedate_;

    private String repeat_;

    private String handlerType_;

    private String handlerCfg_;

    private String deploymentID_;

    private Long suspensionState_;

    private String jobDefID_;

    private Long priority_;

    private Long sequenceCounter_;

    private String tenantID_;

    private String createTime_;

    private Long repeatOffset_;

    private String failedActID_;

    public FgActGeBytearrayDTO getExceptionStackID_() {
        return exceptionStackID_;
    }

    public void setExceptionStackID_(FgActGeBytearrayDTO exceptionStackID_) {
        this.exceptionStackID_ = exceptionStackID_;
    }

    public String getID_() {
        return ID_;
    }

    public void setID_(String ID_) {
        this.ID_ = ID_;
    }

    public Long getRev_() {
        return rev_;
    }

    public void setRev_(Long rev_) {
        this.rev_ = rev_;
    }

    public String getType_() {
        return type_;
    }

    public void setType_(String type_) {
        this.type_ = type_;
    }

    public String getLockExpTime_() {
        return lockExpTime_;
    }

    public void setLockExpTime_(String lockExpTime_) {
        this.lockExpTime_ = lockExpTime_;
    }

    public String getLockOwner_() {
        return lockOwner_;
    }

    public void setLockOwner_(String lockOwner_) {
        this.lockOwner_ = lockOwner_;
    }

    public Long getExclusive_() {
        return exclusive_;
    }

    public void setExclusive_(Long exclusive_) {
        this.exclusive_ = exclusive_;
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

    public Long getRetries_() {
        return retries_;
    }

    public void setRetries_(Long retries_) {
        this.retries_ = retries_;
    }

    public String getExceptionMsg_() {
        return exceptionMsg_;
    }

    public void setExceptionMsg_(String exceptionMsg_) {
        this.exceptionMsg_ = exceptionMsg_;
    }

    public String getDuedate_() {
        return duedate_;
    }

    public void setDuedate_(String duedate_) {
        this.duedate_ = duedate_;
    }

    public String getRepeat_() {
        return repeat_;
    }

    public void setRepeat_(String repeat_) {
        this.repeat_ = repeat_;
    }

    public String getHandlerType_() {
        return handlerType_;
    }

    public void setHandlerType_(String handlerType_) {
        this.handlerType_ = handlerType_;
    }

    public String getHandlerCfg_() {
        return handlerCfg_;
    }

    public void setHandlerCfg_(String handlerCfg_) {
        this.handlerCfg_ = handlerCfg_;
    }

    public String getDeploymentID_() {
        return deploymentID_;
    }

    public void setDeploymentID_(String deploymentID_) {
        this.deploymentID_ = deploymentID_;
    }

    public Long getSuspensionState_() {
        return suspensionState_;
    }

    public void setSuspensionState_(Long suspensionState_) {
        this.suspensionState_ = suspensionState_;
    }

    public String getJobDefID_() {
        return jobDefID_;
    }

    public void setJobDefID_(String jobDefID_) {
        this.jobDefID_ = jobDefID_;
    }

    public Long getPriority_() {
        return priority_;
    }

    public void setPriority_(Long priority_) {
        this.priority_ = priority_;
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

    public String getCreateTime_() {
        return createTime_;
    }

    public void setCreateTime_(String createTime_) {
        this.createTime_ = createTime_;
    }

    public Long getRepeatOffset_() {
        return repeatOffset_;
    }

    public void setRepeatOffset_(Long repeatOffset_) {
        this.repeatOffset_ = repeatOffset_;
    }

    public String getFailedActID_() {
        return failedActID_;
    }

    public void setFailedActID_(String failedActID_) {
        this.failedActID_ = failedActID_;
    }

    public static class Builder {

        private FgActRuJobDTO instance = new FgActRuJobDTO();;

        public Builder exceptionStackID_(FgActGeBytearrayDTO exceptionStackID_) {
            instance.setExceptionStackID_(exceptionStackID_);
            return this;
        }

        public Builder ID_(String ID_) {
            instance.setID_(ID_);
            return this;
        }

        public Builder rev_(Long rev_) {
            instance.setRev_(rev_);
            return this;
        }

        public Builder type_(String type_) {
            instance.setType_(type_);
            return this;
        }

        public Builder lockExpTime_(String lockExpTime_) {
            instance.setLockExpTime_(lockExpTime_);
            return this;
        }

        public Builder lockOwner_(String lockOwner_) {
            instance.setLockOwner_(lockOwner_);
            return this;
        }

        public Builder exclusive_(Long exclusive_) {
            instance.setExclusive_(exclusive_);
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

        public Builder retries_(Long retries_) {
            instance.setRetries_(retries_);
            return this;
        }

        public Builder exceptionMsg_(String exceptionMsg_) {
            instance.setExceptionMsg_(exceptionMsg_);
            return this;
        }

        public Builder duedate_(String duedate_) {
            instance.setDuedate_(duedate_);
            return this;
        }

        public Builder repeat_(String repeat_) {
            instance.setRepeat_(repeat_);
            return this;
        }

        public Builder handlerType_(String handlerType_) {
            instance.setHandlerType_(handlerType_);
            return this;
        }

        public Builder handlerCfg_(String handlerCfg_) {
            instance.setHandlerCfg_(handlerCfg_);
            return this;
        }

        public Builder deploymentID_(String deploymentID_) {
            instance.setDeploymentID_(deploymentID_);
            return this;
        }

        public Builder suspensionState_(Long suspensionState_) {
            instance.setSuspensionState_(suspensionState_);
            return this;
        }

        public Builder jobDefID_(String jobDefID_) {
            instance.setJobDefID_(jobDefID_);
            return this;
        }

        public Builder priority_(Long priority_) {
            instance.setPriority_(priority_);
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

        public Builder createTime_(String createTime_) {
            instance.setCreateTime_(createTime_);
            return this;
        }

        public Builder repeatOffset_(Long repeatOffset_) {
            instance.setRepeatOffset_(repeatOffset_);
            return this;
        }

        public Builder failedActID_(String failedActID_) {
            instance.setFailedActID_(failedActID_);
            return this;
        }

        public FgActRuJobDTO build() {
            return instance;
        }
    }
}
