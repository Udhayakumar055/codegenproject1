package com.bsit.codegeneration.dto;

import java.util.List;

public class FgActGeBytearrayDTO {

    private FgActReDeploymentDTO deploymentID_;

    private FgActRuExtTaskDTO errorDetailsID_;

    private FgActRuJobDTO exceptionStackID_;

    private FgActRuVariableDTO bytearrayID_;

    private String ID_;

    private Long rev_;

    private String name_;

    private String bytes_;

    private Long generated_;

    private String tenantID_;

    private Long type_;

    private String createTime_;

    private String rootProcInstID_;

    private String removalTime_;

    private List<FgActRuExtTaskDTO> fgActRuExtTaskList;

    private List<FgActRuJobDTO> fgActRuJobList;

    private List<FgActRuVariableDTO> fgActRuVariableList;

    public FgActReDeploymentDTO getDeploymentID_() {
        return deploymentID_;
    }

    public void setDeploymentID_(FgActReDeploymentDTO deploymentID_) {
        this.deploymentID_ = deploymentID_;
    }

    public FgActRuExtTaskDTO getErrorDetailsID_() {
        return errorDetailsID_;
    }

    public void setErrorDetailsID_(FgActRuExtTaskDTO errorDetailsID_) {
        this.errorDetailsID_ = errorDetailsID_;
    }

    public FgActRuJobDTO getExceptionStackID_() {
        return exceptionStackID_;
    }

    public void setExceptionStackID_(FgActRuJobDTO exceptionStackID_) {
        this.exceptionStackID_ = exceptionStackID_;
    }

    public FgActRuVariableDTO getBytearrayID_() {
        return bytearrayID_;
    }

    public void setBytearrayID_(FgActRuVariableDTO bytearrayID_) {
        this.bytearrayID_ = bytearrayID_;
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

    public String getName_() {
        return name_;
    }

    public void setName_(String name_) {
        this.name_ = name_;
    }

    public String getBytes_() {
        return bytes_;
    }

    public void setBytes_(String bytes_) {
        this.bytes_ = bytes_;
    }

    public Long getGenerated_() {
        return generated_;
    }

    public void setGenerated_(Long generated_) {
        this.generated_ = generated_;
    }

    public String getTenantID_() {
        return tenantID_;
    }

    public void setTenantID_(String tenantID_) {
        this.tenantID_ = tenantID_;
    }

    public Long getType_() {
        return type_;
    }

    public void setType_(Long type_) {
        this.type_ = type_;
    }

    public String getCreateTime_() {
        return createTime_;
    }

    public void setCreateTime_(String createTime_) {
        this.createTime_ = createTime_;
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

    public List<FgActRuExtTaskDTO> getFgActRuExtTaskList() {
        return fgActRuExtTaskList;
    }

    public void setFgActRuExtTaskList(List<FgActRuExtTaskDTO> fgActRuExtTaskList) {
        this.fgActRuExtTaskList = fgActRuExtTaskList;
    }

    public List<FgActRuJobDTO> getFgActRuJobList() {
        return fgActRuJobList;
    }

    public void setFgActRuJobList(List<FgActRuJobDTO> fgActRuJobList) {
        this.fgActRuJobList = fgActRuJobList;
    }

    public List<FgActRuVariableDTO> getFgActRuVariableList() {
        return fgActRuVariableList;
    }

    public void setFgActRuVariableList(List<FgActRuVariableDTO> fgActRuVariableList) {
        this.fgActRuVariableList = fgActRuVariableList;
    }

    public static class Builder {

        private FgActGeBytearrayDTO instance = new FgActGeBytearrayDTO();;

        public Builder deploymentID_(FgActReDeploymentDTO deploymentID_) {
            instance.setDeploymentID_(deploymentID_);
            return this;
        }

        public Builder errorDetailsID_(FgActRuExtTaskDTO errorDetailsID_) {
            instance.setErrorDetailsID_(errorDetailsID_);
            return this;
        }

        public Builder exceptionStackID_(FgActRuJobDTO exceptionStackID_) {
            instance.setExceptionStackID_(exceptionStackID_);
            return this;
        }

        public Builder bytearrayID_(FgActRuVariableDTO bytearrayID_) {
            instance.setBytearrayID_(bytearrayID_);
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

        public Builder name_(String name_) {
            instance.setName_(name_);
            return this;
        }

        public Builder bytes_(String bytes_) {
            instance.setBytes_(bytes_);
            return this;
        }

        public Builder generated_(Long generated_) {
            instance.setGenerated_(generated_);
            return this;
        }

        public Builder tenantID_(String tenantID_) {
            instance.setTenantID_(tenantID_);
            return this;
        }

        public Builder type_(Long type_) {
            instance.setType_(type_);
            return this;
        }

        public Builder createTime_(String createTime_) {
            instance.setCreateTime_(createTime_);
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

        public Builder fgActRuExtTaskList(List<FgActRuExtTaskDTO> fgActRuExtTaskList) {
            instance.setFgActRuExtTaskList(fgActRuExtTaskList);
            return this;
        }

        public Builder fgActRuJobList(List<FgActRuJobDTO> fgActRuJobList) {
            instance.setFgActRuJobList(fgActRuJobList);
            return this;
        }

        public Builder fgActRuVariableList(List<FgActRuVariableDTO> fgActRuVariableList) {
            instance.setFgActRuVariableList(fgActRuVariableList);
            return this;
        }

        public FgActGeBytearrayDTO build() {
            return instance;
        }
    }
}
