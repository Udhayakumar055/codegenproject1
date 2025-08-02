package com.bsit.codegeneration.dto;

public class FgActGePropertyDTO {

    private String name_;

    private String value_;

    private Long rev_;

    public String getName_() {
        return name_;
    }

    public void setName_(String name_) {
        this.name_ = name_;
    }

    public String getValue_() {
        return value_;
    }

    public void setValue_(String value_) {
        this.value_ = value_;
    }

    public Long getRev_() {
        return rev_;
    }

    public void setRev_(Long rev_) {
        this.rev_ = rev_;
    }

    public static class Builder {

        private FgActGePropertyDTO instance = new FgActGePropertyDTO();;

        public Builder name_(String name_) {
            instance.setName_(name_);
            return this;
        }

        public Builder value_(String value_) {
            instance.setValue_(value_);
            return this;
        }

        public Builder rev_(Long rev_) {
            instance.setRev_(rev_);
            return this;
        }

        public FgActGePropertyDTO build() {
            return instance;
        }
    }
}
