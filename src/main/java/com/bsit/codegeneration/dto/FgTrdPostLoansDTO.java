package com.bsit.codegeneration.dto;

public class FgTrdPostLoansDTO {

    private String ID;

    private String referenceID;

    private String typeCode;

    private String subTypeCode;

    private String activeCode;

    private String stageCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String template;

    private Long isTemplate;

    private String postLoanRefID;

    private String txnRefID;

    private String loanRefID;

    private String curCode;

    private Long principalOutstanding;

    private Long dspAmt;

    private Long equDspAmt;

    private String collectShort;

    private String accNo;

    private String parentRefID;

    private Long parentVersionID;

    private String irReferenceID;

    private String applicantParty;

    private String billRefID;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getReferenceID() {
        return referenceID;
    }

    public void setReferenceID(String referenceID) {
        this.referenceID = referenceID;
    }

    public String getTypeCode() {
        return typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public String getSubTypeCode() {
        return subTypeCode;
    }

    public void setSubTypeCode(String subTypeCode) {
        this.subTypeCode = subTypeCode;
    }

    public String getActiveCode() {
        return activeCode;
    }

    public void setActiveCode(String activeCode) {
        this.activeCode = activeCode;
    }

    public String getStageCode() {
        return stageCode;
    }

    public void setStageCode(String stageCode) {
        this.stageCode = stageCode;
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

    public String getTemplate() {
        return template;
    }

    public void setTemplate(String template) {
        this.template = template;
    }

    public Long getIsTemplate() {
        return isTemplate;
    }

    public void setIsTemplate(Long isTemplate) {
        this.isTemplate = isTemplate;
    }

    public String getPostLoanRefID() {
        return postLoanRefID;
    }

    public void setPostLoanRefID(String postLoanRefID) {
        this.postLoanRefID = postLoanRefID;
    }

    public String getTxnRefID() {
        return txnRefID;
    }

    public void setTxnRefID(String txnRefID) {
        this.txnRefID = txnRefID;
    }

    public String getLoanRefID() {
        return loanRefID;
    }

    public void setLoanRefID(String loanRefID) {
        this.loanRefID = loanRefID;
    }

    public String getCurCode() {
        return curCode;
    }

    public void setCurCode(String curCode) {
        this.curCode = curCode;
    }

    public Long getPrincipalOutstanding() {
        return principalOutstanding;
    }

    public void setPrincipalOutstanding(Long principalOutstanding) {
        this.principalOutstanding = principalOutstanding;
    }

    public Long getDspAmt() {
        return dspAmt;
    }

    public void setDspAmt(Long dspAmt) {
        this.dspAmt = dspAmt;
    }

    public Long getEquDspAmt() {
        return equDspAmt;
    }

    public void setEquDspAmt(Long equDspAmt) {
        this.equDspAmt = equDspAmt;
    }

    public String getCollectShort() {
        return collectShort;
    }

    public void setCollectShort(String collectShort) {
        this.collectShort = collectShort;
    }

    public String getAccNo() {
        return accNo;
    }

    public void setAccNo(String accNo) {
        this.accNo = accNo;
    }

    public String getParentRefID() {
        return parentRefID;
    }

    public void setParentRefID(String parentRefID) {
        this.parentRefID = parentRefID;
    }

    public Long getParentVersionID() {
        return parentVersionID;
    }

    public void setParentVersionID(Long parentVersionID) {
        this.parentVersionID = parentVersionID;
    }

    public String getIrReferenceID() {
        return irReferenceID;
    }

    public void setIrReferenceID(String irReferenceID) {
        this.irReferenceID = irReferenceID;
    }

    public String getApplicantParty() {
        return applicantParty;
    }

    public void setApplicantParty(String applicantParty) {
        this.applicantParty = applicantParty;
    }

    public String getBillRefID() {
        return billRefID;
    }

    public void setBillRefID(String billRefID) {
        this.billRefID = billRefID;
    }

    public static class Builder {

        private FgTrdPostLoansDTO instance = new FgTrdPostLoansDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder referenceID(String referenceID) {
            instance.setReferenceID(referenceID);
            return this;
        }

        public Builder typeCode(String typeCode) {
            instance.setTypeCode(typeCode);
            return this;
        }

        public Builder subTypeCode(String subTypeCode) {
            instance.setSubTypeCode(subTypeCode);
            return this;
        }

        public Builder activeCode(String activeCode) {
            instance.setActiveCode(activeCode);
            return this;
        }

        public Builder stageCode(String stageCode) {
            instance.setStageCode(stageCode);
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

        public Builder template(String template) {
            instance.setTemplate(template);
            return this;
        }

        public Builder isTemplate(Long isTemplate) {
            instance.setIsTemplate(isTemplate);
            return this;
        }

        public Builder postLoanRefID(String postLoanRefID) {
            instance.setPostLoanRefID(postLoanRefID);
            return this;
        }

        public Builder txnRefID(String txnRefID) {
            instance.setTxnRefID(txnRefID);
            return this;
        }

        public Builder loanRefID(String loanRefID) {
            instance.setLoanRefID(loanRefID);
            return this;
        }

        public Builder curCode(String curCode) {
            instance.setCurCode(curCode);
            return this;
        }

        public Builder principalOutstanding(Long principalOutstanding) {
            instance.setPrincipalOutstanding(principalOutstanding);
            return this;
        }

        public Builder dspAmt(Long dspAmt) {
            instance.setDspAmt(dspAmt);
            return this;
        }

        public Builder equDspAmt(Long equDspAmt) {
            instance.setEquDspAmt(equDspAmt);
            return this;
        }

        public Builder collectShort(String collectShort) {
            instance.setCollectShort(collectShort);
            return this;
        }

        public Builder accNo(String accNo) {
            instance.setAccNo(accNo);
            return this;
        }

        public Builder parentRefID(String parentRefID) {
            instance.setParentRefID(parentRefID);
            return this;
        }

        public Builder parentVersionID(Long parentVersionID) {
            instance.setParentVersionID(parentVersionID);
            return this;
        }

        public Builder irReferenceID(String irReferenceID) {
            instance.setIrReferenceID(irReferenceID);
            return this;
        }

        public Builder applicantParty(String applicantParty) {
            instance.setApplicantParty(applicantParty);
            return this;
        }

        public Builder billRefID(String billRefID) {
            instance.setBillRefID(billRefID);
            return this;
        }

        public FgTrdPostLoansDTO build() {
            return instance;
        }
    }
}
