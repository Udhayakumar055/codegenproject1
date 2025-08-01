package com.bsit.codegeneration.record;

public record Language(String languageID, String name, java.time.LocalDateTime lastUpdate) {

    public static class Builder {

        private String languageID;

        private String name;

        private java.time.LocalDateTime lastUpdate;

        public Builder languageID(String languageID) {
            this.languageID = languageID;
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

        public Language build() {
            return new Language(languageID, name, lastUpdate);
        }
    }
}
