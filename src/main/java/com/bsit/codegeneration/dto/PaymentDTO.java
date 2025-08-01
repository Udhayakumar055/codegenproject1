package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class PaymentDTO {

    private CustomerDTO customer;

    private RentalDTO rental;

    private StaffDTO staff;

    private String paymentID;

    private Long amount;

    private java.time.LocalDateTime paymentDate;

    public CustomerDTO getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDTO customer) {
        this.customer = customer;
    }

    public RentalDTO getRental() {
        return rental;
    }

    public void setRental(RentalDTO rental) {
        this.rental = rental;
    }

    public StaffDTO getStaff() {
        return staff;
    }

    public void setStaff(StaffDTO staff) {
        this.staff = staff;
    }

    public String getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(String paymentID) {
        this.paymentID = paymentID;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public java.time.LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(java.time.LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public static class Builder {

        private PaymentDTO instance = new PaymentDTO();;

        public Builder customer(CustomerDTO customer) {
            instance.setCustomer(customer);
            return this;
        }

        public Builder rental(RentalDTO rental) {
            instance.setRental(rental);
            return this;
        }

        public Builder staff(StaffDTO staff) {
            instance.setStaff(staff);
            return this;
        }

        public Builder paymentID(String paymentID) {
            instance.setPaymentID(paymentID);
            return this;
        }

        public Builder amount(Long amount) {
            instance.setAmount(amount);
            return this;
        }

        public Builder paymentDate(java.time.LocalDateTime paymentDate) {
            instance.setPaymentDate(paymentDate);
            return this;
        }

        public PaymentDTO build() {
            return instance;
        }
    }
}
