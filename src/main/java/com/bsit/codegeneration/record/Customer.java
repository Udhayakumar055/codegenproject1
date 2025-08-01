package com.bsit.codegeneration.record;

public record Customer(String customerID, String storeID, String firstName, String lastName, String email, String addressID, String active, java.time.LocalDateTime createDate, java.time.LocalDateTime lastUpdate) {

    public static class Builder {

        private String customerID;

        private String storeID;

        private String firstName;

        private String lastName;

        private String email;

        private String addressID;

        private String active;

        private java.time.LocalDateTime createDate;

        private java.time.LocalDateTime lastUpdate;

        public Builder customerID(String customerID) {
            this.customerID = customerID;
            return this;
        }

        public Builder storeID(String storeID) {
            this.storeID = storeID;
            return this;
        }

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder addressID(String addressID) {
            this.addressID = addressID;
            return this;
        }

        public Builder active(String active) {
            this.active = active;
            return this;
        }

        public Builder createDate(java.time.LocalDateTime createDate) {
            this.createDate = createDate;
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        public Customer build() {
            return new Customer(customerID, storeID, firstName, lastName, email, addressID, active, createDate, lastUpdate);
        }
    }
}
