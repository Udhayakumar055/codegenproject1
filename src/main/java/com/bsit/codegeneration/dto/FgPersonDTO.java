package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FgPersonDTO {

    private Long ID;

    private String birthCountryCode;

    private String birthName;

    private String cityOfBirth;

    private String domicileCountryCode;

    private String genderCode;

    private String givenName;

    private String languageCode;

    private String middleName;

    private String minorIndicator;

    private String name;

    private String namePrefixCode;

    private String nameSuffix;

    private String nationalityCode;

    private String profession;

    private String provinceOfBirth;

    private String residenceCountryCode;

    private String residentialStatusCode;

    private String taxationCountryCode;

    private Long partyID;

    private Long partyVersionID;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String employeeNo;

    private java.time.LocalDateTime dateOfBirth;

    private java.time.LocalDateTime dateOfJoining;

    private String designation;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getBirthCountryCode() {
        return birthCountryCode;
    }

    public void setBirthCountryCode(String birthCountryCode) {
        this.birthCountryCode = birthCountryCode;
    }

    public String getBirthName() {
        return birthName;
    }

    public void setBirthName(String birthName) {
        this.birthName = birthName;
    }

    public String getCityOfBirth() {
        return cityOfBirth;
    }

    public void setCityOfBirth(String cityOfBirth) {
        this.cityOfBirth = cityOfBirth;
    }

    public String getDomicileCountryCode() {
        return domicileCountryCode;
    }

    public void setDomicileCountryCode(String domicileCountryCode) {
        this.domicileCountryCode = domicileCountryCode;
    }

    public String getGenderCode() {
        return genderCode;
    }

    public void setGenderCode(String genderCode) {
        this.genderCode = genderCode;
    }

    public String getGivenName() {
        return givenName;
    }

    public void setGivenName(String givenName) {
        this.givenName = givenName;
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getMinorIndicator() {
        return minorIndicator;
    }

    public void setMinorIndicator(String minorIndicator) {
        this.minorIndicator = minorIndicator;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNamePrefixCode() {
        return namePrefixCode;
    }

    public void setNamePrefixCode(String namePrefixCode) {
        this.namePrefixCode = namePrefixCode;
    }

    public String getNameSuffix() {
        return nameSuffix;
    }

    public void setNameSuffix(String nameSuffix) {
        this.nameSuffix = nameSuffix;
    }

    public String getNationalityCode() {
        return nationalityCode;
    }

    public void setNationalityCode(String nationalityCode) {
        this.nationalityCode = nationalityCode;
    }

    public String getProfession() {
        return profession;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public String getProvinceOfBirth() {
        return provinceOfBirth;
    }

    public void setProvinceOfBirth(String provinceOfBirth) {
        this.provinceOfBirth = provinceOfBirth;
    }

    public String getResidenceCountryCode() {
        return residenceCountryCode;
    }

    public void setResidenceCountryCode(String residenceCountryCode) {
        this.residenceCountryCode = residenceCountryCode;
    }

    public String getResidentialStatusCode() {
        return residentialStatusCode;
    }

    public void setResidentialStatusCode(String residentialStatusCode) {
        this.residentialStatusCode = residentialStatusCode;
    }

    public String getTaxationCountryCode() {
        return taxationCountryCode;
    }

    public void setTaxationCountryCode(String taxationCountryCode) {
        this.taxationCountryCode = taxationCountryCode;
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

    public String getEmployeeNo() {
        return employeeNo;
    }

    public void setEmployeeNo(String employeeNo) {
        this.employeeNo = employeeNo;
    }

    public java.time.LocalDateTime getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(java.time.LocalDateTime dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public java.time.LocalDateTime getDateOfJoining() {
        return dateOfJoining;
    }

    public void setDateOfJoining(java.time.LocalDateTime dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public static class Builder {

        private FgPersonDTO instance = new FgPersonDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder birthCountryCode(String birthCountryCode) {
            instance.setBirthCountryCode(birthCountryCode);
            return this;
        }

        public Builder birthName(String birthName) {
            instance.setBirthName(birthName);
            return this;
        }

        public Builder cityOfBirth(String cityOfBirth) {
            instance.setCityOfBirth(cityOfBirth);
            return this;
        }

        public Builder domicileCountryCode(String domicileCountryCode) {
            instance.setDomicileCountryCode(domicileCountryCode);
            return this;
        }

        public Builder genderCode(String genderCode) {
            instance.setGenderCode(genderCode);
            return this;
        }

        public Builder givenName(String givenName) {
            instance.setGivenName(givenName);
            return this;
        }

        public Builder languageCode(String languageCode) {
            instance.setLanguageCode(languageCode);
            return this;
        }

        public Builder middleName(String middleName) {
            instance.setMiddleName(middleName);
            return this;
        }

        public Builder minorIndicator(String minorIndicator) {
            instance.setMinorIndicator(minorIndicator);
            return this;
        }

        public Builder name(String name) {
            instance.setName(name);
            return this;
        }

        public Builder namePrefixCode(String namePrefixCode) {
            instance.setNamePrefixCode(namePrefixCode);
            return this;
        }

        public Builder nameSuffix(String nameSuffix) {
            instance.setNameSuffix(nameSuffix);
            return this;
        }

        public Builder nationalityCode(String nationalityCode) {
            instance.setNationalityCode(nationalityCode);
            return this;
        }

        public Builder profession(String profession) {
            instance.setProfession(profession);
            return this;
        }

        public Builder provinceOfBirth(String provinceOfBirth) {
            instance.setProvinceOfBirth(provinceOfBirth);
            return this;
        }

        public Builder residenceCountryCode(String residenceCountryCode) {
            instance.setResidenceCountryCode(residenceCountryCode);
            return this;
        }

        public Builder residentialStatusCode(String residentialStatusCode) {
            instance.setResidentialStatusCode(residentialStatusCode);
            return this;
        }

        public Builder taxationCountryCode(String taxationCountryCode) {
            instance.setTaxationCountryCode(taxationCountryCode);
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

        public Builder employeeNo(String employeeNo) {
            instance.setEmployeeNo(employeeNo);
            return this;
        }

        public Builder dateOfBirth(java.time.LocalDateTime dateOfBirth) {
            instance.setDateOfBirth(dateOfBirth);
            return this;
        }

        public Builder dateOfJoining(java.time.LocalDateTime dateOfJoining) {
            instance.setDateOfJoining(dateOfJoining);
            return this;
        }

        public Builder designation(String designation) {
            instance.setDesignation(designation);
            return this;
        }

        public FgPersonDTO build() {
            return instance;
        }
    }
}
