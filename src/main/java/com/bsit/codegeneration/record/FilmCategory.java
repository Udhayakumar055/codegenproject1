package com.bsit.codegeneration.record;

public record FilmCategory(String filmID, String categoryID, java.time.LocalDateTime lastUpdate) {

    public static class Builder {

        private String filmID;

        private String categoryID;

        private java.time.LocalDateTime lastUpdate;

        public Builder filmID(String filmID) {
            this.filmID = filmID;
            return this;
        }

        public Builder categoryID(String categoryID) {
            this.categoryID = categoryID;
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        public FilmCategory build() {
            return new FilmCategory(filmID, categoryID, lastUpdate);
        }
    }
}
