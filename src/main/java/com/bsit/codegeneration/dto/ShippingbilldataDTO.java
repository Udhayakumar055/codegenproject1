package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class ShippingbilldataDTO {

    private String status;

    private String shipbillno;

    private java.time.LocalDateTime shipbilldate;

    private String portcode;

    private String formno;

    private Long shippingbillamount;

    private String shippingbillcurr;

    private Long utilizedAmt;

    private Long unutilizedAmt;

    private String billrefno;

    private String counterParty;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getShipbillno() {
        return shipbillno;
    }

    public void setShipbillno(String shipbillno) {
        this.shipbillno = shipbillno;
    }

    public java.time.LocalDateTime getShipbilldate() {
        return shipbilldate;
    }

    public void setShipbilldate(java.time.LocalDateTime shipbilldate) {
        this.shipbilldate = shipbilldate;
    }

    public String getPortcode() {
        return portcode;
    }

    public void setPortcode(String portcode) {
        this.portcode = portcode;
    }

    public String getFormno() {
        return formno;
    }

    public void setFormno(String formno) {
        this.formno = formno;
    }

    public Long getShippingbillamount() {
        return shippingbillamount;
    }

    public void setShippingbillamount(Long shippingbillamount) {
        this.shippingbillamount = shippingbillamount;
    }

    public String getShippingbillcurr() {
        return shippingbillcurr;
    }

    public void setShippingbillcurr(String shippingbillcurr) {
        this.shippingbillcurr = shippingbillcurr;
    }

    public Long getUtilizedAmt() {
        return utilizedAmt;
    }

    public void setUtilizedAmt(Long utilizedAmt) {
        this.utilizedAmt = utilizedAmt;
    }

    public Long getUnutilizedAmt() {
        return unutilizedAmt;
    }

    public void setUnutilizedAmt(Long unutilizedAmt) {
        this.unutilizedAmt = unutilizedAmt;
    }

    public String getBillrefno() {
        return billrefno;
    }

    public void setBillrefno(String billrefno) {
        this.billrefno = billrefno;
    }

    public String getCounterParty() {
        return counterParty;
    }

    public void setCounterParty(String counterParty) {
        this.counterParty = counterParty;
    }

    public static class Builder {

        private ShippingbilldataDTO instance = new ShippingbilldataDTO();;

        public Builder status(String status) {
            instance.setStatus(status);
            return this;
        }

        public Builder shipbillno(String shipbillno) {
            instance.setShipbillno(shipbillno);
            return this;
        }

        public Builder shipbilldate(java.time.LocalDateTime shipbilldate) {
            instance.setShipbilldate(shipbilldate);
            return this;
        }

        public Builder portcode(String portcode) {
            instance.setPortcode(portcode);
            return this;
        }

        public Builder formno(String formno) {
            instance.setFormno(formno);
            return this;
        }

        public Builder shippingbillamount(Long shippingbillamount) {
            instance.setShippingbillamount(shippingbillamount);
            return this;
        }

        public Builder shippingbillcurr(String shippingbillcurr) {
            instance.setShippingbillcurr(shippingbillcurr);
            return this;
        }

        public Builder utilizedAmt(Long utilizedAmt) {
            instance.setUtilizedAmt(utilizedAmt);
            return this;
        }

        public Builder unutilizedAmt(Long unutilizedAmt) {
            instance.setUnutilizedAmt(unutilizedAmt);
            return this;
        }

        public Builder billrefno(String billrefno) {
            instance.setBillrefno(billrefno);
            return this;
        }

        public Builder counterParty(String counterParty) {
            instance.setCounterParty(counterParty);
            return this;
        }

        public ShippingbilldataDTO build() {
            return instance;
        }
    }
}
