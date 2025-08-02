package com.bsit.codegeneration.dto;

import java.util.List;

public class FgActRuJobdefDTO {

    private String ID_;

    private Long rev_;

    private String procDefID_;

    private String procDefKey_;

    private String actID_;

    private String jobType_;

    private String jobConfiguration_;

    private Long suspensionState_;

    private Long jobPriority_;

    private String tenantID_;

    private String deploymentID_;

    private List<FgActRuBatchDTO> fgActRuBatchList;

    private List<FgActRuIncidentDTO> fgActRuIncidentList;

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

    public String getJobType_() {
        return jobType_;
    }

    public void setJobType_(String jobType_) {
        this.jobType_ = jobType_;
    }

    public String getJobConfiguration_() {
        return jobConfiguration_;
    }

    public void setJobConfiguration_(String jobConfiguration_) {
        this.jobConfiguration_ = jobConfiguration_;
    }

    public Long getSuspensionState_() {
        return suspensionState_;
    }

    public void setSuspensionState_(Long suspensionState_) {
        this.suspensionState_ = suspensionState_;
    }

    public Long getJobPriority_() {
        return jobPriority_;
    }

    public void setJobPriority_(Long jobPriority_) {
        this.jobPriority_ = jobPriority_;
    }

    public String getTenantID_() {
        return tenantID_;
    }

    public void setTenantID_(String tenantID_) {
        this.tenantID_ = tenantID_;
    }

    public String getDeploymentID_() {
        return deploymentID_;
    }

    public void setDeploymentID_(String deploymentID_) {
        this.deploymentID_ = deploymentID_;
    }

    public List<FgActRuBatchDTO> getFgActRuBatchList() {
        return fgActRuBatchList;
    }

    public void setFgActRuBatchList(List<FgActRuBatchDTO> fgActRuBatchList) {
        this.fgActRuBatchList = fgActRuBatchList;
    }

    public List<FgActRuIncidentDTO> getFgActRuIncidentList() {
        return fgActRuIncidentList;
    }

    public void setFgActRuIncidentList(List<FgActRuIncidentDTO> fgActRuIncidentList) {
        this.fgActRuIncidentList = fgActRuIncidentList;
    }

    public static class Builder {

        private FgActRuJobdefDTO instance = new FgActRuJobdefDTO();;

        public Builder ID_(String ID_) {
            instance.setID_(ID_);
            return this;
        }

        public Builder rev_(Long rev_) {
            instance.setRev_(rev_);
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

        public Builder jobType_(String jobType_) {
            instance.setJobType_(jobType_);
            return this;
        }

        public Builder jobConfiguration_(String jobConfiguration_) {
            instance.setJobConfiguration_(jobConfiguration_);
            return this;
        }

        public Builder suspensionState_(Long suspensionState_) {
            instance.setSuspensionState_(suspensionState_);
            return this;
        }

        public Builder jobPriority_(Long jobPriority_) {
            instance.setJobPriority_(jobPriority_);
            return this;
        }

        public Builder tenantID_(String tenantID_) {
            instance.setTenantID_(tenantID_);
            return this;
        }

        public Builder deploymentID_(String deploymentID_) {
            instance.setDeploymentID_(deploymentID_);
            return this;
        }

        public Builder fgActRuBatchList(List<FgActRuBatchDTO> fgActRuBatchList) {
            instance.setFgActRuBatchList(fgActRuBatchList);
            return this;
        }

        public Builder fgActRuIncidentList(List<FgActRuIncidentDTO> fgActRuIncidentList) {
            instance.setFgActRuIncidentList(fgActRuIncidentList);
            return this;
        }

        public FgActRuJobdefDTO build() {
            return instance;
        }
    }
}
