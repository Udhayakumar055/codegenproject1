package com.bsit.codegeneration.record;

public record Category(String categoryID, String name, java.time.LocalDateTime lastUpdate) {

    public static class Builder {

        private String categoryID;

        private String name;

        private java.time.LocalDateTime lastUpdate;

        public Builder categoryID(String categoryID) {
            this.categoryID = categoryID;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        public Category build() {
            return new Category(categoryID, name, lastUpdate);
        }
    }
}
