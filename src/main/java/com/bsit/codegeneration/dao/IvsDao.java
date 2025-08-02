package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Ivs;
import com.bsit.codegeneration.mapper.IvsMapper;

@RegisterRowMapper(IvsMapper.class)
public interface IvsDao {

    @SqlQuery("SELECT * FROM IVS")
    public List<Ivs> findAll();

    @SqlQuery("SELECT * FROM IVS WHERE ID = :ID")
    public Optional<Ivs> findById(@Bind("ID") String ID);

    @SqlUpdate("INSERT INTO IVS (ID, SCHEMECODE, DEBITINTEREST) VALUES (:ID, :SCHEMECODE, :DEBITINTEREST)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Ivs entity);

    @SqlUpdate("UPDATE IVS SET ID = :ID, SCHEMECODE = :SCHEMECODE, DEBITINTEREST = :DEBITINTEREST WHERE ID = :ID")
    public int update(@BindBean() Ivs entity);

    @SqlUpdate("DELETE FROM IVS WHERE ID = :ID")
    public int delete(@Bind("ID") String ID);
}
