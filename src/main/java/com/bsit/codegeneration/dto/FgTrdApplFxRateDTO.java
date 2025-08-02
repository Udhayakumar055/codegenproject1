package com.bsit.codegeneration.dto;

public class FgTrdApplFxRateDTO {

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

    private String dealReference;

    private String buyingCur;

    private Long buyingAmt;

    private String sellingCur;

    private Long sellingAmt;

    private Long fxRate;

    private Long buyAmtAlloc;

    private Long sellAmtAlloc;

    private String entityRefID;

    private String irReferenceID;

    private String parentRefID;

    private Long parentVersionID;

    private String dealType;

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

    public String getDealReference() {
        return dealReference;
    }

    public void setDealReference(String dealReference) {
        this.dealReference = dealReference;
    }

    public String getBuyingCur() {
        return buyingCur;
    }

    public void setBuyingCur(String buyingCur) {
        this.buyingCur = buyingCur;
    }

    public Long getBuyingAmt() {
        return buyingAmt;
    }

    public void setBuyingAmt(Long buyingAmt) {
        this.buyingAmt = buyingAmt;
    }

    public String getSellingCur() {
        return sellingCur;
    }

    public void setSellingCur(String sellingCur) {
        this.sellingCur = sellingCur;
    }

    public Long getSellingAmt() {
        return sellingAmt;
    }

    public void setSellingAmt(Long sellingAmt) {
        this.sellingAmt = sellingAmt;
    }

    public Long getFxRate() {
        return fxRate;
    }

    public void setFxRate(Long fxRate) {
        this.fxRate = fxRate;
    }

    public Long getBuyAmtAlloc() {
        return buyAmtAlloc;
    }

    public void setBuyAmtAlloc(Long buyAmtAlloc) {
        this.buyAmtAlloc = buyAmtAlloc;
    }

    public Long getSellAmtAlloc() {
        return sellAmtAlloc;
    }

    public void setSellAmtAlloc(Long sellAmtAlloc) {
        this.sellAmtAlloc = sellAmtAlloc;
    }

    public String getEntityRefID() {
        return entityRefID;
    }

    public void setEntityRefID(String entityRefID) {
        this.entityRefID = entityRefID;
    }

    public String getIrReferenceID() {
        return irReferenceID;
    }

    public void setIrReferenceID(String irReferenceID) {
        this.irReferenceID = irReferenceID;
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

    public String getDealType() {
        return dealType;
    }

    public void setDealType(String dealType) {
        this.dealType = dealType;
    }

    public static class Builder {

        private FgTrdApplFxRateDTO instance = new FgTrdApplFxRateDTO();;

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

        public Builder dealReference(String dealReference) {
            instance.setDealReference(dealReference);
            return this;
        }

        public Builder buyingCur(String buyingCur) {
            instance.setBuyingCur(buyingCur);
            return this;
        }

        public Builder buyingAmt(Long buyingAmt) {
            instance.setBuyingAmt(buyingAmt);
            return this;
        }

        public Builder sellingCur(String sellingCur) {
            instance.setSellingCur(sellingCur);
            return this;
        }

        public Builder sellingAmt(Long sellingAmt) {
            instance.setSellingAmt(sellingAmt);
            return this;
        }

        public Builder fxRate(Long fxRate) {
            instance.setFxRate(fxRate);
            return this;
        }

        public Builder buyAmtAlloc(Long buyAmtAlloc) {
            instance.setBuyAmtAlloc(buyAmtAlloc);
            return this;
        }

        public Builder sellAmtAlloc(Long sellAmtAlloc) {
            instance.setSellAmtAlloc(sellAmtAlloc);
            return this;
        }

        public Builder entityRefID(String entityRefID) {
            instance.setEntityRefID(entityRefID);
            return this;
        }

        public Builder irReferenceID(String irReferenceID) {
            instance.setIrReferenceID(irReferenceID);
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

        public Builder dealType(String dealType) {
            instance.setDealType(dealType);
            return this;
        }

        public FgTrdApplFxRateDTO build() {
            return instance;
        }
    }
}
