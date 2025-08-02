package com.bsit.codegeneration.dto;

public class JobLogDTO {

    private String logTime;

    private String message;

    public String getLogTime() {
        return logTime;
    }

    public void setLogTime(String logTime) {
        this.logTime = logTime;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public static class Builder {

        private JobLogDTO instance = new JobLogDTO();;

        public Builder logTime(String logTime) {
            instance.setLogTime(logTime);
            return this;
        }

        public Builder message(String message) {
            instance.setMessage(message);
            return this;
        }

        public JobLogDTO build() {
            return instance;
        }
    }
}
