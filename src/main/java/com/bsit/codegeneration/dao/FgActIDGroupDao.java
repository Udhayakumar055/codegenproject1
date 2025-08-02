package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgActIDGroup;
import com.bsit.codegeneration.mapper.FgActIDGroupMapper;
import com.bsit.codegeneration.record.FgActIDMembership;
import com.bsit.codegeneration.mapper.FgActIDGroupWithFgActIDMembershipMapper;
import com.bsit.codegeneration.record.FgActIDTenantMember;
import com.bsit.codegeneration.mapper.FgActIDGroupWithFgActIDTenantMemberMapper;
import com.bsit.codegeneration.record.FgActIDUser;
import com.bsit.codegeneration.mapper.FgActIDGroupWithFgActIDUsersMapper;
import com.bsit.codegeneration.mapper.FgActIDGroupWithFgActIDMembershipsMapper;
import com.bsit.codegeneration.mapper.FgActIDGroupWithFgActIDTenantMembersMapper;

@RegisterRowMapper(FgActIDGroupMapper.class)
public interface FgActIDGroupDao {

    @SqlQuery("SELECT * FROM FG_ACT_ID_GROUP")
    public List<FgActIDGroup> findAll();

    @SqlQuery("SELECT * FROM FG_ACT_ID_GROUP WHERE id = :id")
    public Optional<FgActIDGroup> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO FG_ACT_ID_GROUP (ID_, REV_, NAME_, TYPE_) VALUES (:ID_, :REV_, :NAME_, :TYPE_)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgActIDGroup entity);

    @SqlUpdate("UPDATE FG_ACT_ID_GROUP SET ID_ = :ID_, REV_ = :REV_, NAME_ = :NAME_, TYPE_ = :TYPE_ WHERE id = :id")
    public int update(@BindBean() FgActIDGroup entity);

    @SqlUpdate("DELETE FROM FG_ACT_ID_GROUP WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_ID_GROUP f LEFT JOIN FG_ACT_ID_MEMBERSHIP f ON f.ID_ = f.GROUP_ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActIDGroupWithFgActIDMembershipMapper.class)
    public List<FgActIDMembership> findWithFgActIDMembership(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_ID_GROUP f LEFT JOIN FG_ACT_ID_TENANT_MEMBER f ON f.ID_ = f.GROUP_ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActIDGroupWithFgActIDTenantMemberMapper.class)
    public List<FgActIDTenantMember> findWithFgActIDTenantMember(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_ID_GROUP f JOIN FG_ACT_ID_MEMBERSHIP f ON f.id = f.USER_ID_ JOIN FG_ACT_ID_USER f ON f.ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActIDGroupWithFgActIDUsersMapper.class)
    public List<FgActIDUser> findWithFgActIDUsers(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_ID_MEMBERSHIP f LEFT JOIN FG_ACT_ID_GROUP f ON f.GROUP_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActIDGroupWithFgActIDMembershipsMapper.class)
    public List<FgActIDMembership> findFgActIDMemberships(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_ID_TENANT_MEMBER f LEFT JOIN FG_ACT_ID_GROUP f ON f.GROUP_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActIDGroupWithFgActIDTenantMembersMapper.class)
    public List<FgActIDTenantMember> findFgActIDTenantMembers(@Bind("id") Long id);
}
