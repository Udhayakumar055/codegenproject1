package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgActRuTask;
import com.bsit.codegeneration.mapper.FgActRuTaskMapper;
import com.bsit.codegeneration.record.FgActReCaseDef;
import com.bsit.codegeneration.mapper.FgActRuTaskWithFgActReCaseDefMapper;
import com.bsit.codegeneration.record.FgActRuCaseExecution;
import com.bsit.codegeneration.mapper.FgActRuTaskWithFgActRuCaseExecutionMapper;
import com.bsit.codegeneration.record.FgActRuIdentitylink;
import com.bsit.codegeneration.mapper.FgActRuTaskWithFgActRuIdentitylinksMapper;

@RegisterRowMapper(FgActRuTaskMapper.class)
public interface FgActRuTaskDao {

    @SqlQuery("SELECT * FROM FG_ACT_RU_TASK")
    public List<FgActRuTask> findAll();

    @SqlQuery("SELECT * FROM FG_ACT_RU_TASK WHERE id = :id")
    public Optional<FgActRuTask> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO FG_ACT_RU_TASK (ID_, REV_, EXECUTION_ID_, PROC_INST_ID_, PROC_DEF_ID_, CASE_EXECUTION_ID_, CASE_INST_ID_, CASE_DEF_ID_, NAME_, PARENT_TASK_ID_, DESCRIPTION_, TASK_DEF_KEY_, OWNER_, ASSIGNEE_, DELEGATION_, PRIORITY_, CREATE_TIME_, DUE_DATE_, FOLLOW_UP_DATE_, SUSPENSION_STATE_, TENANT_ID_) VALUES (:ID_, :REV_, :EXECUTION_ID_, :PROC_INST_ID_, :PROC_DEF_ID_, :CASE_EXECUTION_ID_, :CASE_INST_ID_, :CASE_DEF_ID_, :NAME_, :PARENT_TASK_ID_, :DESCRIPTION_, :TASK_DEF_KEY_, :OWNER_, :ASSIGNEE_, :DELEGATION_, :PRIORITY_, :CREATE_TIME_, :DUE_DATE_, :FOLLOW_UP_DATE_, :SUSPENSION_STATE_, :TENANT_ID_)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgActRuTask entity);

    @SqlUpdate("UPDATE FG_ACT_RU_TASK SET ID_ = :ID_, REV_ = :REV_, EXECUTION_ID_ = :EXECUTION_ID_, PROC_INST_ID_ = :PROC_INST_ID_, PROC_DEF_ID_ = :PROC_DEF_ID_, CASE_EXECUTION_ID_ = :CASE_EXECUTION_ID_, CASE_INST_ID_ = :CASE_INST_ID_, CASE_DEF_ID_ = :CASE_DEF_ID_, NAME_ = :NAME_, PARENT_TASK_ID_ = :PARENT_TASK_ID_, DESCRIPTION_ = :DESCRIPTION_, TASK_DEF_KEY_ = :TASK_DEF_KEY_, OWNER_ = :OWNER_, ASSIGNEE_ = :ASSIGNEE_, DELEGATION_ = :DELEGATION_, PRIORITY_ = :PRIORITY_, CREATE_TIME_ = :CREATE_TIME_, DUE_DATE_ = :DUE_DATE_, FOLLOW_UP_DATE_ = :FOLLOW_UP_DATE_, SUSPENSION_STATE_ = :SUSPENSION_STATE_, TENANT_ID_ = :TENANT_ID_ WHERE id = :id")
    public int update(@BindBean() FgActRuTask entity);

    @SqlUpdate("DELETE FROM FG_ACT_RU_TASK WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_RU_TASK f JOIN FG_ACT_RE_CASE_DEF f ON f.CASE_DEF_ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActRuTaskWithFgActReCaseDefMapper.class)
    public FgActRuTask findWithFgActReCaseDef(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_RU_TASK f JOIN FG_ACT_RU_CASE_EXECUTION f ON f.CASE_EXECUTION_ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActRuTaskWithFgActRuCaseExecutionMapper.class)
    public FgActRuTask findWithFgActRuCaseExecution(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_RU_IDENTITYLINK f LEFT JOIN FG_ACT_RU_TASK f ON f.TASK_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActRuTaskWithFgActRuIdentitylinksMapper.class)
    public List<FgActRuIdentitylink> findFgActRuIdentitylinks(@Bind("id") Long id);
}
