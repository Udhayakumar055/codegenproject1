package com.bsit.codegeneration.record;

public record FilmActor(String actorID, String filmID, java.time.LocalDateTime lastUpdate) {

    public static class Builder {

        private String actorID;

        private String filmID;

        private java.time.LocalDateTime lastUpdate;

        public Builder actorID(String actorID) {
            this.actorID = actorID;
            return this;
        }

        public Builder filmID(String filmID) {
            this.filmID = filmID;
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        public FilmActor build() {
            return new FilmActor(actorID, filmID, lastUpdate);
        }
    }
}
