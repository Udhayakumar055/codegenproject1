package com.bsit.codegeneration.dto;

public class FgActRuCaseSentryPartDTO {

    private FgActRuCaseExecutionDTO caseInstID_;

    private FgActRuCaseExecutionDTO caseExecID_;

    private String ID_;

    private Long rev_;

    private String sentryID_;

    private String type_;

    private String sourceCaseExecID_;

    private String standardEvent_;

    private String source_;

    private String variableEvent_;

    private String variableName_;

    private Long satisfied_;

    private String tenantID_;

    public FgActRuCaseExecutionDTO getCaseInstID_() {
        return caseInstID_;
    }

    public void setCaseInstID_(FgActRuCaseExecutionDTO caseInstID_) {
        this.caseInstID_ = caseInstID_;
    }

    public FgActRuCaseExecutionDTO getCaseExecID_() {
        return caseExecID_;
    }

    public void setCaseExecID_(FgActRuCaseExecutionDTO caseExecID_) {
        this.caseExecID_ = caseExecID_;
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

    public String getSentryID_() {
        return sentryID_;
    }

    public void setSentryID_(String sentryID_) {
        this.sentryID_ = sentryID_;
    }

    public String getType_() {
        return type_;
    }

    public void setType_(String type_) {
        this.type_ = type_;
    }

    public String getSourceCaseExecID_() {
        return sourceCaseExecID_;
    }

    public void setSourceCaseExecID_(String sourceCaseExecID_) {
        this.sourceCaseExecID_ = sourceCaseExecID_;
    }

    public String getStandardEvent_() {
        return standardEvent_;
    }

    public void setStandardEvent_(String standardEvent_) {
        this.standardEvent_ = standardEvent_;
    }

    public String getSource_() {
        return source_;
    }

    public void setSource_(String source_) {
        this.source_ = source_;
    }

    public String getVariableEvent_() {
        return variableEvent_;
    }

    public void setVariableEvent_(String variableEvent_) {
        this.variableEvent_ = variableEvent_;
    }

    public String getVariableName_() {
        return variableName_;
    }

    public void setVariableName_(String variableName_) {
        this.variableName_ = variableName_;
    }

    public Long getSatisfied_() {
        return satisfied_;
    }

    public void setSatisfied_(Long satisfied_) {
        this.satisfied_ = satisfied_;
    }

    public String getTenantID_() {
        return tenantID_;
    }

    public void setTenantID_(String tenantID_) {
        this.tenantID_ = tenantID_;
    }

    public static class Builder {

        private FgActRuCaseSentryPartDTO instance = new FgActRuCaseSentryPartDTO();;

        public Builder caseInstID_(FgActRuCaseExecutionDTO caseInstID_) {
            instance.setCaseInstID_(caseInstID_);
            return this;
        }

        public Builder caseExecID_(FgActRuCaseExecutionDTO caseExecID_) {
            instance.setCaseExecID_(caseExecID_);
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

        public Builder sentryID_(String sentryID_) {
            instance.setSentryID_(sentryID_);
            return this;
        }

        public Builder type_(String type_) {
            instance.setType_(type_);
            return this;
        }

        public Builder sourceCaseExecID_(String sourceCaseExecID_) {
            instance.setSourceCaseExecID_(sourceCaseExecID_);
            return this;
        }

        public Builder standardEvent_(String standardEvent_) {
            instance.setStandardEvent_(standardEvent_);
            return this;
        }

        public Builder source_(String source_) {
            instance.setSource_(source_);
            return this;
        }

        public Builder variableEvent_(String variableEvent_) {
            instance.setVariableEvent_(variableEvent_);
            return this;
        }

        public Builder variableName_(String variableName_) {
            instance.setVariableName_(variableName_);
            return this;
        }

        public Builder satisfied_(Long satisfied_) {
            instance.setSatisfied_(satisfied_);
            return this;
        }

        public Builder tenantID_(String tenantID_) {
            instance.setTenantID_(tenantID_);
            return this;
        }

        public FgActRuCaseSentryPartDTO build() {
            return instance;
        }
    }
}
