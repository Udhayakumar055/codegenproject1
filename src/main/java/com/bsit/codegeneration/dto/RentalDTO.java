package com.bsit.codegeneration.dto;

import java.util.List;
import java.time.LocalDateTime;

public class RentalDTO {

    private CustomerDTO customer;

    private InventoryDTO inventory;

    private StaffDTO staff;

    private String rentalID;

    private java.time.LocalDateTime rentalDate;

    private java.time.LocalDateTime returnDate;

    private java.time.LocalDateTime lastUpdate;

    private List<PaymentDTO> paymentList;

    public CustomerDTO getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDTO customer) {
        this.customer = customer;
    }

    public InventoryDTO getInventory() {
        return inventory;
    }

    public void setInventory(InventoryDTO inventory) {
        this.inventory = inventory;
    }

    public StaffDTO getStaff() {
        return staff;
    }

    public void setStaff(StaffDTO staff) {
        this.staff = staff;
    }

    public String getRentalID() {
        return rentalID;
    }

    public void setRentalID(String rentalID) {
        this.rentalID = rentalID;
    }

    public java.time.LocalDateTime getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(java.time.LocalDateTime rentalDate) {
        this.rentalDate = rentalDate;
    }

    public java.time.LocalDateTime getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(java.time.LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }

    public java.time.LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(java.time.LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public List<PaymentDTO> getPaymentList() {
        return paymentList;
    }

    public void setPaymentList(List<PaymentDTO> paymentList) {
        this.paymentList = paymentList;
    }

    public static class Builder {

        private RentalDTO instance = new RentalDTO();;

        public Builder customer(CustomerDTO customer) {
            instance.setCustomer(customer);
            return this;
        }

        public Builder inventory(InventoryDTO inventory) {
            instance.setInventory(inventory);
            return this;
        }

        public Builder staff(StaffDTO staff) {
            instance.setStaff(staff);
            return this;
        }

        public Builder rentalID(String rentalID) {
            instance.setRentalID(rentalID);
            return this;
        }

        public Builder rentalDate(java.time.LocalDateTime rentalDate) {
            instance.setRentalDate(rentalDate);
            return this;
        }

        public Builder returnDate(java.time.LocalDateTime returnDate) {
            instance.setReturnDate(returnDate);
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            instance.setLastUpdate(lastUpdate);
            return this;
        }

        public Builder paymentList(List<PaymentDTO> paymentList) {
            instance.setPaymentList(paymentList);
            return this;
        }

        public RentalDTO build() {
            return instance;
        }
    }
}
