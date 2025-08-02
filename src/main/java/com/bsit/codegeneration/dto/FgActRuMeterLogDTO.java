package com.bsit.codegeneration.dto;

public class FgActRuMeterLogDTO {

    private String ID_;

    private String name_;

    private String reporter_;

    private Long value_;

    private String timestamp_;

    private Long milliseconds_;

    public String getID_() {
        return ID_;
    }

    public void setID_(String ID_) {
        this.ID_ = ID_;
    }

    public String getName_() {
        return name_;
    }

    public void setName_(String name_) {
        this.name_ = name_;
    }

    public String getReporter_() {
        return reporter_;
    }

    public void setReporter_(String reporter_) {
        this.reporter_ = reporter_;
    }

    public Long getValue_() {
        return value_;
    }

    public void setValue_(Long value_) {
        this.value_ = value_;
    }

    public String getTimestamp_() {
        return timestamp_;
    }

    public void setTimestamp_(String timestamp_) {
        this.timestamp_ = timestamp_;
    }

    public Long getMilliseconds_() {
        return milliseconds_;
    }

    public void setMilliseconds_(Long milliseconds_) {
        this.milliseconds_ = milliseconds_;
    }

    public static class Builder {

        private FgActRuMeterLogDTO instance = new FgActRuMeterLogDTO();;

        public Builder ID_(String ID_) {
            instance.setID_(ID_);
            return this;
        }

        public Builder name_(String name_) {
            instance.setName_(name_);
            return this;
        }

        public Builder reporter_(String reporter_) {
            instance.setReporter_(reporter_);
            return this;
        }

        public Builder value_(Long value_) {
            instance.setValue_(value_);
            return this;
        }

        public Builder timestamp_(String timestamp_) {
            instance.setTimestamp_(timestamp_);
            return this;
        }

        public Builder milliseconds_(Long milliseconds_) {
            instance.setMilliseconds_(milliseconds_);
            return this;
        }

        public FgActRuMeterLogDTO build() {
            return instance;
        }
    }
}
