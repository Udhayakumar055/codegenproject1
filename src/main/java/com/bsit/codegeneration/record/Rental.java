package com.bsit.codegeneration.record;

public record Rental(String rentalID, java.time.LocalDateTime rentalDate, String inventoryID, String customerID, java.time.LocalDateTime returnDate, String staffID, java.time.LocalDateTime lastUpdate) {

    public static class Builder {

        private String rentalID;

        private java.time.LocalDateTime rentalDate;

        private String inventoryID;

        private String customerID;

        private java.time.LocalDateTime returnDate;

        private String staffID;

        private java.time.LocalDateTime lastUpdate;

        public Builder rentalID(String rentalID) {
            this.rentalID = rentalID;
            return this;
        }

        public Builder rentalDate(java.time.LocalDateTime rentalDate) {
            this.rentalDate = rentalDate;
            return this;
        }

        public Builder inventoryID(String inventoryID) {
            this.inventoryID = inventoryID;
            return this;
        }

        public Builder customerID(String customerID) {
            this.customerID = customerID;
            return this;
        }

        public Builder returnDate(java.time.LocalDateTime returnDate) {
            this.returnDate = returnDate;
            return this;
        }

        public Builder staffID(String staffID) {
            this.staffID = staffID;
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        public Rental build() {
            return new Rental(rentalID, rentalDate, inventoryID, customerID, returnDate, staffID, lastUpdate);
        }
    }
}
