package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.AddressDao;
import com.bsit.codegeneration.record.Address;

public class AddressRepository {

    private final Jdbi jdbi;

    public AddressRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<Address> getAllAddresss() {
        return jdbi.withExtension(AddressDao.class, addressdao -> addressdao.findAll());
    }

    public Optional<Address> getAddressById(java.time.LocalDateTime id) {
        return jdbi.withExtension(AddressDao.class, dao -> dao.findById(id));
    }

    public java.time.LocalDateTime createAddress(Address entity) {
        return jdbi.withExtension(AddressDao.class, dao -> dao.insert(entity));
    }

    public int updateAddress(Address entity) {
        return jdbi.withExtension(AddressDao.class, dao -> dao.update(entity));
    }

    public void deleteAddress(java.time.LocalDateTime id) {
        jdbi.useExtension(AddressDao.class, dao -> dao.delete(id));
    }
}
