package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgActReCaseDef;
import com.bsit.codegeneration.mapper.FgActReCaseDefMapper;
import com.bsit.codegeneration.record.FgActRuCaseExecution;
import com.bsit.codegeneration.mapper.FgActReCaseDefWithFgActRuCaseExecutionMapper;
import com.bsit.codegeneration.record.FgActRuTask;
import com.bsit.codegeneration.mapper.FgActReCaseDefWithFgActRuTaskMapper;
import com.bsit.codegeneration.mapper.FgActReCaseDefWithFgActRuCaseExecutionsMapper;
import com.bsit.codegeneration.mapper.FgActReCaseDefWithFgActRuTasksMapper;

@RegisterRowMapper(FgActReCaseDefMapper.class)
public interface FgActReCaseDefDao {

    @SqlQuery("SELECT * FROM FG_ACT_RE_CASE_DEF")
    public List<FgActReCaseDef> findAll();

    @SqlQuery("SELECT * FROM FG_ACT_RE_CASE_DEF WHERE id = :id")
    public Optional<FgActReCaseDef> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO FG_ACT_RE_CASE_DEF (ID_, REV_, CATEGORY_, NAME_, KEY_, VERSION_, DEPLOYMENT_ID_, RESOURCE_NAME_, DGRM_RESOURCE_NAME_, TENANT_ID_, HISTORY_TTL_) VALUES (:ID_, :REV_, :CATEGORY_, :NAME_, :KEY_, :VERSION_, :DEPLOYMENT_ID_, :RESOURCE_NAME_, :DGRM_RESOURCE_NAME_, :TENANT_ID_, :HISTORY_TTL_)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgActReCaseDef entity);

    @SqlUpdate("UPDATE FG_ACT_RE_CASE_DEF SET ID_ = :ID_, REV_ = :REV_, CATEGORY_ = :CATEGORY_, NAME_ = :NAME_, KEY_ = :KEY_, VERSION_ = :VERSION_, DEPLOYMENT_ID_ = :DEPLOYMENT_ID_, RESOURCE_NAME_ = :RESOURCE_NAME_, DGRM_RESOURCE_NAME_ = :DGRM_RESOURCE_NAME_, TENANT_ID_ = :TENANT_ID_, HISTORY_TTL_ = :HISTORY_TTL_ WHERE id = :id")
    public int update(@BindBean() FgActReCaseDef entity);

    @SqlUpdate("DELETE FROM FG_ACT_RE_CASE_DEF WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_RE_CASE_DEF f LEFT JOIN FG_ACT_RU_CASE_EXECUTION f ON f.ID_ = f.CASE_DEF_ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActReCaseDefWithFgActRuCaseExecutionMapper.class)
    public List<FgActRuCaseExecution> findWithFgActRuCaseExecution(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_RE_CASE_DEF f LEFT JOIN FG_ACT_RU_TASK f ON f.ID_ = f.CASE_DEF_ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActReCaseDefWithFgActRuTaskMapper.class)
    public List<FgActRuTask> findWithFgActRuTask(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_RE_CASE_DEF f JOIN FG_ACT_RU_TASK f ON f.id = f.CASE_EXECUTION_ID_ JOIN FG_ACT_RU_CASE_EXECUTION f ON f.ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActReCaseDefWithFgActRuCaseExecutionsMapper.class)
    public List<FgActRuCaseExecution> findWithFgActRuCaseExecutions(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_RU_CASE_EXECUTION f LEFT JOIN FG_ACT_RE_CASE_DEF f ON f.CASE_DEF_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActReCaseDefWithFgActRuCaseExecutionsMapper.class)
    public List<FgActRuCaseExecution> findFgActRuCaseExecutions(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_RU_TASK f LEFT JOIN FG_ACT_RE_CASE_DEF f ON f.CASE_DEF_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActReCaseDefWithFgActRuTasksMapper.class)
    public List<FgActRuTask> findFgActRuTasks(@Bind("id") Long id);
}
