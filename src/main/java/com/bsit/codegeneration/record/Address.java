package com.bsit.codegeneration.record;

public record Address(String addressID, String address, String address2, String district, String cityID, String postalCode, String phone, java.time.LocalDateTime lastUpdate) {

    public static class Builder {

        private String addressID;

        private String address;

        private String address2;

        private String district;

        private String cityID;

        private String postalCode;

        private String phone;

        private java.time.LocalDateTime lastUpdate;

        public Builder addressID(String addressID) {
            this.addressID = addressID;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder address2(String address2) {
            this.address2 = address2;
            return this;
        }

        public Builder district(String district) {
            this.district = district;
            return this;
        }

        public Builder cityID(String cityID) {
            this.cityID = cityID;
            return this;
        }

        public Builder postalCode(String postalCode) {
            this.postalCode = postalCode;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        public Address build() {
            return new Address(addressID, address, address2, district, cityID, postalCode, phone, lastUpdate);
        }
    }
}
