package com.bsit.codegeneration.dto;

public class FgModProductLinkDTO {

    private Long ID;

    private String refID;

    private String typeCode;

    private String subTypeCode;

    private String childRefID;

    private String childTypeCode;

    private String childSubTypeCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private Long amount;

    private Long faceValue;

    private String discountPercentage;

    private String requestPercentage;

    private Long requestedAmount;

    private String programCode;

    private String offerCode;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getRefID() {
        return refID;
    }

    public void setRefID(String refID) {
        this.refID = refID;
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

    public String getChildRefID() {
        return childRefID;
    }

    public void setChildRefID(String childRefID) {
        this.childRefID = childRefID;
    }

    public String getChildTypeCode() {
        return childTypeCode;
    }

    public void setChildTypeCode(String childTypeCode) {
        this.childTypeCode = childTypeCode;
    }

    public String getChildSubTypeCode() {
        return childSubTypeCode;
    }

    public void setChildSubTypeCode(String childSubTypeCode) {
        this.childSubTypeCode = childSubTypeCode;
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

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public Long getFaceValue() {
        return faceValue;
    }

    public void setFaceValue(Long faceValue) {
        this.faceValue = faceValue;
    }

    public String getDiscountPercentage() {
        return discountPercentage;
    }

    public void setDiscountPercentage(String discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    public String getRequestPercentage() {
        return requestPercentage;
    }

    public void setRequestPercentage(String requestPercentage) {
        this.requestPercentage = requestPercentage;
    }

    public Long getRequestedAmount() {
        return requestedAmount;
    }

    public void setRequestedAmount(Long requestedAmount) {
        this.requestedAmount = requestedAmount;
    }

    public String getProgramCode() {
        return programCode;
    }

    public void setProgramCode(String programCode) {
        this.programCode = programCode;
    }

    public String getOfferCode() {
        return offerCode;
    }

    public void setOfferCode(String offerCode) {
        this.offerCode = offerCode;
    }

    public static class Builder {

        private FgModProductLinkDTO instance = new FgModProductLinkDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder refID(String refID) {
            instance.setRefID(refID);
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

        public Builder childRefID(String childRefID) {
            instance.setChildRefID(childRefID);
            return this;
        }

        public Builder childTypeCode(String childTypeCode) {
            instance.setChildTypeCode(childTypeCode);
            return this;
        }

        public Builder childSubTypeCode(String childSubTypeCode) {
            instance.setChildSubTypeCode(childSubTypeCode);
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

        public Builder amount(Long amount) {
            instance.setAmount(amount);
            return this;
        }

        public Builder faceValue(Long faceValue) {
            instance.setFaceValue(faceValue);
            return this;
        }

        public Builder discountPercentage(String discountPercentage) {
            instance.setDiscountPercentage(discountPercentage);
            return this;
        }

        public Builder requestPercentage(String requestPercentage) {
            instance.setRequestPercentage(requestPercentage);
            return this;
        }

        public Builder requestedAmount(Long requestedAmount) {
            instance.setRequestedAmount(requestedAmount);
            return this;
        }

        public Builder programCode(String programCode) {
            instance.setProgramCode(programCode);
            return this;
        }

        public Builder offerCode(String offerCode) {
            instance.setOfferCode(offerCode);
            return this;
        }

        public FgModProductLinkDTO build() {
            return instance;
        }
    }
}
