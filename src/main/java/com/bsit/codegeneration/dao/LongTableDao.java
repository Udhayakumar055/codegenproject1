package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.LongTable;
import com.bsit.codegeneration.mapper.LongTableMapper;

@RegisterRowMapper(LongTableMapper.class)
public interface LongTableDao {

    @SqlQuery("SELECT * FROM LONG_TABLE")
    public List<LongTable> findAll();

    @SqlQuery("SELECT * FROM LONG_TABLE WHERE ID = :ID")
    public Optional<LongTable> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO LONG_TABLE (ID, LONG_COLUMN) VALUES (:ID, :LONG_COLUMN)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() LongTable entity);

    @SqlUpdate("UPDATE LONG_TABLE SET ID = :ID, LONG_COLUMN = :LONG_COLUMN WHERE ID = :ID")
    public int update(@BindBean() LongTable entity);

    @SqlUpdate("DELETE FROM LONG_TABLE WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);
}
