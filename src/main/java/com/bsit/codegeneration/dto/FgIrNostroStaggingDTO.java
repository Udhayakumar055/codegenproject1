package com.bsit.codegeneration.dto;

public class FgIrNostroStaggingDTO {

    private String ID;

    private String nostroNumber;

    private String nostroXml;

    private String insertedOn;

    private String status;

    private String node;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getNostroNumber() {
        return nostroNumber;
    }

    public void setNostroNumber(String nostroNumber) {
        this.nostroNumber = nostroNumber;
    }

    public String getNostroXml() {
        return nostroXml;
    }

    public void setNostroXml(String nostroXml) {
        this.nostroXml = nostroXml;
    }

    public String getInsertedOn() {
        return insertedOn;
    }

    public void setInsertedOn(String insertedOn) {
        this.insertedOn = insertedOn;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNode() {
        return node;
    }

    public void setNode(String node) {
        this.node = node;
    }

    public static class Builder {

        private FgIrNostroStaggingDTO instance = new FgIrNostroStaggingDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder nostroNumber(String nostroNumber) {
            instance.setNostroNumber(nostroNumber);
            return this;
        }

        public Builder nostroXml(String nostroXml) {
            instance.setNostroXml(nostroXml);
            return this;
        }

        public Builder insertedOn(String insertedOn) {
            instance.setInsertedOn(insertedOn);
            return this;
        }

        public Builder status(String status) {
            instance.setStatus(status);
            return this;
        }

        public Builder node(String node) {
            instance.setNode(node);
            return this;
        }

        public FgIrNostroStaggingDTO build() {
            return instance;
        }
    }
}
