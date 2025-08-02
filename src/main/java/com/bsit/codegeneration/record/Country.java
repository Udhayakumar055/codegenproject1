package com.bsit.codegeneration.record;

import java.util.List;

public record Country(String countryID, String country, java.time.LocalDateTime lastUpdate, List<Country> countrys, List<City> citys) {

    public static class Builder {

        private String countryID;

        private String country;

        private java.time.LocalDateTime lastUpdate;

        private List<Country> countrys;

        private List<City> citys;

        public Builder countryID(String countryID) {
            this.countryID = countryID;
            return this;
        }

        public Builder country(String country) {
            this.country = country;
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        public Builder countrys(List<Country> countrys) {
            this.countrys = countrys;
            return this;
        }

        public Builder citys(List<City> citys) {
            this.citys = citys;
            return this;
        }

        public Country build() {
            return new Country(countryID, country, lastUpdate, countrys, citys);
        }
    }
}
