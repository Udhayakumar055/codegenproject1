package com.bsit.codegeneration.dto;

import java.util.List;
import java.time.LocalDateTime;

public class CountryDTO {

    private CountryDTO country;

    private java.time.LocalDateTime lastUpdate;

    private List<CityDTO> cityList;

    public CountryDTO getCountry() {
        return country;
    }

    public void setCountry(CountryDTO country) {
        this.country = country;
    }

    public java.time.LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(java.time.LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public List<CityDTO> getCityList() {
        return cityList;
    }

    public void setCityList(List<CityDTO> cityList) {
        this.cityList = cityList;
    }

    public static class Builder {

        private CountryDTO instance = new CountryDTO();;

        public Builder country(CountryDTO country) {
            instance.setCountry(country);
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            instance.setLastUpdate(lastUpdate);
            return this;
        }

        public Builder cityList(List<CityDTO> cityList) {
            instance.setCityList(cityList);
            return this;
        }

        public CountryDTO build() {
            return instance;
        }
    }
}
