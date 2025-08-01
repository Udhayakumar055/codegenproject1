package com.bsit.codegeneration.dto;

import java.util.List;
import java.time.LocalDateTime;

public class CustomerDTO {

    private AddressDTO address;

    private StoreDTO store;

    private PaymentDTO customer;

    private String firstName;

    private String lastName;

    private String email;

    private String active;

    private java.time.LocalDateTime createDate;

    private java.time.LocalDateTime lastUpdate;

    private List<PaymentDTO> paymentList;

    private List<RentalDTO> rentalList;

    public AddressDTO getAddress() {
        return address;
    }

    public void setAddress(AddressDTO address) {
        this.address = address;
    }

    public StoreDTO getStore() {
        return store;
    }

    public void setStore(StoreDTO store) {
        this.store = store;
    }

    public PaymentDTO getCustomer() {
        return customer;
    }

    public void setCustomer(PaymentDTO customer) {
        this.customer = customer;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getActive() {
        return active;
    }

    public void setActive(String active) {
        this.active = active;
    }

    public java.time.LocalDateTime getCreateDate() {
        return createDate;
    }

    public void setCreateDate(java.time.LocalDateTime createDate) {
        this.createDate = createDate;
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

    public List<RentalDTO> getRentalList() {
        return rentalList;
    }

    public void setRentalList(List<RentalDTO> rentalList) {
        this.rentalList = rentalList;
    }

    public static class Builder {

        private CustomerDTO instance = new CustomerDTO();;

        public Builder address(AddressDTO address) {
            instance.setAddress(address);
            return this;
        }

        public Builder store(StoreDTO store) {
            instance.setStore(store);
            return this;
        }

        public Builder customer(PaymentDTO customer) {
            instance.setCustomer(customer);
            return this;
        }

        public Builder firstName(String firstName) {
            instance.setFirstName(firstName);
            return this;
        }

        public Builder lastName(String lastName) {
            instance.setLastName(lastName);
            return this;
        }

        public Builder email(String email) {
            instance.setEmail(email);
            return this;
        }

        public Builder active(String active) {
            instance.setActive(active);
            return this;
        }

        public Builder createDate(java.time.LocalDateTime createDate) {
            instance.setCreateDate(createDate);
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

        public Builder rentalList(List<RentalDTO> rentalList) {
            instance.setRentalList(rentalList);
            return this;
        }

        public CustomerDTO build() {
            return instance;
        }
    }
}
