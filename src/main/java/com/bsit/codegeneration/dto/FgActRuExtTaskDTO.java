package com.bsit.codegeneration.dto;

public class FgActRuExtTaskDTO {

    private FgActGeBytearrayDTO errorDetailsID_;

    private String ID_;

    private Long rev_;

    private String workerID_;

    private String topicName_;

    private Long retries_;

    private String errorMsg_;

    private String lockExpTime_;

    private Long suspensionState_;

    private String executionID_;

    private String procInstID_;

    private String procDefID_;

    private String procDefKey_;

    private String actID_;

    private String actInstID_;

    private String tenantID_;

    private Long priority_;

    public FgActGeBytearrayDTO getErrorDetailsID_() {
        return errorDetailsID_;
    }

    public void setErrorDetailsID_(FgActGeBytearrayDTO errorDetailsID_) {
        this.errorDetailsID_ = errorDetailsID_;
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

    public String getWorkerID_() {
        return workerID_;
    }

    public void setWorkerID_(String workerID_) {
        this.workerID_ = workerID_;
    }

    public String getTopicName_() {
        return topicName_;
    }

    public void setTopicName_(String topicName_) {
        this.topicName_ = topicName_;
    }

    public Long getRetries_() {
        return retries_;
    }

    public void setRetries_(Long retries_) {
        this.retries_ = retries_;
    }

    public String getErrorMsg_() {
        return errorMsg_;
    }

    public void setErrorMsg_(String errorMsg_) {
        this.errorMsg_ = errorMsg_;
    }

    public String getLockExpTime_() {
        return lockExpTime_;
    }

    public void setLockExpTime_(String lockExpTime_) {
        this.lockExpTime_ = lockExpTime_;
    }

    public Long getSuspensionState_() {
        return suspensionState_;
    }

    public void setSuspensionState_(Long suspensionState_) {
        this.suspensionState_ = suspensionState_;
    }

    public String getExecutionID_() {
        return executionID_;
    }

    public void setExecutionID_(String executionID_) {
        this.executionID_ = executionID_;
    }

    public String getProcInstID_() {
        return procInstID_;
    }

    public void setProcInstID_(String procInstID_) {
        this.procInstID_ = procInstID_;
    }

    public String getProcDefID_() {
        return procDefID_;
    }

    public void setProcDefID_(String procDefID_) {
        this.procDefID_ = procDefID_;
    }

    public String getProcDefKey_() {
        return procDefKey_;
    }

    public void setProcDefKey_(String procDefKey_) {
        this.procDefKey_ = procDefKey_;
    }

    public String getActID_() {
        return actID_;
    }

    public void setActID_(String actID_) {
        this.actID_ = actID_;
    }

    public String getActInstID_() {
        return actInstID_;
    }

    public void setActInstID_(String actInstID_) {
        this.actInstID_ = actInstID_;
    }

    public String getTenantID_() {
        return tenantID_;
    }

    public void setTenantID_(String tenantID_) {
        this.tenantID_ = tenantID_;
    }

    public Long getPriority_() {
        return priority_;
    }

    public void setPriority_(Long priority_) {
        this.priority_ = priority_;
    }

    public static class Builder {

        private FgActRuExtTaskDTO instance = new FgActRuExtTaskDTO();;

        public Builder errorDetailsID_(FgActGeBytearrayDTO errorDetailsID_) {
            instance.setErrorDetailsID_(errorDetailsID_);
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

        public Builder workerID_(String workerID_) {
            instance.setWorkerID_(workerID_);
            return this;
        }

        public Builder topicName_(String topicName_) {
            instance.setTopicName_(topicName_);
            return this;
        }

        public Builder retries_(Long retries_) {
            instance.setRetries_(retries_);
            return this;
        }

        public Builder errorMsg_(String errorMsg_) {
            instance.setErrorMsg_(errorMsg_);
            return this;
        }

        public Builder lockExpTime_(String lockExpTime_) {
            instance.setLockExpTime_(lockExpTime_);
            return this;
        }

        public Builder suspensionState_(Long suspensionState_) {
            instance.setSuspensionState_(suspensionState_);
            return this;
        }

        public Builder executionID_(String executionID_) {
            instance.setExecutionID_(executionID_);
            return this;
        }

        public Builder procInstID_(String procInstID_) {
            instance.setProcInstID_(procInstID_);
            return this;
        }

        public Builder procDefID_(String procDefID_) {
            instance.setProcDefID_(procDefID_);
            return this;
        }

        public Builder procDefKey_(String procDefKey_) {
            instance.setProcDefKey_(procDefKey_);
            return this;
        }

        public Builder actID_(String actID_) {
            instance.setActID_(actID_);
            return this;
        }

        public Builder actInstID_(String actInstID_) {
            instance.setActInstID_(actInstID_);
            return this;
        }

        public Builder tenantID_(String tenantID_) {
            instance.setTenantID_(tenantID_);
            return this;
        }

        public Builder priority_(Long priority_) {
            instance.setPriority_(priority_);
            return this;
        }

        public FgActRuExtTaskDTO build() {
            return instance;
        }
    }
}
