package com.bsit.codegeneration.dto;

import java.util.List;
import java.time.LocalDateTime;

public class FilmDTO {

    private LanguageDTO language;

    private LanguageDTO originalLanguage;

    private FilmActorDTO film;

    private String title;

    private String description;

    private String releaseYear;

    private String rentalDuration;

    private Long rentalRate;

    private String length;

    private Long replacementCost;

    private String rating;

    private String specialFeatures;

    private java.time.LocalDateTime lastUpdate;

    private List<FilmActorDTO> filmActorList;

    private List<FilmCategoryDTO> filmCategoryList;

    private List<InventoryDTO> inventoryList;

    public LanguageDTO getLanguage() {
        return language;
    }

    public void setLanguage(LanguageDTO language) {
        this.language = language;
    }

    public LanguageDTO getOriginalLanguage() {
        return originalLanguage;
    }

    public void setOriginalLanguage(LanguageDTO originalLanguage) {
        this.originalLanguage = originalLanguage;
    }

    public FilmActorDTO getFilm() {
        return film;
    }

    public void setFilm(FilmActorDTO film) {
        this.film = film;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(String releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getRentalDuration() {
        return rentalDuration;
    }

    public void setRentalDuration(String rentalDuration) {
        this.rentalDuration = rentalDuration;
    }

    public Long getRentalRate() {
        return rentalRate;
    }

    public void setRentalRate(Long rentalRate) {
        this.rentalRate = rentalRate;
    }

    public String getLength() {
        return length;
    }

    public void setLength(String length) {
        this.length = length;
    }

    public Long getReplacementCost() {
        return replacementCost;
    }

    public void setReplacementCost(Long replacementCost) {
        this.replacementCost = replacementCost;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getSpecialFeatures() {
        return specialFeatures;
    }

    public void setSpecialFeatures(String specialFeatures) {
        this.specialFeatures = specialFeatures;
    }

    public java.time.LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(java.time.LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public List<FilmActorDTO> getFilmActorList() {
        return filmActorList;
    }

    public void setFilmActorList(List<FilmActorDTO> filmActorList) {
        this.filmActorList = filmActorList;
    }

    public List<FilmCategoryDTO> getFilmCategoryList() {
        return filmCategoryList;
    }

    public void setFilmCategoryList(List<FilmCategoryDTO> filmCategoryList) {
        this.filmCategoryList = filmCategoryList;
    }

    public List<InventoryDTO> getInventoryList() {
        return inventoryList;
    }

    public void setInventoryList(List<InventoryDTO> inventoryList) {
        this.inventoryList = inventoryList;
    }

    public static class Builder {

        private FilmDTO instance = new FilmDTO();;

        public Builder language(LanguageDTO language) {
            instance.setLanguage(language);
            return this;
        }

        public Builder originalLanguage(LanguageDTO originalLanguage) {
            instance.setOriginalLanguage(originalLanguage);
            return this;
        }

        public Builder film(FilmActorDTO film) {
            instance.setFilm(film);
            return this;
        }

        public Builder title(String title) {
            instance.setTitle(title);
            return this;
        }

        public Builder description(String description) {
            instance.setDescription(description);
            return this;
        }

        public Builder releaseYear(String releaseYear) {
            instance.setReleaseYear(releaseYear);
            return this;
        }

        public Builder rentalDuration(String rentalDuration) {
            instance.setRentalDuration(rentalDuration);
            return this;
        }

        public Builder rentalRate(Long rentalRate) {
            instance.setRentalRate(rentalRate);
            return this;
        }

        public Builder length(String length) {
            instance.setLength(length);
            return this;
        }

        public Builder replacementCost(Long replacementCost) {
            instance.setReplacementCost(replacementCost);
            return this;
        }

        public Builder rating(String rating) {
            instance.setRating(rating);
            return this;
        }

        public Builder specialFeatures(String specialFeatures) {
            instance.setSpecialFeatures(specialFeatures);
            return this;
        }

        public Builder lastUpdate(java.time.LocalDateTime lastUpdate) {
            instance.setLastUpdate(lastUpdate);
            return this;
        }

        public Builder filmActorList(List<FilmActorDTO> filmActorList) {
            instance.setFilmActorList(filmActorList);
            return this;
        }

        public Builder filmCategoryList(List<FilmCategoryDTO> filmCategoryList) {
            instance.setFilmCategoryList(filmCategoryList);
            return this;
        }

        public Builder inventoryList(List<InventoryDTO> inventoryList) {
            instance.setInventoryList(inventoryList);
            return this;
        }

        public FilmDTO build() {
            return instance;
        }
    }
}
