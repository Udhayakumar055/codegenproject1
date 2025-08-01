package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.FilmDao;
import com.bsit.codegeneration.record.Film;

public class FilmRepository {

    private final Jdbi jdbi;

    public FilmRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<Film> getAllFilms() {
        return jdbi.withExtension(FilmDao.class, filmdao -> filmdao.findAll());
    }

    public Optional<Film> getFilmById(java.time.LocalDateTime id) {
        return jdbi.withExtension(FilmDao.class, dao -> dao.findById(id));
    }

    public java.time.LocalDateTime createFilm(Film entity) {
        return jdbi.withExtension(FilmDao.class, dao -> dao.insert(entity));
    }

    public int updateFilm(Film entity) {
        return jdbi.withExtension(FilmDao.class, dao -> dao.update(entity));
    }

    public void deleteFilm(java.time.LocalDateTime id) {
        jdbi.useExtension(FilmDao.class, dao -> dao.delete(id));
    }
}
