package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgActRuJobdef;
import com.bsit.codegeneration.mapper.FgActRuJobdefMapper;
import com.bsit.codegeneration.record.FgActRuBatch;
import com.bsit.codegeneration.mapper.FgActRuJobdefWithFgActRuBatchsMapper;
import com.bsit.codegeneration.record.FgActRuIncident;
import com.bsit.codegeneration.mapper.FgActRuJobdefWithFgActRuIncidentsMapper;

@RegisterRowMapper(FgActRuJobdefMapper.class)
public interface FgActRuJobdefDao {

    @SqlQuery("SELECT * FROM FG_ACT_RU_JOBDEF")
    public List<FgActRuJobdef> findAll();

    @SqlQuery("SELECT * FROM FG_ACT_RU_JOBDEF WHERE id = :id")
    public Optional<FgActRuJobdef> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO FG_ACT_RU_JOBDEF (ID_, REV_, PROC_DEF_ID_, PROC_DEF_KEY_, ACT_ID_, JOB_TYPE_, JOB_CONFIGURATION_, SUSPENSION_STATE_, JOB_PRIORITY_, TENANT_ID_, DEPLOYMENT_ID_) VALUES (:ID_, :REV_, :PROC_DEF_ID_, :PROC_DEF_KEY_, :ACT_ID_, :JOB_TYPE_, :JOB_CONFIGURATION_, :SUSPENSION_STATE_, :JOB_PRIORITY_, :TENANT_ID_, :DEPLOYMENT_ID_)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgActRuJobdef entity);

    @SqlUpdate("UPDATE FG_ACT_RU_JOBDEF SET ID_ = :ID_, REV_ = :REV_, PROC_DEF_ID_ = :PROC_DEF_ID_, PROC_DEF_KEY_ = :PROC_DEF_KEY_, ACT_ID_ = :ACT_ID_, JOB_TYPE_ = :JOB_TYPE_, JOB_CONFIGURATION_ = :JOB_CONFIGURATION_, SUSPENSION_STATE_ = :SUSPENSION_STATE_, JOB_PRIORITY_ = :JOB_PRIORITY_, TENANT_ID_ = :TENANT_ID_, DEPLOYMENT_ID_ = :DEPLOYMENT_ID_ WHERE id = :id")
    public int update(@BindBean() FgActRuJobdef entity);

    @SqlUpdate("DELETE FROM FG_ACT_RU_JOBDEF WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_RU_BATCH f LEFT JOIN FG_ACT_RU_JOBDEF f ON f.BATCH_JOB_DEF_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActRuJobdefWithFgActRuBatchsMapper.class)
    public List<FgActRuBatch> findFgActRuBatchs(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_RU_INCIDENT f LEFT JOIN FG_ACT_RU_JOBDEF f ON f.JOB_DEF_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActRuJobdefWithFgActRuIncidentsMapper.class)
    public List<FgActRuIncident> findFgActRuIncidents(@Bind("id") Long id);
}
