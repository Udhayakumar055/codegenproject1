package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgLocalization;
import com.bsit.codegeneration.mapper.FgLocalizationMapper;

@RegisterRowMapper(FgLocalizationMapper.class)
public interface FgLocalizationDao {

    @SqlQuery("SELECT * FROM FG_LOCALIZATION")
    public List<FgLocalization> findAll();

    @SqlQuery("SELECT * FROM FG_LOCALIZATION WHERE ID = :ID")
    public Optional<FgLocalization> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_LOCALIZATION (LOC_TYPE, LOC_KEY, LOCALE, LOC_VALUE, ID) VALUES (:LOC_TYPE, :LOC_KEY, :LOCALE, :LOC_VALUE, :ID)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgLocalization entity);

    @SqlUpdate("UPDATE FG_LOCALIZATION SET LOC_TYPE = :LOC_TYPE, LOC_KEY = :LOC_KEY, LOCALE = :LOCALE, LOC_VALUE = :LOC_VALUE, ID = :ID WHERE ID = :ID")
    public int update(@BindBean() FgLocalization entity);

    @SqlUpdate("DELETE FROM FG_LOCALIZATION WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);
}
