package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgActReDeployment;
import com.bsit.codegeneration.mapper.FgActReDeploymentMapper;
import com.bsit.codegeneration.record.FgActGeBytearray;
import com.bsit.codegeneration.mapper.FgActReDeploymentWithFgActGeBytearraysMapper;

@RegisterRowMapper(FgActReDeploymentMapper.class)
public interface FgActReDeploymentDao {

    @SqlQuery("SELECT * FROM FG_ACT_RE_DEPLOYMENT")
    public List<FgActReDeployment> findAll();

    @SqlQuery("SELECT * FROM FG_ACT_RE_DEPLOYMENT WHERE id = :id")
    public Optional<FgActReDeployment> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO FG_ACT_RE_DEPLOYMENT (ID_, NAME_, DEPLOY_TIME_, SOURCE_, TENANT_ID_) VALUES (:ID_, :NAME_, :DEPLOY_TIME_, :SOURCE_, :TENANT_ID_)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgActReDeployment entity);

    @SqlUpdate("UPDATE FG_ACT_RE_DEPLOYMENT SET ID_ = :ID_, NAME_ = :NAME_, DEPLOY_TIME_ = :DEPLOY_TIME_, SOURCE_ = :SOURCE_, TENANT_ID_ = :TENANT_ID_ WHERE id = :id")
    public int update(@BindBean() FgActReDeployment entity);

    @SqlUpdate("DELETE FROM FG_ACT_RE_DEPLOYMENT WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_GE_BYTEARRAY f LEFT JOIN FG_ACT_RE_DEPLOYMENT f ON f.DEPLOYMENT_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActReDeploymentWithFgActGeBytearraysMapper.class)
    public List<FgActGeBytearray> findFgActGeBytearrays(@Bind("id") Long id);
}
