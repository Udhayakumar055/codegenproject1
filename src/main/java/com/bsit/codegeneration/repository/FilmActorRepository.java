package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.FilmActorDao;
import com.bsit.codegeneration.record.FilmActor;

public class FilmActorRepository {

    private final Jdbi jdbi;

    public FilmActorRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<FilmActor> getAllFilmActors() {
        return jdbi.withExtension(FilmActorDao.class, filmactordao -> filmactordao.findAll());
    }

    public Optional<FilmActor> getFilmActorById(java.time.LocalDateTime id) {
        return jdbi.withExtension(FilmActorDao.class, dao -> dao.findById(id));
    }

    public java.time.LocalDateTime createFilmActor(FilmActor entity) {
        return jdbi.withExtension(FilmActorDao.class, dao -> dao.insert(entity));
    }

    public int updateFilmActor(FilmActor entity) {
        return jdbi.withExtension(FilmActorDao.class, dao -> dao.update(entity));
    }

    public void deleteFilmActor(java.time.LocalDateTime id) {
        jdbi.useExtension(FilmActorDao.class, dao -> dao.delete(id));
    }
}
