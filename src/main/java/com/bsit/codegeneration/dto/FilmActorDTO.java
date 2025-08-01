package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FilmActorDTO {

    private ActorDTO actor;

    private FilmDTO film;

    private java.time.LocalDateTime lastUpdate;

    public ActorDTO getActor() {
        return actor;
    }

    public void setActor(ActorDTO actor) {
        this.actor = actor;
    }

    public FilmDTO getFilm() {
        return film;
    }

    public void setFilm(FilmDTO film) {
        this.film = film;
    }

    public java.time.LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(java.time.LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public static class Builder {

        private FilmActorDTO instance = new FilmActorDTO();;

        public Builder actor(ActorDTO actor) {
            instance.setActor(actor);
            return this;
        }

        public Builder film(FilmDTO film) {
            instance.setFilm(film);
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            instance.setLastUpdate(lastUpdate);
            return this;
        }

        public FilmActorDTO build() {
            return instance;
        }
    }
}
