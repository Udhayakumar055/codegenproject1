package com.bsit.codegeneration.dto;

import java.util.List;

public class FgActIDTenantDTO {

    private FgActIDTenantMemberDTO tenantID_;

    private String ID_;

    private Long rev_;

    private String name_;

    private List<FgActIDTenantMemberDTO> fgActIDTenantMemberList;

    public FgActIDTenantMemberDTO getTenantID_() {
        return tenantID_;
    }

    public void setTenantID_(FgActIDTenantMemberDTO tenantID_) {
        this.tenantID_ = tenantID_;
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

    public List<FgActIDTenantMemberDTO> getFgActIDTenantMemberList() {
        return fgActIDTenantMemberList;
    }

    public void setFgActIDTenantMemberList(List<FgActIDTenantMemberDTO> fgActIDTenantMemberList) {
        this.fgActIDTenantMemberList = fgActIDTenantMemberList;
    }

    public static class Builder {

        private FgActIDTenantDTO instance = new FgActIDTenantDTO();;

        public Builder tenantID_(FgActIDTenantMemberDTO tenantID_) {
            instance.setTenantID_(tenantID_);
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

        public Builder fgActIDTenantMemberList(List<FgActIDTenantMemberDTO> fgActIDTenantMemberList) {
            instance.setFgActIDTenantMemberList(fgActIDTenantMemberList);
            return this;
        }

        public FgActIDTenantDTO build() {
            return instance;
        }
    }
}
