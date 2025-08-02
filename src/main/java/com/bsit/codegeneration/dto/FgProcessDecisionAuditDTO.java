package com.bsit.codegeneration.dto;

public class FgProcessDecisionAuditDTO {

    private String ID;

    private String referenceID;

    private String typeCode;

    private String subTypeCode;

    private String activeCode;

    private String stageCode;

    private String statusCode;

    private String processID;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String template;

    private String applicantParty;

    private String fulfillmentParty;

    private Long isTemplate;

    private String decisionDefID;

    private String decisionOutputHash;

    private String decisionOutputRule;

    private String lastEvaluationTime;

    private String perfPartyCode;

    private String wfProcessDefID;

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

    public String getProcessID() {
        return processID;
    }

    public void setProcessID(String processID) {
        this.processID = processID;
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

    public String getApplicantParty() {
        return applicantParty;
    }

    public void setApplicantParty(String applicantParty) {
        this.applicantParty = applicantParty;
    }

    public String getFulfillmentParty() {
        return fulfillmentParty;
    }

    public void setFulfillmentParty(String fulfillmentParty) {
        this.fulfillmentParty = fulfillmentParty;
    }

    public Long getIsTemplate() {
        return isTemplate;
    }

    public void setIsTemplate(Long isTemplate) {
        this.isTemplate = isTemplate;
    }

    public String getDecisionDefID() {
        return decisionDefID;
    }

    public void setDecisionDefID(String decisionDefID) {
        this.decisionDefID = decisionDefID;
    }

    public String getDecisionOutputHash() {
        return decisionOutputHash;
    }

    public void setDecisionOutputHash(String decisionOutputHash) {
        this.decisionOutputHash = decisionOutputHash;
    }

    public String getDecisionOutputRule() {
        return decisionOutputRule;
    }

    public void setDecisionOutputRule(String decisionOutputRule) {
        this.decisionOutputRule = decisionOutputRule;
    }

    public String getLastEvaluationTime() {
        return lastEvaluationTime;
    }

    public void setLastEvaluationTime(String lastEvaluationTime) {
        this.lastEvaluationTime = lastEvaluationTime;
    }

    public String getPerfPartyCode() {
        return perfPartyCode;
    }

    public void setPerfPartyCode(String perfPartyCode) {
        this.perfPartyCode = perfPartyCode;
    }

    public String getWfProcessDefID() {
        return wfProcessDefID;
    }

    public void setWfProcessDefID(String wfProcessDefID) {
        this.wfProcessDefID = wfProcessDefID;
    }

    public static class Builder {

        private FgProcessDecisionAuditDTO instance = new FgProcessDecisionAuditDTO();;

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

        public Builder processID(String processID) {
            instance.setProcessID(processID);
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

        public Builder applicantParty(String applicantParty) {
            instance.setApplicantParty(applicantParty);
            return this;
        }

        public Builder fulfillmentParty(String fulfillmentParty) {
            instance.setFulfillmentParty(fulfillmentParty);
            return this;
        }

        public Builder isTemplate(Long isTemplate) {
            instance.setIsTemplate(isTemplate);
            return this;
        }

        public Builder decisionDefID(String decisionDefID) {
            instance.setDecisionDefID(decisionDefID);
            return this;
        }

        public Builder decisionOutputHash(String decisionOutputHash) {
            instance.setDecisionOutputHash(decisionOutputHash);
            return this;
        }

        public Builder decisionOutputRule(String decisionOutputRule) {
            instance.setDecisionOutputRule(decisionOutputRule);
            return this;
        }

        public Builder lastEvaluationTime(String lastEvaluationTime) {
            instance.setLastEvaluationTime(lastEvaluationTime);
            return this;
        }

        public Builder perfPartyCode(String perfPartyCode) {
            instance.setPerfPartyCode(perfPartyCode);
            return this;
        }

        public Builder wfProcessDefID(String wfProcessDefID) {
            instance.setWfProcessDefID(wfProcessDefID);
            return this;
        }

        public FgProcessDecisionAuditDTO build() {
            return instance;
        }
    }
}
