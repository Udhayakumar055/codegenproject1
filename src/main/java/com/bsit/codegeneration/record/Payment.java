package com.bsit.codegeneration.record;

public record Payment(String paymentID, String customerID, String staffID, String rentalID, Long amount, java.time.LocalDateTime paymentDate) {

    public static class Builder {

        private String paymentID;

        private String customerID;

        private String staffID;

        private String rentalID;

        private Long amount;

        private java.time.LocalDateTime paymentDate;

        public Builder paymentID(String paymentID) {
            this.paymentID = paymentID;
            return this;
        }

        public Builder customerID(String customerID) {
            this.customerID = customerID;
            return this;
        }

        public Builder staffID(String staffID) {
            this.staffID = staffID;
            return this;
        }

        public Builder rentalID(String rentalID) {
            this.rentalID = rentalID;
            return this;
        }

        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        public Builder paymentDate(java.time.LocalDateTime paymentDate) {
            this.paymentDate = paymentDate;
            return this;
        }

        public Payment build() {
            return new Payment(paymentID, customerID, staffID, rentalID, amount, paymentDate);
        }
    }
}
