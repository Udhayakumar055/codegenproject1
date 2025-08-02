package com.bsit.codegeneration.dto;

import java.util.List;

public class FgActIDUserDTO {

    private FgActIDGroupDTO groupID_;

    private String ID_;

    private Long rev_;

    private String first_;

    private String last_;

    private String email_;

    private String pwd_;

    private String salt_;

    private String pictureID_;

    private String lockExpTime_;

    private Long attempts_;

    private List<FgActIDMembershipDTO> fgActIDMembershipList;

    private List<FgActIDTenantMemberDTO> fgActIDTenantMemberList;

    public FgActIDGroupDTO getGroupID_() {
        return groupID_;
    }

    public void setGroupID_(FgActIDGroupDTO groupID_) {
        this.groupID_ = groupID_;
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

    public String getFirst_() {
        return first_;
    }

    public void setFirst_(String first_) {
        this.first_ = first_;
    }

    public String getLast_() {
        return last_;
    }

    public void setLast_(String last_) {
        this.last_ = last_;
    }

    public String getEmail_() {
        return email_;
    }

    public void setEmail_(String email_) {
        this.email_ = email_;
    }

    public String getPwd_() {
        return pwd_;
    }

    public void setPwd_(String pwd_) {
        this.pwd_ = pwd_;
    }

    public String getSalt_() {
        return salt_;
    }

    public void setSalt_(String salt_) {
        this.salt_ = salt_;
    }

    public String getPictureID_() {
        return pictureID_;
    }

    public void setPictureID_(String pictureID_) {
        this.pictureID_ = pictureID_;
    }

    public String getLockExpTime_() {
        return lockExpTime_;
    }

    public void setLockExpTime_(String lockExpTime_) {
        this.lockExpTime_ = lockExpTime_;
    }

    public Long getAttempts_() {
        return attempts_;
    }

    public void setAttempts_(Long attempts_) {
        this.attempts_ = attempts_;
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

        private FgActIDUserDTO instance = new FgActIDUserDTO();;

        public Builder groupID_(FgActIDGroupDTO groupID_) {
            instance.setGroupID_(groupID_);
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

        public Builder first_(String first_) {
            instance.setFirst_(first_);
            return this;
        }

        public Builder last_(String last_) {
            instance.setLast_(last_);
            return this;
        }

        public Builder email_(String email_) {
            instance.setEmail_(email_);
            return this;
        }

        public Builder pwd_(String pwd_) {
            instance.setPwd_(pwd_);
            return this;
        }

        public Builder salt_(String salt_) {
            instance.setSalt_(salt_);
            return this;
        }

        public Builder pictureID_(String pictureID_) {
            instance.setPictureID_(pictureID_);
            return this;
        }

        public Builder lockExpTime_(String lockExpTime_) {
            instance.setLockExpTime_(lockExpTime_);
            return this;
        }

        public Builder attempts_(Long attempts_) {
            instance.setAttempts_(attempts_);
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

        public FgActIDUserDTO build() {
            return instance;
        }
    }
}
