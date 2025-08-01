package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.CategoryDao;
import com.bsit.codegeneration.record.Category;

public class CategoryRepository {

    private final Jdbi jdbi;

    public CategoryRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<Category> getAllCategorys() {
        return jdbi.withExtension(CategoryDao.class, categorydao -> categorydao.findAll());
    }

    public Optional<Category> getCategoryById(java.time.LocalDateTime id) {
        return jdbi.withExtension(CategoryDao.class, dao -> dao.findById(id));
    }

    public java.time.LocalDateTime createCategory(Category entity) {
        return jdbi.withExtension(CategoryDao.class, dao -> dao.insert(entity));
    }

    public int updateCategory(Category entity) {
        return jdbi.withExtension(CategoryDao.class, dao -> dao.update(entity));
    }

    public void deleteCategory(java.time.LocalDateTime id) {
        jdbi.useExtension(CategoryDao.class, dao -> dao.delete(id));
    }
}
