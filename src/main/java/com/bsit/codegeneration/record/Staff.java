package com.bsit.codegeneration.record;

public record Staff(String staffID, String firstName, String lastName, String addressID, String email, String storeID, String active, String username, String password, java.time.LocalDateTime lastUpdate, String picture) {

    public static class Builder {

        private String staffID;

        private String firstName;

        private String lastName;

        private String addressID;

        private String email;

        private String storeID;

        private String active;

        private String username;

        private String password;

        private java.time.LocalDateTime lastUpdate;

        private String picture;

        public Builder staffID(String staffID) {
            this.staffID = staffID;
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

        public Builder addressID(String addressID) {
            this.addressID = addressID;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder storeID(String storeID) {
            this.storeID = storeID;
            return this;
        }

        public Builder active(String active) {
            this.active = active;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        public Builder picture(String picture) {
            this.picture = picture;
            return this;
        }

        public Staff build() {
            return new Staff(staffID, firstName, lastName, addressID, email, storeID, active, username, password, lastUpdate, picture);
        }
    }
}
