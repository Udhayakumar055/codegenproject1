package com.bsit.codegeneration.record;

public record Actor(String actorID, String firstName, String lastName, java.time.LocalDateTime lastUpdate) {

    public static class Builder {

        private String actorID;

        private String firstName;

        private String lastName;

        private java.time.LocalDateTime lastUpdate;

        public Builder actorID(String actorID) {
            this.actorID = actorID;
            return this;
        }

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        public Actor build() {
            return new Actor(actorID, firstName, lastName, lastUpdate);
        }
    }
}
