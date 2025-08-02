package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FgMbiSbDTO {

    private String billID;

    private String invoiceID;

    private String shippingBillStatus;

    private String billNo;

    private String formno;

    private java.time.LocalDateTime shipbilldate;

    private java.time.LocalDateTime leodate;

    private String adcode;

    private String portcode;

    private String exportAgency;

    private String expType;

    private String ieCode;

    private String adBillNumber;

    private String invoiceStatus;

    private String invNo;

    private java.time.LocalDateTime invDate;

    private Long invSlNo;

    private String fobcurrcode;

    private String frieghtcurrcode;

    private String inscurrcode;

    private Long fobAmt;

    private Long utilFobAmt;

    private Long frieghtAmt;

    private Long utilFrieghtAmt;

    private Long insAmt;

    private Long utilInsAmt;

    private java.time.LocalDateTime leoDate;

    public String getBillID() {
        return billID;
    }

    public void setBillID(String billID) {
        this.billID = billID;
    }

    public String getInvoiceID() {
        return invoiceID;
    }

    public void setInvoiceID(String invoiceID) {
        this.invoiceID = invoiceID;
    }

    public String getShippingBillStatus() {
        return shippingBillStatus;
    }

    public void setShippingBillStatus(String shippingBillStatus) {
        this.shippingBillStatus = shippingBillStatus;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getFormno() {
        return formno;
    }

    public void setFormno(String formno) {
        this.formno = formno;
    }

    public java.time.LocalDateTime getShipbilldate() {
        return shipbilldate;
    }

    public void setShipbilldate(java.time.LocalDateTime shipbilldate) {
        this.shipbilldate = shipbilldate;
    }

    public java.time.LocalDateTime getLeodate() {
        return leodate;
    }

    public void setLeodate(java.time.LocalDateTime leodate) {
        this.leodate = leodate;
    }

    public String getAdcode() {
        return adcode;
    }

    public void setAdcode(String adcode) {
        this.adcode = adcode;
    }

    public String getPortcode() {
        return portcode;
    }

    public void setPortcode(String portcode) {
        this.portcode = portcode;
    }

    public String getExportAgency() {
        return exportAgency;
    }

    public void setExportAgency(String exportAgency) {
        this.exportAgency = exportAgency;
    }

    public String getExpType() {
        return expType;
    }

    public void setExpType(String expType) {
        this.expType = expType;
    }

    public String getIeCode() {
        return ieCode;
    }

    public void setIeCode(String ieCode) {
        this.ieCode = ieCode;
    }

    public String getAdBillNumber() {
        return adBillNumber;
    }

    public void setAdBillNumber(String adBillNumber) {
        this.adBillNumber = adBillNumber;
    }

    public String getInvoiceStatus() {
        return invoiceStatus;
    }

    public void setInvoiceStatus(String invoiceStatus) {
        this.invoiceStatus = invoiceStatus;
    }

    public String getInvNo() {
        return invNo;
    }

    public void setInvNo(String invNo) {
        this.invNo = invNo;
    }

    public java.time.LocalDateTime getInvDate() {
        return invDate;
    }

    public void setInvDate(java.time.LocalDateTime invDate) {
        this.invDate = invDate;
    }

    public Long getInvSlNo() {
        return invSlNo;
    }

    public void setInvSlNo(Long invSlNo) {
        this.invSlNo = invSlNo;
    }

    public String getFobcurrcode() {
        return fobcurrcode;
    }

    public void setFobcurrcode(String fobcurrcode) {
        this.fobcurrcode = fobcurrcode;
    }

    public String getFrieghtcurrcode() {
        return frieghtcurrcode;
    }

    public void setFrieghtcurrcode(String frieghtcurrcode) {
        this.frieghtcurrcode = frieghtcurrcode;
    }

    public String getInscurrcode() {
        return inscurrcode;
    }

    public void setInscurrcode(String inscurrcode) {
        this.inscurrcode = inscurrcode;
    }

    public Long getFobAmt() {
        return fobAmt;
    }

    public void setFobAmt(Long fobAmt) {
        this.fobAmt = fobAmt;
    }

    public Long getUtilFobAmt() {
        return utilFobAmt;
    }

    public void setUtilFobAmt(Long utilFobAmt) {
        this.utilFobAmt = utilFobAmt;
    }

    public Long getFrieghtAmt() {
        return frieghtAmt;
    }

    public void setFrieghtAmt(Long frieghtAmt) {
        this.frieghtAmt = frieghtAmt;
    }

    public Long getUtilFrieghtAmt() {
        return utilFrieghtAmt;
    }

    public void setUtilFrieghtAmt(Long utilFrieghtAmt) {
        this.utilFrieghtAmt = utilFrieghtAmt;
    }

    public Long getInsAmt() {
        return insAmt;
    }

    public void setInsAmt(Long insAmt) {
        this.insAmt = insAmt;
    }

    public Long getUtilInsAmt() {
        return utilInsAmt;
    }

    public void setUtilInsAmt(Long utilInsAmt) {
        this.utilInsAmt = utilInsAmt;
    }

    public java.time.LocalDateTime getLeoDate() {
        return leoDate;
    }

    public void setLeoDate(java.time.LocalDateTime leoDate) {
        this.leoDate = leoDate;
    }

    public static class Builder {

        private FgMbiSbDTO instance = new FgMbiSbDTO();;

        public Builder billID(String billID) {
            instance.setBillID(billID);
            return this;
        }

        public Builder invoiceID(String invoiceID) {
            instance.setInvoiceID(invoiceID);
            return this;
        }

        public Builder shippingBillStatus(String shippingBillStatus) {
            instance.setShippingBillStatus(shippingBillStatus);
            return this;
        }

        public Builder billNo(String billNo) {
            instance.setBillNo(billNo);
            return this;
        }

        public Builder formno(String formno) {
            instance.setFormno(formno);
            return this;
        }

        public Builder shipbilldate(java.time.LocalDateTime shipbilldate) {
            instance.setShipbilldate(shipbilldate);
            return this;
        }

        public Builder leodate(java.time.LocalDateTime leodate) {
            instance.setLeodate(leodate);
            return this;
        }

        public Builder adcode(String adcode) {
            instance.setAdcode(adcode);
            return this;
        }

        public Builder portcode(String portcode) {
            instance.setPortcode(portcode);
            return this;
        }

        public Builder exportAgency(String exportAgency) {
            instance.setExportAgency(exportAgency);
            return this;
        }

        public Builder expType(String expType) {
            instance.setExpType(expType);
            return this;
        }

        public Builder ieCode(String ieCode) {
            instance.setIeCode(ieCode);
            return this;
        }

        public Builder adBillNumber(String adBillNumber) {
            instance.setAdBillNumber(adBillNumber);
            return this;
        }

        public Builder invoiceStatus(String invoiceStatus) {
            instance.setInvoiceStatus(invoiceStatus);
            return this;
        }

        public Builder invNo(String invNo) {
            instance.setInvNo(invNo);
            return this;
        }

        public Builder invDate(java.time.LocalDateTime invDate) {
            instance.setInvDate(invDate);
            return this;
        }

        public Builder invSlNo(Long invSlNo) {
            instance.setInvSlNo(invSlNo);
            return this;
        }

        public Builder fobcurrcode(String fobcurrcode) {
            instance.setFobcurrcode(fobcurrcode);
            return this;
        }

        public Builder frieghtcurrcode(String frieghtcurrcode) {
            instance.setFrieghtcurrcode(frieghtcurrcode);
            return this;
        }

        public Builder inscurrcode(String inscurrcode) {
            instance.setInscurrcode(inscurrcode);
            return this;
        }

        public Builder fobAmt(Long fobAmt) {
            instance.setFobAmt(fobAmt);
            return this;
        }

        public Builder utilFobAmt(Long utilFobAmt) {
            instance.setUtilFobAmt(utilFobAmt);
            return this;
        }

        public Builder frieghtAmt(Long frieghtAmt) {
            instance.setFrieghtAmt(frieghtAmt);
            return this;
        }

        public Builder utilFrieghtAmt(Long utilFrieghtAmt) {
            instance.setUtilFrieghtAmt(utilFrieghtAmt);
            return this;
        }

        public Builder insAmt(Long insAmt) {
            instance.setInsAmt(insAmt);
            return this;
        }

        public Builder utilInsAmt(Long utilInsAmt) {
            instance.setUtilInsAmt(utilInsAmt);
            return this;
        }

        public Builder leoDate(java.time.LocalDateTime leoDate) {
            instance.setLeoDate(leoDate);
            return this;
        }

        public FgMbiSbDTO build() {
            return instance;
        }
    }
}
