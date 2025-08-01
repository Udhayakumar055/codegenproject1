package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.FilmCategoryDao;
import com.bsit.codegeneration.record.FilmCategory;

public class FilmCategoryRepository {

    private final Jdbi jdbi;

    public FilmCategoryRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<FilmCategory> getAllFilmCategorys() {
        return jdbi.withExtension(FilmCategoryDao.class, filmcategorydao -> filmcategorydao.findAll());
    }

    public Optional<FilmCategory> getFilmCategoryById(java.time.LocalDateTime id) {
        return jdbi.withExtension(FilmCategoryDao.class, dao -> dao.findById(id));
    }

    public java.time.LocalDateTime createFilmCategory(FilmCategory entity) {
        return jdbi.withExtension(FilmCategoryDao.class, dao -> dao.insert(entity));
    }

    public int updateFilmCategory(FilmCategory entity) {
        return jdbi.withExtension(FilmCategoryDao.class, dao -> dao.update(entity));
    }

    public void deleteFilmCategory(java.time.LocalDateTime id) {
        jdbi.useExtension(FilmCategoryDao.class, dao -> dao.delete(id));
    }
}
