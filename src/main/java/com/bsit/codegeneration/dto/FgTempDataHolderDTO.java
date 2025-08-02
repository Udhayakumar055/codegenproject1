package com.bsit.codegeneration.dto;

public class FgTempDataHolderDTO {

    private String referenceID;

    private String tableName;

    public String getReferenceID() {
        return referenceID;
    }

    public void setReferenceID(String referenceID) {
        this.referenceID = referenceID;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public static class Builder {

        private FgTempDataHolderDTO instance = new FgTempDataHolderDTO();;

        public Builder referenceID(String referenceID) {
            instance.setReferenceID(referenceID);
            return this;
        }

        public Builder tableName(String tableName) {
            instance.setTableName(tableName);
            return this;
        }

        public FgTempDataHolderDTO build() {
            return instance;
        }
    }
}
