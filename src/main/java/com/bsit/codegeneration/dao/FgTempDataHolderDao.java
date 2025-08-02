package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgTempDataHolder;
import com.bsit.codegeneration.mapper.FgTempDataHolderMapper;

@RegisterRowMapper(FgTempDataHolderMapper.class)
public interface FgTempDataHolderDao {

    @SqlQuery("SELECT * FROM FG_TEMP_DATA_HOLDER")
    public List<FgTempDataHolder> findAll();

    @SqlQuery("SELECT * FROM FG_TEMP_DATA_HOLDER WHERE id = :id")
    public Optional<FgTempDataHolder> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO FG_TEMP_DATA_HOLDER (REFERENCE_ID, TABLE_NAME) VALUES (:REFERENCE_ID, :TABLE_NAME)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgTempDataHolder entity);

    @SqlUpdate("UPDATE FG_TEMP_DATA_HOLDER SET REFERENCE_ID = :REFERENCE_ID, TABLE_NAME = :TABLE_NAME WHERE id = :id")
    public int update(@BindBean() FgTempDataHolder entity);

    @SqlUpdate("DELETE FROM FG_TEMP_DATA_HOLDER WHERE id = :id")
    public int delete(@Bind("id") Long id);
}
