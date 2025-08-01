package com.bsit.codegeneration.record;

public record Country(String countryID, String country, java.time.LocalDateTime lastUpdate) {

    public static class Builder {

        private String countryID;

        private String country;

        private java.time.LocalDateTime lastUpdate;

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

        public Country build() {
            return new Country(countryID, country, lastUpdate);
        }
    }
}
