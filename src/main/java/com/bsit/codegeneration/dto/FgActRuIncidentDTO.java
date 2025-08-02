package com.bsit.codegeneration.dto;

import java.util.List;

public class FgActRuIncidentDTO {

    private FgActRuIncidentDTO causeIncidentID_;

    private FgActRuIncidentDTO rootCauseIncidentID_;

    private FgActRuJobdefDTO jobDefID_;

    private String ID_;

    private Long rev_;

    private String incidentTimestamp_;

    private String incidentMsg_;

    private String incidentType_;

    private String executionID_;

    private String activityID_;

    private String procInstID_;

    private String procDefID_;

    private String configuration_;

    private String tenantID_;

    private String failedActivityID_;

    private List<FgActRuIncidentDTO> fgActRuIncidentList;

    public FgActRuIncidentDTO getCauseIncidentID_() {
        return causeIncidentID_;
    }

    public void setCauseIncidentID_(FgActRuIncidentDTO causeIncidentID_) {
        this.causeIncidentID_ = causeIncidentID_;
    }

    public FgActRuIncidentDTO getRootCauseIncidentID_() {
        return rootCauseIncidentID_;
    }

    public void setRootCauseIncidentID_(FgActRuIncidentDTO rootCauseIncidentID_) {
        this.rootCauseIncidentID_ = rootCauseIncidentID_;
    }

    public FgActRuJobdefDTO getJobDefID_() {
        return jobDefID_;
    }

    public void setJobDefID_(FgActRuJobdefDTO jobDefID_) {
        this.jobDefID_ = jobDefID_;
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

    public String getIncidentTimestamp_() {
        return incidentTimestamp_;
    }

    public void setIncidentTimestamp_(String incidentTimestamp_) {
        this.incidentTimestamp_ = incidentTimestamp_;
    }

    public String getIncidentMsg_() {
        return incidentMsg_;
    }

    public void setIncidentMsg_(String incidentMsg_) {
        this.incidentMsg_ = incidentMsg_;
    }

    public String getIncidentType_() {
        return incidentType_;
    }

    public void setIncidentType_(String incidentType_) {
        this.incidentType_ = incidentType_;
    }

    public String getExecutionID_() {
        return executionID_;
    }

    public void setExecutionID_(String executionID_) {
        this.executionID_ = executionID_;
    }

    public String getActivityID_() {
        return activityID_;
    }

    public void setActivityID_(String activityID_) {
        this.activityID_ = activityID_;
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

    public String getFailedActivityID_() {
        return failedActivityID_;
    }

    public void setFailedActivityID_(String failedActivityID_) {
        this.failedActivityID_ = failedActivityID_;
    }

    public List<FgActRuIncidentDTO> getFgActRuIncidentList() {
        return fgActRuIncidentList;
    }

    public void setFgActRuIncidentList(List<FgActRuIncidentDTO> fgActRuIncidentList) {
        this.fgActRuIncidentList = fgActRuIncidentList;
    }

    public static class Builder {

        private FgActRuIncidentDTO instance = new FgActRuIncidentDTO();;

        public Builder causeIncidentID_(FgActRuIncidentDTO causeIncidentID_) {
            instance.setCauseIncidentID_(causeIncidentID_);
            return this;
        }

        public Builder rootCauseIncidentID_(FgActRuIncidentDTO rootCauseIncidentID_) {
            instance.setRootCauseIncidentID_(rootCauseIncidentID_);
            return this;
        }

        public Builder jobDefID_(FgActRuJobdefDTO jobDefID_) {
            instance.setJobDefID_(jobDefID_);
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

        public Builder incidentTimestamp_(String incidentTimestamp_) {
            instance.setIncidentTimestamp_(incidentTimestamp_);
            return this;
        }

        public Builder incidentMsg_(String incidentMsg_) {
            instance.setIncidentMsg_(incidentMsg_);
            return this;
        }

        public Builder incidentType_(String incidentType_) {
            instance.setIncidentType_(incidentType_);
            return this;
        }

        public Builder executionID_(String executionID_) {
            instance.setExecutionID_(executionID_);
            return this;
        }

        public Builder activityID_(String activityID_) {
            instance.setActivityID_(activityID_);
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

        public Builder configuration_(String configuration_) {
            instance.setConfiguration_(configuration_);
            return this;
        }

        public Builder tenantID_(String tenantID_) {
            instance.setTenantID_(tenantID_);
            return this;
        }

        public Builder failedActivityID_(String failedActivityID_) {
            instance.setFailedActivityID_(failedActivityID_);
            return this;
        }

        public Builder fgActRuIncidentList(List<FgActRuIncidentDTO> fgActRuIncidentList) {
            instance.setFgActRuIncidentList(fgActRuIncidentList);
            return this;
        }

        public FgActRuIncidentDTO build() {
            return instance;
        }
    }
}
