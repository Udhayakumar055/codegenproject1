package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgActRuCaseExecution;
import com.bsit.codegeneration.mapper.FgActRuCaseExecutionMapper;
import com.bsit.codegeneration.record.FgActReCaseDef;
import com.bsit.codegeneration.mapper.FgActRuCaseExecutionWithFgActReCaseDefMapper;
import com.bsit.codegeneration.mapper.FgActRuCaseExecutionWithFgActRuCaseExecutionMapper;
import com.bsit.codegeneration.record.FgActRuCaseSentryPart;
import com.bsit.codegeneration.mapper.FgActRuCaseExecutionWithFgActRuCaseSentryPartMapper;
import com.bsit.codegeneration.record.FgActRuTask;
import com.bsit.codegeneration.mapper.FgActRuCaseExecutionWithFgActRuTaskMapper;
import com.bsit.codegeneration.record.FgActRuVariable;
import com.bsit.codegeneration.mapper.FgActRuCaseExecutionWithFgActRuVariableMapper;
import com.bsit.codegeneration.mapper.FgActRuCaseExecutionWithFgActRuCaseExecutionsMapper;
import com.bsit.codegeneration.mapper.FgActRuCaseExecutionWithFgActReCaseDefsMapper;
import com.bsit.codegeneration.mapper.FgActRuCaseExecutionWithFgActRuCaseSentryPartsMapper;
import com.bsit.codegeneration.mapper.FgActRuCaseExecutionWithFgActRuTasksMapper;
import com.bsit.codegeneration.mapper.FgActRuCaseExecutionWithFgActRuVariablesMapper;

@RegisterRowMapper(FgActRuCaseExecutionMapper.class)
public interface FgActRuCaseExecutionDao {

    @SqlQuery("SELECT * FROM FG_ACT_RU_CASE_EXECUTION")
    public List<FgActRuCaseExecution> findAll();

    @SqlQuery("SELECT * FROM FG_ACT_RU_CASE_EXECUTION WHERE id = :id")
    public Optional<FgActRuCaseExecution> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO FG_ACT_RU_CASE_EXECUTION (ID_, REV_, CASE_INST_ID_, SUPER_CASE_EXEC_, SUPER_EXEC_, BUSINESS_KEY_, PARENT_ID_, CASE_DEF_ID_, ACT_ID_, PREV_STATE_, CURRENT_STATE_, REQUIRED_, TENANT_ID_) VALUES (:ID_, :REV_, :CASE_INST_ID_, :SUPER_CASE_EXEC_, :SUPER_EXEC_, :BUSINESS_KEY_, :PARENT_ID_, :CASE_DEF_ID_, :ACT_ID_, :PREV_STATE_, :CURRENT_STATE_, :REQUIRED_, :TENANT_ID_)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgActRuCaseExecution entity);

    @SqlUpdate("UPDATE FG_ACT_RU_CASE_EXECUTION SET ID_ = :ID_, REV_ = :REV_, CASE_INST_ID_ = :CASE_INST_ID_, SUPER_CASE_EXEC_ = :SUPER_CASE_EXEC_, SUPER_EXEC_ = :SUPER_EXEC_, BUSINESS_KEY_ = :BUSINESS_KEY_, PARENT_ID_ = :PARENT_ID_, CASE_DEF_ID_ = :CASE_DEF_ID_, ACT_ID_ = :ACT_ID_, PREV_STATE_ = :PREV_STATE_, CURRENT_STATE_ = :CURRENT_STATE_, REQUIRED_ = :REQUIRED_, TENANT_ID_ = :TENANT_ID_ WHERE id = :id")
    public int update(@BindBean() FgActRuCaseExecution entity);

    @SqlUpdate("DELETE FROM FG_ACT_RU_CASE_EXECUTION WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_RU_CASE_EXECUTION f JOIN FG_ACT_RE_CASE_DEF f ON f.CASE_DEF_ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActRuCaseExecutionWithFgActReCaseDefMapper.class)
    public FgActRuCaseExecution findWithFgActReCaseDef(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_RU_CASE_EXECUTION f JOIN FG_ACT_RU_CASE_EXECUTION f ON f.PARENT_ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActRuCaseExecutionWithFgActRuCaseExecutionMapper.class)
    public FgActRuCaseExecution findWithFgActRuCaseExecution(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_RU_CASE_EXECUTION f LEFT JOIN FG_ACT_RU_CASE_SENTRY_PART f ON f.ID_ = f.CASE_INST_ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActRuCaseExecutionWithFgActRuCaseSentryPartMapper.class)
    public List<FgActRuCaseSentryPart> findWithFgActRuCaseSentryPart(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_RU_CASE_EXECUTION f LEFT JOIN FG_ACT_RU_TASK f ON f.ID_ = f.CASE_EXECUTION_ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActRuCaseExecutionWithFgActRuTaskMapper.class)
    public List<FgActRuTask> findWithFgActRuTask(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_RU_CASE_EXECUTION f LEFT JOIN FG_ACT_RU_VARIABLE f ON f.ID_ = f.CASE_INST_ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActRuCaseExecutionWithFgActRuVariableMapper.class)
    public List<FgActRuVariable> findWithFgActRuVariable(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_RU_CASE_EXECUTION f JOIN FG_ACT_RU_CASE_SENTRY_PART f ON f.id = f.CASE_EXEC_ID_ JOIN FG_ACT_RU_CASE_EXECUTION f ON f.ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActRuCaseExecutionWithFgActRuCaseExecutionsMapper.class)
    public List<FgActRuCaseExecution> findWithFgActRuCaseExecutions(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_RU_CASE_EXECUTION f JOIN FG_ACT_RU_TASK f ON f.id = f.CASE_DEF_ID_ JOIN FG_ACT_RE_CASE_DEF f ON f.ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActRuCaseExecutionWithFgActReCaseDefsMapper.class)
    public List<FgActReCaseDef> findWithFgActReCaseDefs(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_RU_CASE_EXECUTION f LEFT JOIN FG_ACT_RU_CASE_EXECUTION f ON f.CASE_INST_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActRuCaseExecutionWithFgActRuCaseExecutionsMapper.class)
    public List<FgActRuCaseExecution> findFgActRuCaseExecutions(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_RU_CASE_SENTRY_PART f LEFT JOIN FG_ACT_RU_CASE_EXECUTION f ON f.CASE_INST_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActRuCaseExecutionWithFgActRuCaseSentryPartsMapper.class)
    public List<FgActRuCaseSentryPart> findFgActRuCaseSentryParts(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_RU_TASK f LEFT JOIN FG_ACT_RU_CASE_EXECUTION f ON f.CASE_EXECUTION_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActRuCaseExecutionWithFgActRuTasksMapper.class)
    public List<FgActRuTask> findFgActRuTasks(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_RU_VARIABLE f LEFT JOIN FG_ACT_RU_CASE_EXECUTION f ON f.CASE_INST_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActRuCaseExecutionWithFgActRuVariablesMapper.class)
    public List<FgActRuVariable> findFgActRuVariables(@Bind("id") Long id);
}
