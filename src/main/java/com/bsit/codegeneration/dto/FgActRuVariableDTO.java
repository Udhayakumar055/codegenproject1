package com.bsit.codegeneration.dto;

public class FgActRuVariableDTO {

    private FgActGeBytearrayDTO bytearrayID_;

    private FgActRuBatchDTO batchID_;

    private FgActRuCaseExecutionDTO caseInstID_;

    private FgActRuCaseExecutionDTO caseExecutionID_;

    private String ID_;

    private Long rev_;

    private String type_;

    private String name_;

    private String executionID_;

    private String procInstID_;

    private String taskID_;

    private Long double_;

    private Long long_;

    private String text_;

    private String text2_;

    private String varScope_;

    private Long sequenceCounter_;

    private Long isConcurrentLocal_;

    private String tenantID_;

    private String procDefID_;

    public FgActGeBytearrayDTO getBytearrayID_() {
        return bytearrayID_;
    }

    public void setBytearrayID_(FgActGeBytearrayDTO bytearrayID_) {
        this.bytearrayID_ = bytearrayID_;
    }

    public FgActRuBatchDTO getBatchID_() {
        return batchID_;
    }

    public void setBatchID_(FgActRuBatchDTO batchID_) {
        this.batchID_ = batchID_;
    }

    public FgActRuCaseExecutionDTO getCaseInstID_() {
        return caseInstID_;
    }

    public void setCaseInstID_(FgActRuCaseExecutionDTO caseInstID_) {
        this.caseInstID_ = caseInstID_;
    }

    public FgActRuCaseExecutionDTO getCaseExecutionID_() {
        return caseExecutionID_;
    }

    public void setCaseExecutionID_(FgActRuCaseExecutionDTO caseExecutionID_) {
        this.caseExecutionID_ = caseExecutionID_;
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

    public String getName_() {
        return name_;
    }

    public void setName_(String name_) {
        this.name_ = name_;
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

    public String getTaskID_() {
        return taskID_;
    }

    public void setTaskID_(String taskID_) {
        this.taskID_ = taskID_;
    }

    public Long getDouble_() {
        return double_;
    }

    public void setDouble_(Long double_) {
        this.double_ = double_;
    }

    public Long getLong_() {
        return long_;
    }

    public void setLong_(Long long_) {
        this.long_ = long_;
    }

    public String getText_() {
        return text_;
    }

    public void setText_(String text_) {
        this.text_ = text_;
    }

    public String getText2_() {
        return text2_;
    }

    public void setText2_(String text2_) {
        this.text2_ = text2_;
    }

    public String getVarScope_() {
        return varScope_;
    }

    public void setVarScope_(String varScope_) {
        this.varScope_ = varScope_;
    }

    public Long getSequenceCounter_() {
        return sequenceCounter_;
    }

    public void setSequenceCounter_(Long sequenceCounter_) {
        this.sequenceCounter_ = sequenceCounter_;
    }

    public Long getIsConcurrentLocal_() {
        return isConcurrentLocal_;
    }

    public void setIsConcurrentLocal_(Long isConcurrentLocal_) {
        this.isConcurrentLocal_ = isConcurrentLocal_;
    }

    public String getTenantID_() {
        return tenantID_;
    }

    public void setTenantID_(String tenantID_) {
        this.tenantID_ = tenantID_;
    }

    public String getProcDefID_() {
        return procDefID_;
    }

    public void setProcDefID_(String procDefID_) {
        this.procDefID_ = procDefID_;
    }

    public static class Builder {

        private FgActRuVariableDTO instance = new FgActRuVariableDTO();;

        public Builder bytearrayID_(FgActGeBytearrayDTO bytearrayID_) {
            instance.setBytearrayID_(bytearrayID_);
            return this;
        }

        public Builder batchID_(FgActRuBatchDTO batchID_) {
            instance.setBatchID_(batchID_);
            return this;
        }

        public Builder caseInstID_(FgActRuCaseExecutionDTO caseInstID_) {
            instance.setCaseInstID_(caseInstID_);
            return this;
        }

        public Builder caseExecutionID_(FgActRuCaseExecutionDTO caseExecutionID_) {
            instance.setCaseExecutionID_(caseExecutionID_);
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

        public Builder name_(String name_) {
            instance.setName_(name_);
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

        public Builder taskID_(String taskID_) {
            instance.setTaskID_(taskID_);
            return this;
        }

        public Builder double_(Long double_) {
            instance.setDouble_(double_);
            return this;
        }

        public Builder long_(Long long_) {
            instance.setLong_(long_);
            return this;
        }

        public Builder text_(String text_) {
            instance.setText_(text_);
            return this;
        }

        public Builder text2_(String text2_) {
            instance.setText2_(text2_);
            return this;
        }

        public Builder varScope_(String varScope_) {
            instance.setVarScope_(varScope_);
            return this;
        }

        public Builder sequenceCounter_(Long sequenceCounter_) {
            instance.setSequenceCounter_(sequenceCounter_);
            return this;
        }

        public Builder isConcurrentLocal_(Long isConcurrentLocal_) {
            instance.setIsConcurrentLocal_(isConcurrentLocal_);
            return this;
        }

        public Builder tenantID_(String tenantID_) {
            instance.setTenantID_(tenantID_);
            return this;
        }

        public Builder procDefID_(String procDefID_) {
            instance.setProcDefID_(procDefID_);
            return this;
        }

        public FgActRuVariableDTO build() {
            return instance;
        }
    }
}
