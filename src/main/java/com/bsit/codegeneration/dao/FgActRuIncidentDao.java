package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgActRuIncident;
import com.bsit.codegeneration.mapper.FgActRuIncidentMapper;
import com.bsit.codegeneration.mapper.FgActRuIncidentWithFgActRuIncidentMapper;
import com.bsit.codegeneration.record.FgActRuJobdef;
import com.bsit.codegeneration.mapper.FgActRuIncidentWithFgActRuJobdefMapper;
import com.bsit.codegeneration.mapper.FgActRuIncidentWithFgActRuIncidentsMapper;

@RegisterRowMapper(FgActRuIncidentMapper.class)
public interface FgActRuIncidentDao {

    @SqlQuery("SELECT * FROM FG_ACT_RU_INCIDENT")
    public List<FgActRuIncident> findAll();

    @SqlQuery("SELECT * FROM FG_ACT_RU_INCIDENT WHERE id = :id")
    public Optional<FgActRuIncident> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO FG_ACT_RU_INCIDENT (ID_, REV_, INCIDENT_TIMESTAMP_, INCIDENT_MSG_, INCIDENT_TYPE_, EXECUTION_ID_, ACTIVITY_ID_, PROC_INST_ID_, PROC_DEF_ID_, CAUSE_INCIDENT_ID_, ROOT_CAUSE_INCIDENT_ID_, CONFIGURATION_, TENANT_ID_, JOB_DEF_ID_, FAILED_ACTIVITY_ID_) VALUES (:ID_, :REV_, :INCIDENT_TIMESTAMP_, :INCIDENT_MSG_, :INCIDENT_TYPE_, :EXECUTION_ID_, :ACTIVITY_ID_, :PROC_INST_ID_, :PROC_DEF_ID_, :CAUSE_INCIDENT_ID_, :ROOT_CAUSE_INCIDENT_ID_, :CONFIGURATION_, :TENANT_ID_, :JOB_DEF_ID_, :FAILED_ACTIVITY_ID_)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgActRuIncident entity);

    @SqlUpdate("UPDATE FG_ACT_RU_INCIDENT SET ID_ = :ID_, REV_ = :REV_, INCIDENT_TIMESTAMP_ = :INCIDENT_TIMESTAMP_, INCIDENT_MSG_ = :INCIDENT_MSG_, INCIDENT_TYPE_ = :INCIDENT_TYPE_, EXECUTION_ID_ = :EXECUTION_ID_, ACTIVITY_ID_ = :ACTIVITY_ID_, PROC_INST_ID_ = :PROC_INST_ID_, PROC_DEF_ID_ = :PROC_DEF_ID_, CAUSE_INCIDENT_ID_ = :CAUSE_INCIDENT_ID_, ROOT_CAUSE_INCIDENT_ID_ = :ROOT_CAUSE_INCIDENT_ID_, CONFIGURATION_ = :CONFIGURATION_, TENANT_ID_ = :TENANT_ID_, JOB_DEF_ID_ = :JOB_DEF_ID_, FAILED_ACTIVITY_ID_ = :FAILED_ACTIVITY_ID_ WHERE id = :id")
    public int update(@BindBean() FgActRuIncident entity);

    @SqlUpdate("DELETE FROM FG_ACT_RU_INCIDENT WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_RU_INCIDENT f JOIN FG_ACT_RU_INCIDENT f ON f.CAUSE_INCIDENT_ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActRuIncidentWithFgActRuIncidentMapper.class)
    public FgActRuIncident findWithFgActRuIncident(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_RU_INCIDENT f JOIN FG_ACT_RU_JOBDEF f ON f.JOB_DEF_ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActRuIncidentWithFgActRuJobdefMapper.class)
    public FgActRuIncident findWithFgActRuJobdef(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_RU_INCIDENT f LEFT JOIN FG_ACT_RU_INCIDENT f ON f.ROOT_CAUSE_INCIDENT_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActRuIncidentWithFgActRuIncidentsMapper.class)
    public List<FgActRuIncident> findFgActRuIncidents(@Bind("id") Long id);
}
