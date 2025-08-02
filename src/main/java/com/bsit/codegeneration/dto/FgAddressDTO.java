package com.bsit.codegeneration.dto;

import java.util.List;

public class FgAddressDTO {

    private FgPartyAddressDTO address;

    private Long ID;

    private String addressLine1;

    private String addressLine2;

    private String addressLine3;

    private String countryCode;

    private String stateCode;

    private String cityCode;

    private String landMark;

    private String postCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String latitude;

    private String longitude;

    private Long sysDefined;

    private String systemSourceCode;

    private List<FgPartyAddressDTO> fgPartyAddressList;

    public FgPartyAddressDTO getAddress() {
        return address;
    }

    public void setAddress(FgPartyAddressDTO address) {
        this.address = address;
    }

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getAddressLine1() {
        return addressLine1;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
        return addressLine2;
    }

    public void setAddressLine2(String addressLine2) {
        this.addressLine2 = addressLine2;
    }

    public String getAddressLine3() {
        return addressLine3;
    }

    public void setAddressLine3(String addressLine3) {
        this.addressLine3 = addressLine3;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getStateCode() {
        return stateCode;
    }

    public void setStateCode(String stateCode) {
        this.stateCode = stateCode;
    }

    public String getCityCode() {
        return cityCode;
    }

    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }

    public String getLandMark() {
        return landMark;
    }

    public void setLandMark(String landMark) {
        this.landMark = landMark;
    }

    public String getPostCode() {
        return postCode;
    }

    public void setPostCode(String postCode) {
        this.postCode = postCode;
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

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public Long getSysDefined() {
        return sysDefined;
    }

    public void setSysDefined(Long sysDefined) {
        this.sysDefined = sysDefined;
    }

    public String getSystemSourceCode() {
        return systemSourceCode;
    }

    public void setSystemSourceCode(String systemSourceCode) {
        this.systemSourceCode = systemSourceCode;
    }

    public List<FgPartyAddressDTO> getFgPartyAddressList() {
        return fgPartyAddressList;
    }

    public void setFgPartyAddressList(List<FgPartyAddressDTO> fgPartyAddressList) {
        this.fgPartyAddressList = fgPartyAddressList;
    }

    public static class Builder {

        private FgAddressDTO instance = new FgAddressDTO();;

        public Builder address(FgPartyAddressDTO address) {
            instance.setAddress(address);
            return this;
        }

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder addressLine1(String addressLine1) {
            instance.setAddressLine1(addressLine1);
            return this;
        }

        public Builder addressLine2(String addressLine2) {
            instance.setAddressLine2(addressLine2);
            return this;
        }

        public Builder addressLine3(String addressLine3) {
            instance.setAddressLine3(addressLine3);
            return this;
        }

        public Builder countryCode(String countryCode) {
            instance.setCountryCode(countryCode);
            return this;
        }

        public Builder stateCode(String stateCode) {
            instance.setStateCode(stateCode);
            return this;
        }

        public Builder cityCode(String cityCode) {
            instance.setCityCode(cityCode);
            return this;
        }

        public Builder landMark(String landMark) {
            instance.setLandMark(landMark);
            return this;
        }

        public Builder postCode(String postCode) {
            instance.setPostCode(postCode);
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

        public Builder latitude(String latitude) {
            instance.setLatitude(latitude);
            return this;
        }

        public Builder longitude(String longitude) {
            instance.setLongitude(longitude);
            return this;
        }

        public Builder sysDefined(Long sysDefined) {
            instance.setSysDefined(sysDefined);
            return this;
        }

        public Builder systemSourceCode(String systemSourceCode) {
            instance.setSystemSourceCode(systemSourceCode);
            return this;
        }

        public Builder fgPartyAddressList(List<FgPartyAddressDTO> fgPartyAddressList) {
            instance.setFgPartyAddressList(fgPartyAddressList);
            return this;
        }

        public FgAddressDTO build() {
            return instance;
        }
    }
}
