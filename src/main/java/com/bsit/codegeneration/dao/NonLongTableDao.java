package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.NonLongTable;
import com.bsit.codegeneration.mapper.NonLongTableMapper;

@RegisterRowMapper(NonLongTableMapper.class)
public interface NonLongTableDao {

    @SqlQuery("SELECT * FROM NON_LONG_TABLE")
    public List<NonLongTable> findAll();

    @SqlQuery("SELECT * FROM NON_LONG_TABLE WHERE ID = :ID")
    public Optional<NonLongTable> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO NON_LONG_TABLE (ID, PRICE) VALUES (:ID, :PRICE)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() NonLongTable entity);

    @SqlUpdate("UPDATE NON_LONG_TABLE SET ID = :ID, PRICE = :PRICE WHERE ID = :ID")
    public int update(@BindBean() NonLongTable entity);

    @SqlUpdate("DELETE FROM NON_LONG_TABLE WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);
}
