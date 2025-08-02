package com.bsit.codegeneration.dto;

public class FgPartyOrgMembershipDTO {

    private Long ID;

    private Long partyID;

    private Long partyVersionID;

    private String partySubTypeCode;

    private String partyCode;

    private String memberCatCode;

    private String memberTypeCode;

    private String memberSubTypeCode;

    private Long partyUserID;

    private Long partyUserVersionID;

    private String userLoginID;

    private String name;

    private Long age;

    private String address;

    private String qualification;

    private String designationCode;

    private String titleCode;

    private String netWorth;

    private String relationshipCode;

    private String shareHoldingCode;

    private String sharePercentage;

    private String comments;

    private String activeCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String userSubTypeCode;

    private String emailID;

    private String phoneNo;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public Long getPartyID() {
        return partyID;
    }

    public void setPartyID(Long partyID) {
        this.partyID = partyID;
    }

    public Long getPartyVersionID() {
        return partyVersionID;
    }

    public void setPartyVersionID(Long partyVersionID) {
        this.partyVersionID = partyVersionID;
    }

    public String getPartySubTypeCode() {
        return partySubTypeCode;
    }

    public void setPartySubTypeCode(String partySubTypeCode) {
        this.partySubTypeCode = partySubTypeCode;
    }

    public String getPartyCode() {
        return partyCode;
    }

    public void setPartyCode(String partyCode) {
        this.partyCode = partyCode;
    }

    public String getMemberCatCode() {
        return memberCatCode;
    }

    public void setMemberCatCode(String memberCatCode) {
        this.memberCatCode = memberCatCode;
    }

    public String getMemberTypeCode() {
        return memberTypeCode;
    }

    public void setMemberTypeCode(String memberTypeCode) {
        this.memberTypeCode = memberTypeCode;
    }

    public String getMemberSubTypeCode() {
        return memberSubTypeCode;
    }

    public void setMemberSubTypeCode(String memberSubTypeCode) {
        this.memberSubTypeCode = memberSubTypeCode;
    }

    public Long getPartyUserID() {
        return partyUserID;
    }

    public void setPartyUserID(Long partyUserID) {
        this.partyUserID = partyUserID;
    }

    public Long getPartyUserVersionID() {
        return partyUserVersionID;
    }

    public void setPartyUserVersionID(Long partyUserVersionID) {
        this.partyUserVersionID = partyUserVersionID;
    }

    public String getUserLoginID() {
        return userLoginID;
    }

