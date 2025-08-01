package com.bsit.codegeneration.record;

public record City(String cityID, String city, String countryID, java.time.LocalDateTime lastUpdate) {

    public static class Builder {

        private String cityID;

        private String city;

        private String countryID;

        private java.time.LocalDateTime lastUpdate;

        public Builder cityID(String cityID) {
            this.cityID = cityID;
            return this;
        }

        public Builder city(String city) {
            this.city = city;
            return this;
        }

        public Builder countryID(String countryID) {
            this.countryID = countryID;
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        public City build() {
            return new City(cityID, city, countryID, lastUpdate);
        }
    }
}
