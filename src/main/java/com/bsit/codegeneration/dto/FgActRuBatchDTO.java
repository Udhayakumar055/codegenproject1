package com.bsit.codegeneration.dto;

import java.util.List;

public class FgActRuBatchDTO {

    private FgActRuJobdefDTO batchJobDefID_;

    private FgActRuJobdefDTO seedJobDefID_;

    private FgActRuJobdefDTO monitorJobDefID_;

    private FgActRuVariableDTO batchID_;

    private String ID_;

    private Long rev_;

    private String type_;

    private Long totalJobs_;

    private Long jobsCreated_;

    private Long jobsPerSeed_;

    private Long invocationsPerJob_;

    private Long suspensionState_;

    private String configuration_;

    private String tenantID_;

    private String createUserID_;

    private List<FgActRuVariableDTO> fgActRuVariableList;

    public FgActRuJobdefDTO getBatchJobDefID_() {
        return batchJobDefID_;
    }

    public void setBatchJobDefID_(FgActRuJobdefDTO batchJobDefID_) {
        this.batchJobDefID_ = batchJobDefID_;
    }

    public FgActRuJobdefDTO getSeedJobDefID_() {
        return seedJobDefID_;
    }

    public void setSeedJobDefID_(FgActRuJobdefDTO seedJobDefID_) {
        this.seedJobDefID_ = seedJobDefID_;
    }

    public FgActRuJobdefDTO getMonitorJobDefID_() {
        return monitorJobDefID_;
    }

    public void setMonitorJobDefID_(FgActRuJobdefDTO monitorJobDefID_) {
        this.monitorJobDefID_ = monitorJobDefID_;
    }

    public FgActRuVariableDTO getBatchID_() {
        return batchID_;
    }

    public void setBatchID_(FgActRuVariableDTO batchID_) {
        this.batchID_ = batchID_;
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

    public Long getTotalJobs_() {
        return totalJobs_;
    }

    public void setTotalJobs_(Long totalJobs_) {
        this.totalJobs_ = totalJobs_;
    }

    public Long getJobsCreated_() {
        return jobsCreated_;
    }

    public void setJobsCreated_(Long jobsCreated_) {
        this.jobsCreated_ = jobsCreated_;
    }

    public Long getJobsPerSeed_() {
        return jobsPerSeed_;
    }

    public void setJobsPerSeed_(Long jobsPerSeed_) {
        this.jobsPerSeed_ = jobsPerSeed_;
    }

    public Long getInvocationsPerJob_() {
        return invocationsPerJob_;
    }

    public void setInvocationsPerJob_(Long invocationsPerJob_) {
        this.invocationsPerJob_ = invocationsPerJob_;
    }

    public Long getSuspensionState_() {
        return suspensionState_;
    }

    public void setSuspensionState_(Long suspensionState_) {
        this.suspensionState_ = suspensionState_;
    }

    public String getConfiguration_() {
        return configuration_;
    }

    public void setConfiguration_(String configuration_) {
        this.configuration_ = configuration_;
    }

    public String getTenantID_() {
        return tenantID_;
    }

    public void setTenantID_(String tenantID_) {
        this.tenantID_ = tenantID_;
    }

    public String getCreateUserID_() {
        return createUserID_;
    }

    public void setCreateUserID_(String createUserID_) {
        this.createUserID_ = createUserID_;
    }

    public List<FgActRuVariableDTO> getFgActRuVariableList() {
        return fgActRuVariableList;
    }

    public void setFgActRuVariableList(List<FgActRuVariableDTO> fgActRuVariableList) {
        this.fgActRuVariableList = fgActRuVariableList;
    }

    public static class Builder {

        private FgActRuBatchDTO instance = new FgActRuBatchDTO();;

        public Builder batchJobDefID_(FgActRuJobdefDTO batchJobDefID_) {
            instance.setBatchJobDefID_(batchJobDefID_);
            return this;
        }

        public Builder seedJobDefID_(FgActRuJobdefDTO seedJobDefID_) {
            instance.setSeedJobDefID_(seedJobDefID_);
            return this;
        }

        public Builder monitorJobDefID_(FgActRuJobdefDTO monitorJobDefID_) {
            instance.setMonitorJobDefID_(monitorJobDefID_);
            return this;
        }

        public Builder batchID_(FgActRuVariableDTO batchID_) {
            instance.setBatchID_(batchID_);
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

        public Builder totalJobs_(Long totalJobs_) {
            instance.setTotalJobs_(totalJobs_);
            return this;
        }

        public Builder jobsCreated_(Long jobsCreated_) {
            instance.setJobsCreated_(jobsCreated_);
            return this;
        }

        public Builder jobsPerSeed_(Long jobsPerSeed_) {
            instance.setJobsPerSeed_(jobsPerSeed_);
            return this;
        }

        public Builder invocationsPerJob_(Long invocationsPerJob_) {
            instance.setInvocationsPerJob_(invocationsPerJob_);
            return this;
        }

        public Builder suspensionState_(Long suspensionState_) {
            instance.setSuspensionState_(suspensionState_);
            return this;
        }

        public Builder configuration_(String configuration_) {
            instance.setConfiguration_(configuration_);
            return this;
        }

        public Builder tenantID_(String tenantID_) {
            instance.setTenantID_(tenantID_);
            return this;
        }

        public Builder createUserID_(String createUserID_) {
            instance.setCreateUserID_(createUserID_);
            return this;
        }

        public Builder fgActRuVariableList(List<FgActRuVariableDTO> fgActRuVariableList) {
            instance.setFgActRuVariableList(fgActRuVariableList);
            return this;
        }

        public FgActRuBatchDTO build() {
            return instance;
        }
    }
}
