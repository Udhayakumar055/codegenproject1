package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.StoreDao;
import com.bsit.codegeneration.record.Store;

public class StoreRepository {

    private final Jdbi jdbi;

    public StoreRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<Store> getAllStores() {
        return jdbi.withExtension(StoreDao.class, storedao -> storedao.findAll());
    }

    public Optional<Store> getStoreById(java.time.LocalDateTime id) {
        return jdbi.withExtension(StoreDao.class, dao -> dao.findById(id));
    }

    public java.time.LocalDateTime createStore(Store entity) {
        return jdbi.withExtension(StoreDao.class, dao -> dao.insert(entity));
    }

    public int updateStore(Store entity) {
        return jdbi.withExtension(StoreDao.class, dao -> dao.update(entity));
    }

    public void deleteStore(java.time.LocalDateTime id) {
        jdbi.useExtension(StoreDao.class, dao -> dao.delete(id));
    }
}
