package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgActIDUser;
import com.bsit.codegeneration.mapper.FgActIDUserMapper;
import com.bsit.codegeneration.record.FgActIDGroup;
import com.bsit.codegeneration.mapper.FgActIDUserWithFgActIDGroupsMapper;
import com.bsit.codegeneration.record.FgActIDMembership;
import com.bsit.codegeneration.mapper.FgActIDUserWithFgActIDMembershipsMapper;
import com.bsit.codegeneration.record.FgActIDTenantMember;
import com.bsit.codegeneration.mapper.FgActIDUserWithFgActIDTenantMembersMapper;

@RegisterRowMapper(FgActIDUserMapper.class)
public interface FgActIDUserDao {

    @SqlQuery("SELECT * FROM FG_ACT_ID_USER")
    public List<FgActIDUser> findAll();

    @SqlQuery("SELECT * FROM FG_ACT_ID_USER WHERE id = :id")
    public Optional<FgActIDUser> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO FG_ACT_ID_USER (ID_, REV_, FIRST_, LAST_, EMAIL_, PWD_, SALT_, PICTURE_ID_, LOCK_EXP_TIME_, ATTEMPTS_) VALUES (:ID_, :REV_, :FIRST_, :LAST_, :EMAIL_, :PWD_, :SALT_, :PICTURE_ID_, :LOCK_EXP_TIME_, :ATTEMPTS_)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgActIDUser entity);

    @SqlUpdate("UPDATE FG_ACT_ID_USER SET ID_ = :ID_, REV_ = :REV_, FIRST_ = :FIRST_, LAST_ = :LAST_, EMAIL_ = :EMAIL_, PWD_ = :PWD_, SALT_ = :SALT_, PICTURE_ID_ = :PICTURE_ID_, LOCK_EXP_TIME_ = :LOCK_EXP_TIME_, ATTEMPTS_ = :ATTEMPTS_ WHERE id = :id")
    public int update(@BindBean() FgActIDUser entity);

    @SqlUpdate("DELETE FROM FG_ACT_ID_USER WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_ID_USER f JOIN FG_ACT_ID_MEMBERSHIP f ON f.id = f.GROUP_ID_ JOIN FG_ACT_ID_GROUP f ON f.ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActIDUserWithFgActIDGroupsMapper.class)
    public List<FgActIDGroup> findWithFgActIDGroups(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_ID_MEMBERSHIP f LEFT JOIN FG_ACT_ID_USER f ON f.USER_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActIDUserWithFgActIDMembershipsMapper.class)
    public List<FgActIDMembership> findFgActIDMemberships(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_ID_TENANT_MEMBER f LEFT JOIN FG_ACT_ID_USER f ON f.USER_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActIDUserWithFgActIDTenantMembersMapper.class)
    public List<FgActIDTenantMember> findFgActIDTenantMembers(@Bind("id") Long id);
}
