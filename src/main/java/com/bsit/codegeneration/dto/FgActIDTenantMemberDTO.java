package com.bsit.codegeneration.dto;

public class FgActIDTenantMemberDTO {

    private FgActIDGroupDTO groupID_;

    private FgActIDTenantDTO tenantID_;

    private FgActIDUserDTO userID_;

    private String ID_;

    public FgActIDGroupDTO getGroupID_() {
        return groupID_;
    }

    public void setGroupID_(FgActIDGroupDTO groupID_) {
        this.groupID_ = groupID_;
    }

    public FgActIDTenantDTO getTenantID_() {
        return tenantID_;
    }

    public void setTenantID_(FgActIDTenantDTO tenantID_) {
        this.tenantID_ = tenantID_;
    }

    public FgActIDUserDTO getUserID_() {
        return userID_;
    }

    public void setUserID_(FgActIDUserDTO userID_) {
        this.userID_ = userID_;
    }

    public String getID_() {
        return ID_;
    }

    public void setID_(String ID_) {
        this.ID_ = ID_;
    }

    public static class Builder {

        private FgActIDTenantMemberDTO instance = new FgActIDTenantMemberDTO();;

        public Builder groupID_(FgActIDGroupDTO groupID_) {
            instance.setGroupID_(groupID_);
            return this;
        }

        public Builder tenantID_(FgActIDTenantDTO tenantID_) {
            instance.setTenantID_(tenantID_);
            return this;
        }

        public Builder userID_(FgActIDUserDTO userID_) {
            instance.setUserID_(userID_);
            return this;
        }

        public Builder ID_(String ID_) {
            instance.setID_(ID_);
            return this;
        }

        public FgActIDTenantMemberDTO build() {
            return instance;
        }
    }
}
