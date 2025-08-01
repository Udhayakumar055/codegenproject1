package com.bsit.codegeneration.dto;

import java.util.List;
import java.time.LocalDateTime;

public class CategoryDTO {

    private FilmCategoryDTO category;

    private String name;

    private java.time.LocalDateTime lastUpdate;

    private List<FilmCategoryDTO> filmCategoryList;

    public FilmCategoryDTO getCategory() {
        return category;
    }

    public void setCategory(FilmCategoryDTO category) {
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public java.time.LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(java.time.LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public List<FilmCategoryDTO> getFilmCategoryList() {
        return filmCategoryList;
    }

    public void setFilmCategoryList(List<FilmCategoryDTO> filmCategoryList) {
        this.filmCategoryList = filmCategoryList;
    }

    public static class Builder {

        private CategoryDTO instance = new CategoryDTO();;

        public Builder category(FilmCategoryDTO category) {
            instance.setCategory(category);
            return this;
        }

        public Builder name(String name) {
            instance.setName(name);
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            instance.setLastUpdate(lastUpdate);
            return this;
        }

        public Builder filmCategoryList(List<FilmCategoryDTO> filmCategoryList) {
            instance.setFilmCategoryList(filmCategoryList);
            return this;
        }

        public CategoryDTO build() {
            return instance;
        }
    }
}
