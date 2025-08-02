package com.bsit.codegeneration.dto;

public class QrtzLocksDTO {

    private String schedName;

    private String lockName;

    public String getSchedName() {
        return schedName;
    }

    public void setSchedName(String schedName) {
        this.schedName = schedName;
    }

    public String getLockName() {
        return lockName;
    }

    public void setLockName(String lockName) {
        this.lockName = lockName;
    }

    public static class Builder {

        private QrtzLocksDTO instance = new QrtzLocksDTO();;

        public Builder schedName(String schedName) {
            instance.setSchedName(schedName);
            return this;
        }

        public Builder lockName(String lockName) {
            instance.setLockName(lockName);
            return this;
        }

        public QrtzLocksDTO build() {
            return instance;
        }
    }
}
