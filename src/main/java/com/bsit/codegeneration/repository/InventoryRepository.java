package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.InventoryDao;
import com.bsit.codegeneration.record.Inventory;

public class InventoryRepository {

    private final Jdbi jdbi;

    public InventoryRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<Inventory> getAllInventorys() {
        return jdbi.withExtension(InventoryDao.class, inventorydao -> inventorydao.findAll());
    }

    public Optional<Inventory> getInventoryById(java.time.LocalDateTime id) {
        return jdbi.withExtension(InventoryDao.class, dao -> dao.findById(id));
    }

    public java.time.LocalDateTime createInventory(Inventory entity) {
        return jdbi.withExtension(InventoryDao.class, dao -> dao.insert(entity));
    }

    public int updateInventory(Inventory entity) {
        return jdbi.withExtension(InventoryDao.class, dao -> dao.update(entity));
    }

    public void deleteInventory(java.time.LocalDateTime id) {
        jdbi.useExtension(InventoryDao.class, dao -> dao.delete(id));
    }
}
