package com.bsit.codegeneration.dto;

import java.util.List;

public class FgActReDecisionReqDefDTO {

    private String ID_;

    private Long rev_;

    private String category_;

    private String name_;

    private String key_;

    private Long version_;

    private String deploymentID_;

    private String resourceName_;

    private String dgrmResourceName_;

    private String tenantID_;

    private List<FgActReDecisionDefDTO> fgActReDecisionDefList;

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

    public String getCategory_() {
        return category_;
    }

    public void setCategory_(String category_) {
        this.category_ = category_;
    }

    public String getName_() {
        return name_;
    }

    public void setName_(String name_) {
        this.name_ = name_;
    }

    public String getKey_() {
        return key_;
    }

    public void setKey_(String key_) {
        this.key_ = key_;
    }

    public Long getVersion_() {
        return version_;
    }

    public void setVersion_(Long version_) {
        this.version_ = version_;
    }

    public String getDeploymentID_() {
        return deploymentID_;
    }

    public void setDeploymentID_(String deploymentID_) {
        this.deploymentID_ = deploymentID_;
    }

    public String getResourceName_() {
        return resourceName_;
    }

    public void setResourceName_(String resourceName_) {
        this.resourceName_ = resourceName_;
    }

    public String getDgrmResourceName_() {
        return dgrmResourceName_;
    }

    public void setDgrmResourceName_(String dgrmResourceName_) {
        this.dgrmResourceName_ = dgrmResourceName_;
    }

    public String getTenantID_() {
        return tenantID_;
    }

    public void setTenantID_(String tenantID_) {
        this.tenantID_ = tenantID_;
    }

    public List<FgActReDecisionDefDTO> getFgActReDecisionDefList() {
        return fgActReDecisionDefList;
    }

    public void setFgActReDecisionDefList(List<FgActReDecisionDefDTO> fgActReDecisionDefList) {
        this.fgActReDecisionDefList = fgActReDecisionDefList;
    }

    public static class Builder {

        private FgActReDecisionReqDefDTO instance = new FgActReDecisionReqDefDTO();;

        public Builder ID_(String ID_) {
            instance.setID_(ID_);
            return this;
        }

        public Builder rev_(Long rev_) {
            instance.setRev_(rev_);
            return this;
        }

        public Builder category_(String category_) {
            instance.setCategory_(category_);
            return this;
        }

        public Builder name_(String name_) {
            instance.setName_(name_);
            return this;
        }

        public Builder key_(String key_) {
            instance.setKey_(key_);
            return this;
        }

        public Builder version_(Long version_) {
            instance.setVersion_(version_);
            return this;
        }

        public Builder deploymentID_(String deploymentID_) {
            instance.setDeploymentID_(deploymentID_);
            return this;
        }

        public Builder resourceName_(String resourceName_) {
            instance.setResourceName_(resourceName_);
            return this;
        }

        public Builder dgrmResourceName_(String dgrmResourceName_) {
            instance.setDgrmResourceName_(dgrmResourceName_);
            return this;
        }

        public Builder tenantID_(String tenantID_) {
            instance.setTenantID_(tenantID_);
            return this;
        }

        public Builder fgActReDecisionDefList(List<FgActReDecisionDefDTO> fgActReDecisionDefList) {
            instance.setFgActReDecisionDefList(fgActReDecisionDefList);
            return this;
        }

        public FgActReDecisionReqDefDTO build() {
            return instance;
        }
    }
}
