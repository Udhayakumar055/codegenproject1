package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgActIDTenantMember;
import com.bsit.codegeneration.mapper.FgActIDTenantMemberMapper;
import com.bsit.codegeneration.record.FgActIDGroup;
import com.bsit.codegeneration.mapper.FgActIDTenantMemberWithFgActIDGroupMapper;
import com.bsit.codegeneration.record.FgActIDTenant;
import com.bsit.codegeneration.mapper.FgActIDTenantMemberWithFgActIDTenantMapper;
import com.bsit.codegeneration.record.FgActIDUser;
import com.bsit.codegeneration.mapper.FgActIDTenantMemberWithFgActIDUserMapper;

@RegisterRowMapper(FgActIDTenantMemberMapper.class)
public interface FgActIDTenantMemberDao {

    @SqlQuery("SELECT * FROM FG_ACT_ID_TENANT_MEMBER")
    public List<FgActIDTenantMember> findAll();

    @SqlQuery("SELECT * FROM FG_ACT_ID_TENANT_MEMBER WHERE id = :id")
    public Optional<FgActIDTenantMember> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO FG_ACT_ID_TENANT_MEMBER (ID_, TENANT_ID_, USER_ID_, GROUP_ID_) VALUES (:ID_, :TENANT_ID_, :USER_ID_, :GROUP_ID_)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgActIDTenantMember entity);

    @SqlUpdate("UPDATE FG_ACT_ID_TENANT_MEMBER SET ID_ = :ID_, TENANT_ID_ = :TENANT_ID_, USER_ID_ = :USER_ID_, GROUP_ID_ = :GROUP_ID_ WHERE id = :id")
    public int update(@BindBean() FgActIDTenantMember entity);

    @SqlUpdate("DELETE FROM FG_ACT_ID_TENANT_MEMBER WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_ID_TENANT_MEMBER f JOIN FG_ACT_ID_GROUP f ON f.GROUP_ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActIDTenantMemberWithFgActIDGroupMapper.class)
    public FgActIDTenantMember findWithFgActIDGroup(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_ID_TENANT_MEMBER f JOIN FG_ACT_ID_TENANT f ON f.TENANT_ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActIDTenantMemberWithFgActIDTenantMapper.class)
    public FgActIDTenantMember findWithFgActIDTenant(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_ID_TENANT_MEMBER f JOIN FG_ACT_ID_USER f ON f.USER_ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActIDTenantMemberWithFgActIDUserMapper.class)
    public FgActIDTenantMember findWithFgActIDUser(@Bind("id") Long id);
}