    public void setUserLoginID(String userLoginID) {
        this.userLoginID = userLoginID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getAge() {
        return age;
    }

    public void setAge(Long age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getDesignationCode() {
        return designationCode;
    }

    public void setDesignationCode(String designationCode) {
        this.designationCode = designationCode;
    }

    public String getTitleCode() {
        return titleCode;
    }

    public void setTitleCode(String titleCode) {
        this.titleCode = titleCode;
    }

    public String getNetWorth() {
        return netWorth;
    }

    public void setNetWorth(String netWorth) {
        this.netWorth = netWorth;
    }

    public String getRelationshipCode() {
        return relationshipCode;
    }

    public void setRelationshipCode(String relationshipCode) {
        this.relationshipCode = relationshipCode;
    }

    public String getShareHoldingCode() {
        return shareHoldingCode;
    }

    public void setShareHoldingCode(String shareHoldingCode) {
        this.shareHoldingCode = shareHoldingCode;
    }

    public String getSharePercentage() {
        return sharePercentage;
    }

    public void setSharePercentage(String sharePercentage) {
        this.sharePercentage = sharePercentage;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getActiveCode() {
        return activeCode;
    }

    public void setActiveCode(String activeCode) {
        this.activeCode = activeCode;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(String createdOn) {
        this.createdOn = createdOn;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public String getLastUpdatedOn() {
        return lastUpdatedOn;
    }

    public void setLastUpdatedOn(String lastUpdatedOn) {
        this.lastUpdatedOn = lastUpdatedOn;
    }

    public Long getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    public void setLastUpdatedBy(Long lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy;
    }

    public String getLastAuthorisedOn() {
        return lastAuthorisedOn;
    }

    public void setLastAuthorisedOn(String lastAuthorisedOn) {
        this.lastAuthorisedOn = lastAuthorisedOn;
    }

    public Long getLastAuthorisedBy() {
        return lastAuthorisedBy;
    }

    public void setLastAuthorisedBy(Long lastAuthorisedBy) {
        this.lastAuthorisedBy = lastAuthorisedBy;
    }

    public String getUserSubTypeCode() {
        return userSubTypeCode;
    }

    public void setUserSubTypeCode(String userSubTypeCode) {
        this.userSubTypeCode = userSubTypeCode;
    }

    public String getEmailID() {
        return emailID;
    }

    public void setEmailID(String emailID) {
        this.emailID = emailID;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public static class Builder {

        private FgPartyOrgMembershipDTO instance = new FgPartyOrgMembershipDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder partyID(Long partyID) {
            instance.setPartyID(partyID);
            return this;
        }

        public Builder partyVersionID(Long partyVersionID) {
            instance.setPartyVersionID(partyVersionID);
            return this;
        }

        public Builder partySubTypeCode(String partySubTypeCode) {
            instance.setPartySubTypeCode(partySubTypeCode);
            return this;
        }

        public Builder partyCode(String partyCode) {
            instance.setPartyCode(partyCode);
            return this;
        }

        public Builder memberCatCode(String memberCatCode) {
            instance.setMemberCatCode(memberCatCode);
            return this;
        }

        public Builder memberTypeCode(String memberTypeCode) {
            instance.setMemberTypeCode(memberTypeCode);
            return this;
        }

        public Builder memberSubTypeCode(String memberSubTypeCode) {
            instance.setMemberSubTypeCode(memberSubTypeCode);
            return this;
        }

        public Builder partyUserID(Long partyUserID) {
            instance.setPartyUserID(partyUserID);
            return this;
        }

        public Builder partyUserVersionID(Long partyUserVersionID) {
            instance.setPartyUserVersionID(partyUserVersionID);
            return this;
        }

        public Builder userLoginID(String userLoginID) {
            instance.setUserLoginID(userLoginID);
            return this;
        }

        public Builder name(String name) {
            instance.setName(name);
            return this;
        }

        public Builder age(Long age) {
            instance.setAge(age);
            return this;
        }

        public Builder address(String address) {
            instance.setAddress(address);
            return this;
        }

        public Builder qualification(String qualification) {
            instance.setQualification(qualification);
            return this;
        }

        public Builder designationCode(String designationCode) {
            instance.setDesignationCode(designationCode);
            return this;
        }

        public Builder titleCode(String titleCode) {
            instance.setTitleCode(titleCode);
            return this;
        }

        public Builder netWorth(String netWorth) {
            instance.setNetWorth(netWorth);
            return this;
        }

        public Builder relationshipCode(String relationshipCode) {
            instance.setRelationshipCode(relationshipCode);
            return this;
        }

        public Builder shareHoldingCode(String shareHoldingCode) {
            instance.setShareHoldingCode(shareHoldingCode);
            return this;
        }

        public Builder sharePercentage(String sharePercentage) {
            instance.setSharePercentage(sharePercentage);
            return this;
        }

        public Builder comments(String comments) {
            instance.setComments(comments);
            return this;
        }

        public Builder activeCode(String activeCode) {
            instance.setActiveCode(activeCode);
            return this;
        }

        public Builder statusCode(String statusCode) {
            instance.setStatusCode(statusCode);
            return this;
        }

        public Builder createdOn(String createdOn) {
            instance.setCreatedOn(createdOn);
            return this;
        }

        public Builder createdBy(Long createdBy) {
            instance.setCreatedBy(createdBy);
            return this;
        }

        public Builder lastUpdatedOn(String lastUpdatedOn) {
            instance.setLastUpdatedOn(lastUpdatedOn);
            return this;
        }

        public Builder lastUpdatedBy(Long lastUpdatedBy) {
            instance.setLastUpdatedBy(lastUpdatedBy);
            return this;
        }

        public Builder lastAuthorisedOn(String lastAuthorisedOn) {
            instance.setLastAuthorisedOn(lastAuthorisedOn);
            return this;
        }

        public Builder lastAuthorisedBy(Long lastAuthorisedBy) {
            instance.setLastAuthorisedBy(lastAuthorisedBy);
            return this;
        }

        public Builder userSubTypeCode(String userSubTypeCode) {
            instance.setUserSubTypeCode(userSubTypeCode);
            return this;
        }

        public Builder emailID(String emailID) {
            instance.setEmailID(emailID);
            return this;
        }

        public Builder phoneNo(String phoneNo) {
            instance.setPhoneNo(phoneNo);
            return this;
        }

        public FgPartyOrgMembershipDTO build() {
            return instance;
        }
    }
}
