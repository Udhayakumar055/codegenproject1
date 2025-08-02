package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgActReDecisionReqDef;
import com.bsit.codegeneration.mapper.FgActReDecisionReqDefMapper;
import com.bsit.codegeneration.record.FgActReDecisionDef;
import com.bsit.codegeneration.mapper.FgActReDecisionReqDefWithFgActReDecisionDefsMapper;

@RegisterRowMapper(FgActReDecisionReqDefMapper.class)
public interface FgActReDecisionReqDefDao {

    @SqlQuery("SELECT * FROM FG_ACT_RE_DECISION_REQ_DEF")
    public List<FgActReDecisionReqDef> findAll();

    @SqlQuery("SELECT * FROM FG_ACT_RE_DECISION_REQ_DEF WHERE id = :id")
    public Optional<FgActReDecisionReqDef> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO FG_ACT_RE_DECISION_REQ_DEF (ID_, REV_, CATEGORY_, NAME_, KEY_, VERSION_, DEPLOYMENT_ID_, RESOURCE_NAME_, DGRM_RESOURCE_NAME_, TENANT_ID_) VALUES (:ID_, :REV_, :CATEGORY_, :NAME_, :KEY_, :VERSION_, :DEPLOYMENT_ID_, :RESOURCE_NAME_, :DGRM_RESOURCE_NAME_, :TENANT_ID_)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgActReDecisionReqDef entity);

    @SqlUpdate("UPDATE FG_ACT_RE_DECISION_REQ_DEF SET ID_ = :ID_, REV_ = :REV_, CATEGORY_ = :CATEGORY_, NAME_ = :NAME_, KEY_ = :KEY_, VERSION_ = :VERSION_, DEPLOYMENT_ID_ = :DEPLOYMENT_ID_, RESOURCE_NAME_ = :RESOURCE_NAME_, DGRM_RESOURCE_NAME_ = :DGRM_RESOURCE_NAME_, TENANT_ID_ = :TENANT_ID_ WHERE id = :id")
    public int update(@BindBean() FgActReDecisionReqDef entity);

    @SqlUpdate("DELETE FROM FG_ACT_RE_DECISION_REQ_DEF WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_RE_DECISION_DEF f LEFT JOIN FG_ACT_RE_DECISION_REQ_DEF f ON f.DEC_REQ_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActReDecisionReqDefWithFgActReDecisionDefsMapper.class)
    public List<FgActReDecisionDef> findFgActReDecisionDefs(@Bind("id") Long id);
}
