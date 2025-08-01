package com.bsit.codegeneration.record;

public record Inventory(String inventoryID, String filmID, String storeID, java.time.LocalDateTime lastUpdate) {

    public static class Builder {

        private String inventoryID;

        private String filmID;

        private String storeID;

        private java.time.LocalDateTime lastUpdate;

        public Builder inventoryID(String inventoryID) {
            this.inventoryID = inventoryID;
            return this;
        }

        public Builder filmID(String filmID) {
            this.filmID = filmID;
            return this;
        }

        public Builder storeID(String storeID) {
            this.storeID = storeID;
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        public Inventory build() {
            return new Inventory(inventoryID, filmID, storeID, lastUpdate);
        }
    }
}
