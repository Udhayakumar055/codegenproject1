package com.bsit.codegeneration.dto;

public class FxRateTdDTO {

    private String intTblCode;

    private String crncyCode;

    private String intSlabSrlNum;

    private Long maxPeriodRunMths;

    private Long maxPeriodRunDays;

    private Long beginSlabAmount;

    private Long maxSlabAmount;

    private Long nrmlIntPcnt;

    public String getIntTblCode() {
        return intTblCode;
    }

    public void setIntTblCode(String intTblCode) {
        this.intTblCode = intTblCode;
    }

    public String getCrncyCode() {
        return crncyCode;
    }

    public void setCrncyCode(String crncyCode) {
        this.crncyCode = crncyCode;
    }

    public String getIntSlabSrlNum() {
        return intSlabSrlNum;
    }

    public void setIntSlabSrlNum(String intSlabSrlNum) {
        this.intSlabSrlNum = intSlabSrlNum;
    }

    public Long getMaxPeriodRunMths() {
        return maxPeriodRunMths;
    }

    public void setMaxPeriodRunMths(Long maxPeriodRunMths) {
        this.maxPeriodRunMths = maxPeriodRunMths;
    }

    public Long getMaxPeriodRunDays() {
        return maxPeriodRunDays;
    }

    public void setMaxPeriodRunDays(Long maxPeriodRunDays) {
        this.maxPeriodRunDays = maxPeriodRunDays;
    }

    public Long getBeginSlabAmount() {
        return beginSlabAmount;
    }

    public void setBeginSlabAmount(Long beginSlabAmount) {
        this.beginSlabAmount = beginSlabAmount;
    }

    public Long getMaxSlabAmount() {
        return maxSlabAmount;
    }

    public void setMaxSlabAmount(Long maxSlabAmount) {
        this.maxSlabAmount = maxSlabAmount;
    }

    public Long getNrmlIntPcnt() {
        return nrmlIntPcnt;
    }

    public void setNrmlIntPcnt(Long nrmlIntPcnt) {
        this.nrmlIntPcnt = nrmlIntPcnt;
    }

    public static class Builder {

        private FxRateTdDTO instance = new FxRateTdDTO();;

        public Builder intTblCode(String intTblCode) {
            instance.setIntTblCode(intTblCode);
            return this;
        }

        public Builder crncyCode(String crncyCode) {
            instance.setCrncyCode(crncyCode);
            return this;
        }

        public Builder intSlabSrlNum(String intSlabSrlNum) {
            instance.setIntSlabSrlNum(intSlabSrlNum);
            return this;
        }

        public Builder maxPeriodRunMths(Long maxPeriodRunMths) {
            instance.setMaxPeriodRunMths(maxPeriodRunMths);
            return this;
        }

        public Builder maxPeriodRunDays(Long maxPeriodRunDays) {
            instance.setMaxPeriodRunDays(maxPeriodRunDays);
            return this;
        }

        public Builder beginSlabAmount(Long beginSlabAmount) {
            instance.setBeginSlabAmount(beginSlabAmount);
            return this;
        }

        public Builder maxSlabAmount(Long maxSlabAmount) {
            instance.setMaxSlabAmount(maxSlabAmount);
            return this;
        }

        public Builder nrmlIntPcnt(Long nrmlIntPcnt) {
            instance.setNrmlIntPcnt(nrmlIntPcnt);
            return this;
        }

        public FxRateTdDTO build() {
            return instance;
        }
    }
}
