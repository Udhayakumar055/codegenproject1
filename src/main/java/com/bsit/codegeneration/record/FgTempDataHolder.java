package com.bsit.codegeneration.record;

import java.util.List;

public record FgTempDataHolder(String referenceID, String tableName) {

    public static class Builder {

        private String referenceID;

        private String tableName;

        public Builder referenceID(String referenceID) {
            this.referenceID = referenceID;
            return this;
        }

        public Builder tableName(String tableName) {
            this.tableName = tableName;
            return this;
        }

        public FgTempDataHolder build() {
            return new FgTempDataHolder(referenceID, tableName);
        }
    }
}
