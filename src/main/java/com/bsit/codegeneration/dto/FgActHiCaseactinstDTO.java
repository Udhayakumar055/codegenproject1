package com.bsit.codegeneration.dto;

public class FgActHiCaseactinstDTO {

    private String ID_;

    private String parentActInstID_;

    private String caseDefID_;

    private String caseInstID_;

    private String caseActID_;

    private String taskID_;

    private String callProcInstID_;

    private String callCaseInstID_;

    private String caseActName_;

    private String caseActType_;

    private String createTime_;

    private String endTime_;

    private Long duration_;

    private Long state_;

    private Long required_;

    private String tenantID_;

    public String getID_() {
        return ID_;
    }

    public void setID_(String ID_) {
        this.ID_ = ID_;
    }

    public String getParentActInstID_() {
        return parentActInstID_;
    }

    public void setParentActInstID_(String parentActInstID_) {
        this.parentActInstID_ = parentActInstID_;
    }

    public String getCaseDefID_() {
        return caseDefID_;
    }

    public void setCaseDefID_(String caseDefID_) {
        this.caseDefID_ = caseDefID_;
    }

    public String getCaseInstID_() {
        return caseInstID_;
    }

    public void setCaseInstID_(String caseInstID_) {
        this.caseInstID_ = caseInstID_;
    }

    public String getCaseActID_() {
        return caseActID_;
    }

    public void setCaseActID_(String caseActID_) {
        this.caseActID_ = caseActID_;
    }

    public String getTaskID_() {
        return taskID_;
    }

    public void setTaskID_(String taskID_) {
        this.taskID_ = taskID_;
    }

    public String getCallProcInstID_() {
        return callProcInstID_;
    }

    public void setCallProcInstID_(String callProcInstID_) {
        this.callProcInstID_ = callProcInstID_;
    }

    public String getCallCaseInstID_() {
        return callCaseInstID_;
    }

    public void setCallCaseInstID_(String callCaseInstID_) {
        this.callCaseInstID_ = callCaseInstID_;
    }

    public String getCaseActName_() {
        return caseActName_;
    }

    public void setCaseActName_(String caseActName_) {
        this.caseActName_ = caseActName_;
    }

    public String getCaseActType_() {
        return caseActType_;
    }

    public void setCaseActType_(String caseActType_) {
        this.caseActType_ = caseActType_;
    }

    public String getCreateTime_() {
        return createTime_;
    }

    public void setCreateTime_(String createTime_) {
        this.createTime_ = createTime_;
    }

    public String getEndTime_() {
        return endTime_;
    }

    public void setEndTime_(String endTime_) {
        this.endTime_ = endTime_;
    }

    public Long getDuration_() {
        return duration_;
    }

    public void setDuration_(Long duration_) {
        this.duration_ = duration_;
    }

    public Long getState_() {
        return state_;
    }

    public void setState_(Long state_) {
        this.state_ = state_;
    }

    public Long getRequired_() {
        return required_;
    }

    public void setRequired_(Long required_) {
        this.required_ = required_;
    }

    public String getTenantID_() {
        return tenantID_;
    }

    public void setTenantID_(String tenantID_) {
        this.tenantID_ = tenantID_;
    }

    public static class Builder {

        private FgActHiCaseactinstDTO instance = new FgActHiCaseactinstDTO();;

        public Builder ID_(String ID_) {
            instance.setID_(ID_);
            return this;
        }

        public Builder parentActInstID_(String parentActInstID_) {
            instance.setParentActInstID_(parentActInstID_);
            return this;
        }

        public Builder caseDefID_(String caseDefID_) {
            instance.setCaseDefID_(caseDefID_);
            return this;
        }

        public Builder caseInstID_(String caseInstID_) {
            instance.setCaseInstID_(caseInstID_);
            return this;
        }

        public Builder caseActID_(String caseActID_) {
            instance.setCaseActID_(caseActID_);
            return this;
        }

        public Builder taskID_(String taskID_) {
            instance.setTaskID_(taskID_);
            return this;
        }

        public Builder callProcInstID_(String callProcInstID_) {
            instance.setCallProcInstID_(callProcInstID_);
            return this;
        }

        public Builder callCaseInstID_(String callCaseInstID_) {
            instance.setCallCaseInstID_(callCaseInstID_);
            return this;
        }

        public Builder caseActName_(String caseActName_) {
            instance.setCaseActName_(caseActName_);
            return this;
        }

        public Builder caseActType_(String caseActType_) {
            instance.setCaseActType_(caseActType_);
            return this;
        }

        public Builder createTime_(String createTime_) {
            instance.setCreateTime_(createTime_);
            return this;
        }

        public Builder endTime_(String endTime_) {
            instance.setEndTime_(endTime_);
            return this;
        }

        public Builder duration_(Long duration_) {
            instance.setDuration_(duration_);
            return this;
        }

        public Builder state_(Long state_) {
            instance.setState_(state_);
            return this;
        }

        public Builder required_(Long required_) {
            instance.setRequired_(required_);
            return this;
        }

        public Builder tenantID_(String tenantID_) {
            instance.setTenantID_(tenantID_);
            return this;
        }

        public FgActHiCaseactinstDTO build() {
            return instance;
        }
    }
}
