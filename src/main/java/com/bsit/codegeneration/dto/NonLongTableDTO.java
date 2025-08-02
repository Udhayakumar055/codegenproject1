package com.bsit.codegeneration.dto;

public class NonLongTableDTO {

    private Long ID;

    private String price;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public static class Builder {

        private NonLongTableDTO instance = new NonLongTableDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder price(String price) {
            instance.setPrice(price);
            return this;
        }

        public NonLongTableDTO build() {
            return instance;
        }
    }
}
