package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.CustomerDao;
import com.bsit.codegeneration.record.Customer;

public class CustomerRepository {

    private final Jdbi jdbi;

    public CustomerRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<Customer> getAllCustomers() {
        return jdbi.withExtension(CustomerDao.class, customerdao -> customerdao.findAll());
    }

    public Optional<Customer> getCustomerById(java.time.LocalDateTime id) {
        return jdbi.withExtension(CustomerDao.class, dao -> dao.findById(id));
    }

    public java.time.LocalDateTime createCustomer(Customer entity) {
        return jdbi.withExtension(CustomerDao.class, dao -> dao.insert(entity));
    }

    public int updateCustomer(Customer entity) {
        return jdbi.withExtension(CustomerDao.class, dao -> dao.update(entity));
    }

    public void deleteCustomer(java.time.LocalDateTime id) {
        jdbi.useExtension(CustomerDao.class, dao -> dao.delete(id));
    }
}
