package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.RentalDao;
import com.bsit.codegeneration.record.Rental;

public class RentalRepository {

    private final Jdbi jdbi;

    public RentalRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<Rental> getAllRentals() {
        return jdbi.withExtension(RentalDao.class, rentaldao -> rentaldao.findAll());
    }

    public Optional<Rental> getRentalById(java.time.LocalDateTime id) {
        return jdbi.withExtension(RentalDao.class, dao -> dao.findById(id));
    }

    public java.time.LocalDateTime createRental(Rental entity) {
        return jdbi.withExtension(RentalDao.class, dao -> dao.insert(entity));
    }

    public int updateRental(Rental entity) {
        return jdbi.withExtension(RentalDao.class, dao -> dao.update(entity));
    }

    public void deleteRental(java.time.LocalDateTime id) {
        jdbi.useExtension(RentalDao.class, dao -> dao.delete(id));
    }
}
