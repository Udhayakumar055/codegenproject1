package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.CityDao;
import com.bsit.codegeneration.record.City;

public class CityRepository {

    private final Jdbi jdbi;

    public CityRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<City> getAllCitys() {
        return jdbi.withExtension(CityDao.class, citydao -> citydao.findAll());
    }

    public Optional<City> getCityById(java.time.LocalDateTime id) {
        return jdbi.withExtension(CityDao.class, dao -> dao.findById(id));
    }

    public java.time.LocalDateTime createCity(City entity) {
        return jdbi.withExtension(CityDao.class, dao -> dao.insert(entity));
    }

    public int updateCity(City entity) {
        return jdbi.withExtension(CityDao.class, dao -> dao.update(entity));
    }

    public void deleteCity(java.time.LocalDateTime id) {
        jdbi.useExtension(CityDao.class, dao -> dao.delete(id));
    }
}
