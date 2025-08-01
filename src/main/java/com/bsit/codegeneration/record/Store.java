package com.bsit.codegeneration.record;

public record Store(String storeID, String managerStaffID, String addressID, java.time.LocalDateTime lastUpdate) {

    public static class Builder {

        private String storeID;

        private String managerStaffID;

        private String addressID;

        private java.time.LocalDateTime lastUpdate;

        public Builder storeID(String storeID) {
            this.storeID = storeID;
            return this;
        }

        public Builder managerStaffID(String managerStaffID) {
            this.managerStaffID = managerStaffID;
            return this;
        }

        public Builder addressID(String addressID) {
            this.addressID = addressID;
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        public Store build() {
            return new Store(storeID, managerStaffID, addressID, lastUpdate);
        }
    }
}
