package com.bsit.codegeneration.dto;

public class FgTdTenureDTO {

    private String tenure;

    private String interestRates;

    private String recommended;

    private String interest;

    private String days;

    public String getTenure() {
        return tenure;
    }

    public void setTenure(String tenure) {
        this.tenure = tenure;
    }

    public String getInterestRates() {
        return interestRates;
    }

    public void setInterestRates(String interestRates) {
        this.interestRates = interestRates;
    }

    public String getRecommended() {
        return recommended;
    }

    public void setRecommended(String recommended) {
        this.recommended = recommended;
    }

    public String getInterest() {
        return interest;
    }

    public void setInterest(String interest) {
        this.interest = interest;
    }

    public String getDays() {
        return days;
    }

    public void setDays(String days) {
        this.days = days;
    }

    public static class Builder {

        private FgTdTenureDTO instance = new FgTdTenureDTO();;

        public Builder tenure(String tenure) {
            instance.setTenure(tenure);
            return this;
        }

        public Builder interestRates(String interestRates) {
            instance.setInterestRates(interestRates);
            return this;
        }

        public Builder recommended(String recommended) {
            instance.setRecommended(recommended);
            return this;
        }

        public Builder interest(String interest) {
            instance.setInterest(interest);
            return this;
        }

        public Builder days(String days) {
            instance.setDays(days);
            return this;
        }

        public FgTdTenureDTO build() {
            return instance;
        }
    }
}
