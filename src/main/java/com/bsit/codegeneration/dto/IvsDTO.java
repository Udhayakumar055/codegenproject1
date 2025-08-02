package com.bsit.codegeneration.dto;

public class IvsDTO {

    private String ID;

    private String schemecode;

    private Long debitinterest;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getSchemecode() {
        return schemecode;
    }

    public void setSchemecode(String schemecode) {
        this.schemecode = schemecode;
    }

    public Long getDebitinterest() {
        return debitinterest;
    }

    public void setDebitinterest(Long debitinterest) {
        this.debitinterest = debitinterest;
    }

    public static class Builder {

        private IvsDTO instance = new IvsDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder schemecode(String schemecode) {
            instance.setSchemecode(schemecode);
            return this;
        }

        public Builder debitinterest(Long debitinterest) {
            instance.setDebitinterest(debitinterest);
            return this;
        }

        public IvsDTO build() {
            return instance;
        }
    }
}
