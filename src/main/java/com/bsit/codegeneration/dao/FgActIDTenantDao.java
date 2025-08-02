package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgActIDTenant;
import com.bsit.codegeneration.mapper.FgActIDTenantMapper;
import com.bsit.codegeneration.record.FgActIDTenantMember;
import com.bsit.codegeneration.mapper.FgActIDTenantWithFgActIDTenantMemberMapper;
import com.bsit.codegeneration.mapper.FgActIDTenantWithFgActIDTenantMembersMapper;

@RegisterRowMapper(FgActIDTenantMapper.class)
public interface FgActIDTenantDao {

    @SqlQuery("SELECT * FROM FG_ACT_ID_TENANT")
    public List<FgActIDTenant> findAll();

    @SqlQuery("SELECT * FROM FG_ACT_ID_TENANT WHERE id = :id")
    public Optional<FgActIDTenant> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO FG_ACT_ID_TENANT (ID_, REV_, NAME_) VALUES (:ID_, :REV_, :NAME_)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgActIDTenant entity);

    @SqlUpdate("UPDATE FG_ACT_ID_TENANT SET ID_ = :ID_, REV_ = :REV_, NAME_ = :NAME_ WHERE id = :id")
    public int update(@BindBean() FgActIDTenant entity);

    @SqlUpdate("DELETE FROM FG_ACT_ID_TENANT WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_ID_TENANT f LEFT JOIN FG_ACT_ID_TENANT_MEMBER f ON f.ID_ = f.TENANT_ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActIDTenantWithFgActIDTenantMemberMapper.class)
    public List<FgActIDTenantMember> findWithFgActIDTenantMember(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_ID_TENANT_MEMBER f LEFT JOIN FG_ACT_ID_TENANT f ON f.TENANT_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActIDTenantWithFgActIDTenantMembersMapper.class)
    public List<FgActIDTenantMember> findFgActIDTenantMembers(@Bind("id") Long id);
}
