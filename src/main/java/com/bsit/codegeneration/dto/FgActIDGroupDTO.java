package com.bsit.codegeneration.dto;

import java.util.List;

public class FgActIDGroupDTO {

    private FgActIDMembershipDTO groupID_;

    private FgActIDUserDTO userID_;

    private String ID_;

    private Long rev_;

    private String name_;

    private String type_;

    private List<FgActIDMembershipDTO> fgActIDMembershipList;

    private List<FgActIDTenantMemberDTO> fgActIDTenantMemberList;

    public FgActIDMembershipDTO getGroupID_() {
        return groupID_;
    }

    public void setGroupID_(FgActIDMembershipDTO groupID_) {
        this.groupID_ = groupID_;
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

    public String getType_() {
        return type_;
    }

    public void setType_(String type_) {
        this.type_ = type_;
    }

    public List<FgActIDMembershipDTO> getFgActIDMembershipList() {
        return fgActIDMembershipList;
    }

    public void setFgActIDMembershipList(List<FgActIDMembershipDTO> fgActIDMembershipList) {
        this.fgActIDMembershipList = fgActIDMembershipList;
    }

    public List<FgActIDTenantMemberDTO> getFgActIDTenantMemberList() {
        return fgActIDTenantMemberList;
    }

    public void setFgActIDTenantMemberList(List<FgActIDTenantMemberDTO> fgActIDTenantMemberList) {
        this.fgActIDTenantMemberList = fgActIDTenantMemberList;
    }

    public static class Builder {

        private FgActIDGroupDTO instance = new FgActIDGroupDTO();;

        public Builder groupID_(FgActIDMembershipDTO groupID_) {
            instance.setGroupID_(groupID_);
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

        public Builder rev_(Long rev_) {
            instance.setRev_(rev_);
            return this;
        }

        public Builder name_(String name_) {
            instance.setName_(name_);
            return this;
        }

        public Builder type_(String type_) {
            instance.setType_(type_);
            return this;
        }

        public Builder fgActIDMembershipList(List<FgActIDMembershipDTO> fgActIDMembershipList) {
            instance.setFgActIDMembershipList(fgActIDMembershipList);
            return this;
        }

        public Builder fgActIDTenantMemberList(List<FgActIDTenantMemberDTO> fgActIDTenantMemberList) {
            instance.setFgActIDTenantMemberList(fgActIDTenantMemberList);
            return this;
        }

        public FgActIDGroupDTO build() {
            return instance;
        }
    }
}
