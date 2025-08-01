package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.StaffDao;
import com.bsit.codegeneration.record.Staff;

public class StaffRepository {

    private final Jdbi jdbi;

    public StaffRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<Staff> getAllStaffs() {
        return jdbi.withExtension(StaffDao.class, staffdao -> staffdao.findAll());
    }

    public Optional<Staff> getStaffById(String id) {
        return jdbi.withExtension(StaffDao.class, dao -> dao.findById(id));
    }

    public String createStaff(Staff entity) {
        return jdbi.withExtension(StaffDao.class, dao -> dao.insert(entity));
    }

    public int updateStaff(Staff entity) {
        return jdbi.withExtension(StaffDao.class, dao -> dao.update(entity));
    }

    public void deleteStaff(String id) {
        jdbi.useExtension(StaffDao.class, dao -> dao.delete(id));
    }
}
