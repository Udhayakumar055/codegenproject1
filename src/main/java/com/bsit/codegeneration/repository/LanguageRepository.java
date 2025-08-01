package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.LanguageDao;
import com.bsit.codegeneration.record.Language;

public class LanguageRepository {

    private final Jdbi jdbi;

    public LanguageRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<Language> getAllLanguages() {
        return jdbi.withExtension(LanguageDao.class, languagedao -> languagedao.findAll());
    }

    public Optional<Language> getLanguageById(java.time.LocalDateTime id) {
        return jdbi.withExtension(LanguageDao.class, dao -> dao.findById(id));
    }

    public java.time.LocalDateTime createLanguage(Language entity) {
        return jdbi.withExtension(LanguageDao.class, dao -> dao.insert(entity));
    }

    public int updateLanguage(Language entity) {
        return jdbi.withExtension(LanguageDao.class, dao -> dao.update(entity));
    }

    public void deleteLanguage(java.time.LocalDateTime id) {
        jdbi.useExtension(LanguageDao.class, dao -> dao.delete(id));
    }
}
