package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class FilmCategoryDTO {

    private CategoryDTO category;

    private FilmDTO film;

    private java.time.LocalDateTime lastUpdate;

    public CategoryDTO getCategory() {
        return category;
    }

    public void setCategory(CategoryDTO category) {
        this.category = category;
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

        private FilmCategoryDTO instance = new FilmCategoryDTO();;

        public Builder category(CategoryDTO category) {
            instance.setCategory(category);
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

        public FilmCategoryDTO build() {
            return instance;
        }
    }
}
