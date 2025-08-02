package com.bsit.codegeneration.dto;

import java.util.List;

public class FgActRuCaseExecutionDTO {

    private FgActReCaseDefDTO caseDefID_;

    private FgActRuCaseExecutionDTO parentID_;

    private FgActRuCaseExecutionDTO caseInstID_;

    private FgActRuCaseSentryPartDTO caseExecID_;

    private FgActRuTaskDTO caseExecutionID_;

    private String ID_;

    private Long rev_;

    private String superCaseExec_;

    private String superExec_;

    private String businessKey_;

    private String actID_;

    private Long prevState_;

    private Long currentState_;

    private Long required_;

    private String tenantID_;

    private List<FgActRuCaseExecutionDTO> fgActRuCaseExecutionList;

    private List<FgActRuCaseSentryPartDTO> fgActRuCaseSentryPartList;

    private List<FgActRuTaskDTO> fgActRuTaskList;

    private List<FgActRuVariableDTO> fgActRuVariableList;

    public FgActReCaseDefDTO getCaseDefID_() {
        return caseDefID_;
    }

    public void setCaseDefID_(FgActReCaseDefDTO caseDefID_) {
        this.caseDefID_ = caseDefID_;
    }

    public FgActRuCaseExecutionDTO getParentID_() {
        return parentID_;
    }

    public void setParentID_(FgActRuCaseExecutionDTO parentID_) {
        this.parentID_ = parentID_;
    }

    public FgActRuCaseExecutionDTO getCaseInstID_() {
        return caseInstID_;
    }

    public void setCaseInstID_(FgActRuCaseExecutionDTO caseInstID_) {
        this.caseInstID_ = caseInstID_;
    }

    public FgActRuCaseSentryPartDTO getCaseExecID_() {
        return caseExecID_;
    }

    public void setCaseExecID_(FgActRuCaseSentryPartDTO caseExecID_) {
        this.caseExecID_ = caseExecID_;
    }

    public FgActRuTaskDTO getCaseExecutionID_() {
        return caseExecutionID_;
    }

    public void setCaseExecutionID_(FgActRuTaskDTO caseExecutionID_) {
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

    public String getSuperCaseExec_() {
        return superCaseExec_;
    }

    public void setSuperCaseExec_(String superCaseExec_) {
        this.superCaseExec_ = superCaseExec_;
    }

    public String getSuperExec_() {
        return superExec_;
    }

    public void setSuperExec_(String superExec_) {
        this.superExec_ = superExec_;
    }

    public String getBusinessKey_() {
        return businessKey_;
    }

    public void setBusinessKey_(String businessKey_) {
        this.businessKey_ = businessKey_;
    }

    public String getActID_() {
        return actID_;
    }

    public void setActID_(String actID_) {
        this.actID_ = actID_;
    }

    public Long getPrevState_() {
        return prevState_;
    }

    public void setPrevState_(Long prevState_) {
        this.prevState_ = prevState_;
    }

    public Long getCurrentState_() {
        return currentState_;
    }

    public void setCurrentState_(Long currentState_) {
        this.currentState_ = currentState_;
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

    public List<FgActRuCaseExecutionDTO> getFgActRuCaseExecutionList() {
        return fgActRuCaseExecutionList;
    }

    public void setFgActRuCaseExecutionList(List<FgActRuCaseExecutionDTO> fgActRuCaseExecutionList) {
        this.fgActRuCaseExecutionList = fgActRuCaseExecutionList;
    }

    public List<FgActRuCaseSentryPartDTO> getFgActRuCaseSentryPartList() {
        return fgActRuCaseSentryPartList;
    }

    public void setFgActRuCaseSentryPartList(List<FgActRuCaseSentryPartDTO> fgActRuCaseSentryPartList) {
        this.fgActRuCaseSentryPartList = fgActRuCaseSentryPartList;
    }

    public List<FgActRuTaskDTO> getFgActRuTaskList() {
        return fgActRuTaskList;
    }

    public void setFgActRuTaskList(List<FgActRuTaskDTO> fgActRuTaskList) {
        this.fgActRuTaskList = fgActRuTaskList;
    }

    public List<FgActRuVariableDTO> getFgActRuVariableList() {
        return fgActRuVariableList;
    }

    public void setFgActRuVariableList(List<FgActRuVariableDTO> fgActRuVariableList) {
        this.fgActRuVariableList = fgActRuVariableList;
    }

    public static class Builder {

        private FgActRuCaseExecutionDTO instance = new FgActRuCaseExecutionDTO();;

        public Builder caseDefID_(FgActReCaseDefDTO caseDefID_) {
            instance.setCaseDefID_(caseDefID_);
            return this;
        }

        public Builder parentID_(FgActRuCaseExecutionDTO parentID_) {
            instance.setParentID_(parentID_);
            return this;
        }

        public Builder caseInstID_(FgActRuCaseExecutionDTO caseInstID_) {
            instance.setCaseInstID_(caseInstID_);
            return this;
        }

        public Builder caseExecID_(FgActRuCaseSentryPartDTO caseExecID_) {
            instance.setCaseExecID_(caseExecID_);
            return this;
        }

        public Builder caseExecutionID_(FgActRuTaskDTO caseExecutionID_) {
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

        public Builder superCaseExec_(String superCaseExec_) {
            instance.setSuperCaseExec_(superCaseExec_);
            return this;
        }

        public Builder superExec_(String superExec_) {
            instance.setSuperExec_(superExec_);
            return this;
        }

        public Builder businessKey_(String businessKey_) {
            instance.setBusinessKey_(businessKey_);
            return this;
        }

        public Builder actID_(String actID_) {
            instance.setActID_(actID_);
            return this;
        }

        public Builder prevState_(Long prevState_) {
            instance.setPrevState_(prevState_);
            return this;
        }

        public Builder currentState_(Long currentState_) {
            instance.setCurrentState_(currentState_);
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

        public Builder fgActRuCaseExecutionList(List<FgActRuCaseExecutionDTO> fgActRuCaseExecutionList) {
            instance.setFgActRuCaseExecutionList(fgActRuCaseExecutionList);
            return this;
        }

        public Builder fgActRuCaseSentryPartList(List<FgActRuCaseSentryPartDTO> fgActRuCaseSentryPartList) {
            instance.setFgActRuCaseSentryPartList(fgActRuCaseSentryPartList);
            return this;
        }

        public Builder fgActRuTaskList(List<FgActRuTaskDTO> fgActRuTaskList) {
            instance.setFgActRuTaskList(fgActRuTaskList);
            return this;
        }

        public Builder fgActRuVariableList(List<FgActRuVariableDTO> fgActRuVariableList) {
            instance.setFgActRuVariableList(fgActRuVariableList);
            return this;
        }

        public FgActRuCaseExecutionDTO build() {
            return instance;
        }
    }
}
