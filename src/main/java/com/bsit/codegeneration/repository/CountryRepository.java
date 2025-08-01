package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.CountryDao;
import com.bsit.codegeneration.record.Country;

public class CountryRepository {

    private final Jdbi jdbi;

    public CountryRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<Country> getAllCountrys() {
        return jdbi.withExtension(CountryDao.class, countrydao -> countrydao.findAll());
    }

    public Optional<Country> getCountryById(java.time.LocalDateTime id) {
        return jdbi.withExtension(CountryDao.class, dao -> dao.findById(id));
    }

    public java.time.LocalDateTime createCountry(Country entity) {
        return jdbi.withExtension(CountryDao.class, dao -> dao.insert(entity));
    }

    public int updateCountry(Country entity) {
        return jdbi.withExtension(CountryDao.class, dao -> dao.update(entity));
    }

    public void deleteCountry(java.time.LocalDateTime id) {
        jdbi.useExtension(CountryDao.class, dao -> dao.delete(id));
    }
}
