package com.bsit.codegeneration.dto;

public class GtpXchRatesDTO {

    private String bankAbbvName;

    private String isoCode;

    private String baseIsoCode;

    private String brchCode;

    private Long buyTtRate;

    private String euroInCurrency;

    private Long euroRate;

    private Long midTtRate;

    private Long patyVal;

    private Long sellTtRate;

    private String updateDate;

    private String startValueDate;

    private String endValueDate;

    public String getBankAbbvName() {
        return bankAbbvName;
    }

    public void setBankAbbvName(String bankAbbvName) {
        this.bankAbbvName = bankAbbvName;
    }

    public String getIsoCode() {
        return isoCode;
    }

    public void setIsoCode(String isoCode) {
        this.isoCode = isoCode;
    }

    public String getBaseIsoCode() {
        return baseIsoCode;
    }

    public void setBaseIsoCode(String baseIsoCode) {
        this.baseIsoCode = baseIsoCode;
    }

    public String getBrchCode() {
        return brchCode;
    }

    public void setBrchCode(String brchCode) {
        this.brchCode = brchCode;
    }

    public Long getBuyTtRate() {
        return buyTtRate;
    }

    public void setBuyTtRate(Long buyTtRate) {
        this.buyTtRate = buyTtRate;
    }

    public String getEuroInCurrency() {
        return euroInCurrency;
    }

    public void setEuroInCurrency(String euroInCurrency) {
        this.euroInCurrency = euroInCurrency;
    }

    public Long getEuroRate() {
        return euroRate;
    }

    public void setEuroRate(Long euroRate) {
        this.euroRate = euroRate;
    }

    public Long getMidTtRate() {
        return midTtRate;
    }

    public void setMidTtRate(Long midTtRate) {
        this.midTtRate = midTtRate;
    }

    public Long getPatyVal() {
        return patyVal;
    }

    public void setPatyVal(Long patyVal) {
        this.patyVal = patyVal;
    }

    public Long getSellTtRate() {
        return sellTtRate;
    }

    public void setSellTtRate(Long sellTtRate) {
        this.sellTtRate = sellTtRate;
    }

    public String getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(String updateDate) {
        this.updateDate = updateDate;
    }

    public String getStartValueDate() {
        return startValueDate;
    }

    public void setStartValueDate(String startValueDate) {
        this.startValueDate = startValueDate;
    }

    public String getEndValueDate() {
        return endValueDate;
    }

    public void setEndValueDate(String endValueDate) {
        this.endValueDate = endValueDate;
    }

    public static class Builder {

        private GtpXchRatesDTO instance = new GtpXchRatesDTO();;

        public Builder bankAbbvName(String bankAbbvName) {
            instance.setBankAbbvName(bankAbbvName);
            return this;
        }

        public Builder isoCode(String isoCode) {
            instance.setIsoCode(isoCode);
            return this;
        }

        public Builder baseIsoCode(String baseIsoCode) {
            instance.setBaseIsoCode(baseIsoCode);
            return this;
        }

        public Builder brchCode(String brchCode) {
            instance.setBrchCode(brchCode);
            return this;
        }

        public Builder buyTtRate(Long buyTtRate) {
            instance.setBuyTtRate(buyTtRate);
            return this;
        }

        public Builder euroInCurrency(String euroInCurrency) {
            instance.setEuroInCurrency(euroInCurrency);
            return this;
        }

        public Builder euroRate(Long euroRate) {
            instance.setEuroRate(euroRate);
            return this;
        }

        public Builder midTtRate(Long midTtRate) {
            instance.setMidTtRate(midTtRate);
            return this;
        }

        public Builder patyVal(Long patyVal) {
            instance.setPatyVal(patyVal);
            return this;
        }

        public Builder sellTtRate(Long sellTtRate) {
            instance.setSellTtRate(sellTtRate);
            return this;
        }

        public Builder updateDate(String updateDate) {
            instance.setUpdateDate(updateDate);
            return this;
        }

        public Builder startValueDate(String startValueDate) {
            instance.setStartValueDate(startValueDate);
            return this;
        }

        public Builder endValueDate(String endValueDate) {
            instance.setEndValueDate(endValueDate);
            return this;
        }

        public GtpXchRatesDTO build() {
            return instance;
        }
    }
}
