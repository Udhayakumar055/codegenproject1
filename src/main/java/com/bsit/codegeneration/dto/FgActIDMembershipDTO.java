package com.bsit.codegeneration.dto;

public class FgActIDMembershipDTO {

    private FgActIDGroupDTO groupID_;

    private FgActIDUserDTO userID_;

    public FgActIDGroupDTO getGroupID_() {
        return groupID_;
    }

    public void setGroupID_(FgActIDGroupDTO groupID_) {
        this.groupID_ = groupID_;
    }

    public FgActIDUserDTO getUserID_() {
        return userID_;
    }

    public void setUserID_(FgActIDUserDTO userID_) {
        this.userID_ = userID_;
    }

    public static class Builder {

        private FgActIDMembershipDTO instance = new FgActIDMembershipDTO();;

        public Builder groupID_(FgActIDGroupDTO groupID_) {
            instance.setGroupID_(groupID_);
            return this;
        }

        public Builder userID_(FgActIDUserDTO userID_) {
            instance.setUserID_(userID_);
            return this;
        }

        public FgActIDMembershipDTO build() {
            return instance;
        }
    }
}
