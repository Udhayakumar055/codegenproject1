package com.bsit.codegeneration.record;

public record Film(String filmID, String title, String description, String releaseYear, String languageID, String originalLanguageID, String rentalDuration, Long rentalRate, String length, Long replacementCost, String rating, String specialFeatures, java.time.LocalDateTime lastUpdate) {

    public static class Builder {

        private String filmID;

        private String title;

        private String description;

        private String releaseYear;

        private String languageID;

        private String originalLanguageID;

        private String rentalDuration;

        private Long rentalRate;

        private String length;

        private Long replacementCost;

        private String rating;

        private String specialFeatures;

        private java.time.LocalDateTime lastUpdate;

        public Builder filmID(String filmID) {
            this.filmID = filmID;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder releaseYear(String releaseYear) {
            this.releaseYear = releaseYear;
            return this;
        }

        public Builder languageID(String languageID) {
            this.languageID = languageID;
            return this;
        }

        public Builder originalLanguageID(String originalLanguageID) {
            this.originalLanguageID = originalLanguageID;
            return this;
        }

        public Builder rentalDuration(String rentalDuration) {
            this.rentalDuration = rentalDuration;
            return this;
        }

        public Builder rentalRate(Long rentalRate) {
            this.rentalRate = rentalRate;
            return this;
        }

        public Builder length(String length) {
            this.length = length;
            return this;
        }

        public Builder replacementCost(Long replacementCost) {
            this.replacementCost = replacementCost;
            return this;
        }

        public Builder rating(String rating) {
            this.rating = rating;
            return this;
        }

        public Builder specialFeatures(String specialFeatures) {
            this.specialFeatures = specialFeatures;
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        public Film build() {
            return new Film(filmID, title, description, releaseYear, languageID, originalLanguageID, rentalDuration, rentalRate, length, replacementCost, rating, specialFeatures, lastUpdate);
        }
    }
}
