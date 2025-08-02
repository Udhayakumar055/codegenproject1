package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgIrNostroStagging;
import com.bsit.codegeneration.mapper.FgIrNostroStaggingMapper;

@RegisterRowMapper(FgIrNostroStaggingMapper.class)
public interface FgIrNostroStaggingDao {

    @SqlQuery("SELECT * FROM FG_IR_NOSTRO_STAGGING")
    public List<FgIrNostroStagging> findAll();

    @SqlQuery("SELECT * FROM FG_IR_NOSTRO_STAGGING WHERE ID = :ID")
    public Optional<FgIrNostroStagging> findById(@Bind("ID") String ID);

    @SqlUpdate("INSERT INTO FG_IR_NOSTRO_STAGGING (ID, NOSTRO_NUMBER, NOSTRO_XML, INSERTED_ON, STATUS, NODE) VALUES (:ID, :NOSTRO_NUMBER, :NOSTRO_XML, :INSERTED_ON, :STATUS, :NODE)")
    @GetGeneratedKeys()
    public String insert(@BindBean() FgIrNostroStagging entity);

    @SqlUpdate("UPDATE FG_IR_NOSTRO_STAGGING SET ID = :ID, NOSTRO_NUMBER = :NOSTRO_NUMBER, NOSTRO_XML = :NOSTRO_XML, INSERTED_ON = :INSERTED_ON, STATUS = :STATUS, NODE = :NODE WHERE ID = :ID")
    @GetGeneratedKeys()
    public int update(@BindBean() FgIrNostroStagging entity);

    @SqlUpdate("DELETE FROM FG_IR_NOSTRO_STAGGING WHERE ID = :ID")
    public int delete(@Bind("ID") String ID);
}
