package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FgChargeManagementDTO {

    private Long ID;

    private String referenceID;

    private Long versionID;

    private String partyCode;

    private String partySubTypeCode;

    private String productCode;

    private String eventCode;

    private String categoryCode;

    private String chargeTypeCode;

    private String chargeStatusCode;

    private String chargeCode;

    private String currencyCode;

    private String taxCode;

    private String chargeBasisCode;

    private Long isRecurring;

    private java.time.LocalDateTime validFrom;

    private java.time.LocalDateTime validTo;

    private Long chargeAmount;

    private String uomCode;

    private Long limitAmount;

    private Long freeLimit;

    private String limitPeriodCode;

    private Long chargePercentage;

    private String statusCode;

    private String activeCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String template;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getReferenceID() {
        return referenceID;
    }

    public void setReferenceID(String referenceID) {
        this.referenceID = referenceID;
    }

    public Long getVersionID() {
        return versionID;
    }

    public void setVersionID(Long versionID) {
        this.versionID = versionID;
    }

    public String getPartyCode() {
        return partyCode;
    }

    public void setPartyCode(String partyCode) {
        this.partyCode = partyCode;
    }

    public String getPartySubTypeCode() {
        return partySubTypeCode;
    }

    public void setPartySubTypeCode(String partySubTypeCode) {
        this.partySubTypeCode = partySubTypeCode;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getEventCode() {
        return eventCode;
    }

    public void setEventCode(String eventCode) {
        this.eventCode = eventCode;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    public String getChargeTypeCode() {
        return chargeTypeCode;
    }

    public void setChargeTypeCode(String chargeTypeCode) {
        this.chargeTypeCode = chargeTypeCode;
    }

    public String getChargeStatusCode() {
        return chargeStatusCode;
    }

    public void setChargeStatusCode(String chargeStatusCode) {
        this.chargeStatusCode = chargeStatusCode;
    }

    public String getChargeCode() {
        return chargeCode;
    }

    public void setChargeCode(String chargeCode) {
        this.chargeCode = chargeCode;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }

    public String getChargeBasisCode() {
        return chargeBasisCode;
    }

    public void setChargeBasisCode(String chargeBasisCode) {
        this.chargeBasisCode = chargeBasisCode;
    }

    public Long getIsRecurring() {
        return isRecurring;
    }

    public void setIsRecurring(Long isRecurring) {
        this.isRecurring = isRecurring;
    }

    public java.time.LocalDateTime getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(java.time.LocalDateTime validFrom) {
        this.validFrom = validFrom;
    }

    public java.time.LocalDateTime getValidTo() {
        return validTo;
    }

    public void setValidTo(java.time.LocalDateTime validTo) {
        this.validTo = validTo;
    }

    public Long getChargeAmount() {
        return chargeAmount;
    }

    public void setChargeAmount(Long chargeAmount) {
        this.chargeAmount = chargeAmount;
    }

    public String getUomCode() {
        return uomCode;
    }

    public void setUomCode(String uomCode) {
        this.uomCode = uomCode;
    }

    public Long getLimitAmount() {
        return limitAmount;
    }

    public void setLimitAmount(Long limitAmount) {
        this.limitAmount = limitAmount;
    }

    public Long getFreeLimit() {
        return freeLimit;
    }

    public void setFreeLimit(Long freeLimit) {
        this.freeLimit = freeLimit;
    }

    public String getLimitPeriodCode() {
        return limitPeriodCode;
    }

    public void setLimitPeriodCode(String limitPeriodCode) {
        this.limitPeriodCode = limitPeriodCode;
    }

    public Long getChargePercentage() {
        return chargePercentage;
    }

    public void setChargePercentage(Long chargePercentage) {
        this.chargePercentage = chargePercentage;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getActiveCode() {
        return activeCode;
    }

    public void setActiveCode(String activeCode) {
        this.activeCode = activeCode;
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

    public static class Builder {

        private FgChargeManagementDTO instance = new FgChargeManagementDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder referenceID(String referenceID) {
            instance.setReferenceID(referenceID);
            return this;
        }

        public Builder versionID(Long versionID) {
            instance.setVersionID(versionID);
            return this;
        }

        public Builder partyCode(String partyCode) {
            instance.setPartyCode(partyCode);
            return this;
        }

        public Builder partySubTypeCode(String partySubTypeCode) {
            instance.setPartySubTypeCode(partySubTypeCode);
            return this;
        }

        public Builder productCode(String productCode) {
            instance.setProductCode(productCode);
            return this;
        }

        public Builder eventCode(String eventCode) {
            instance.setEventCode(eventCode);
            return this;
        }

        public Builder categoryCode(String categoryCode) {
            instance.setCategoryCode(categoryCode);
            return this;
        }

        public Builder chargeTypeCode(String chargeTypeCode) {
            instance.setChargeTypeCode(chargeTypeCode);
            return this;
        }

        public Builder chargeStatusCode(String chargeStatusCode) {
            instance.setChargeStatusCode(chargeStatusCode);
            return this;
        }

        public Builder chargeCode(String chargeCode) {
            instance.setChargeCode(chargeCode);
            return this;
        }

        public Builder currencyCode(String currencyCode) {
            instance.setCurrencyCode(currencyCode);
            return this;
        }

        public Builder taxCode(String taxCode) {
            instance.setTaxCode(taxCode);
            return this;
        }

        public Builder chargeBasisCode(String chargeBasisCode) {
            instance.setChargeBasisCode(chargeBasisCode);
            return this;
        }

        public Builder isRecurring(Long isRecurring) {
            instance.setIsRecurring(isRecurring);
            return this;
        }

        public Builder validFrom(java.time.LocalDateTime validFrom) {
            instance.setValidFrom(validFrom);
            return this;
        }

        public Builder validTo(java.time.LocalDateTime validTo) {
            instance.setValidTo(validTo);
            return this;
        }

        public Builder chargeAmount(Long chargeAmount) {
            instance.setChargeAmount(chargeAmount);
            return this;
        }

        public Builder uomCode(String uomCode) {
            instance.setUomCode(uomCode);
            return this;
        }

        public Builder limitAmount(Long limitAmount) {
            instance.setLimitAmount(limitAmount);
            return this;
        }

        public Builder freeLimit(Long freeLimit) {
            instance.setFreeLimit(freeLimit);
            return this;
        }

        public Builder limitPeriodCode(String limitPeriodCode) {
            instance.setLimitPeriodCode(limitPeriodCode);
            return this;
        }

        public Builder chargePercentage(Long chargePercentage) {
            instance.setChargePercentage(chargePercentage);
            return this;
        }

        public Builder statusCode(String statusCode) {
            instance.setStatusCode(statusCode);
            return this;
        }

        public Builder activeCode(String activeCode) {
            instance.setActiveCode(activeCode);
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

        public FgChargeManagementDTO build() {
            return instance;
        }
    }
}
