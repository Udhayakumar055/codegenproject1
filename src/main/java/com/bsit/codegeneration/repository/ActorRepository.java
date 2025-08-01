package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.ActorDao;
import com.bsit.codegeneration.record.Actor;

public class ActorRepository {

    private final Jdbi jdbi;

    public ActorRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<Actor> getAllActors() {
        return jdbi.withExtension(ActorDao.class, actordao -> actordao.findAll());
    }

    public Optional<Actor> getActorById(java.time.LocalDateTime id) {
        return jdbi.withExtension(ActorDao.class, dao -> dao.findById(id));
    }

    public java.time.LocalDateTime createActor(Actor entity) {
        return jdbi.withExtension(ActorDao.class, dao -> dao.insert(entity));
    }

    public int updateActor(Actor entity) {
        return jdbi.withExtension(ActorDao.class, dao -> dao.update(entity));
    }

    public void deleteActor(java.time.LocalDateTime id) {
        jdbi.useExtension(ActorDao.class, dao -> dao.delete(id));
    }
}
