package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgActIDMembership;
import com.bsit.codegeneration.mapper.FgActIDMembershipMapper;
import com.bsit.codegeneration.record.FgActIDGroup;
import com.bsit.codegeneration.mapper.FgActIDMembershipWithFgActIDGroupMapper;
import com.bsit.codegeneration.record.FgActIDUser;
import com.bsit.codegeneration.mapper.FgActIDMembershipWithFgActIDUserMapper;

@RegisterRowMapper(FgActIDMembershipMapper.class)
public interface FgActIDMembershipDao {

    @SqlQuery("SELECT * FROM FG_ACT_ID_MEMBERSHIP")
    public List<FgActIDMembership> findAll();

    @SqlQuery("SELECT * FROM FG_ACT_ID_MEMBERSHIP WHERE id = :id")
    public Optional<FgActIDMembership> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO FG_ACT_ID_MEMBERSHIP (USER_ID_, GROUP_ID_) VALUES (:USER_ID_, :GROUP_ID_)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgActIDMembership entity);

    @SqlUpdate("UPDATE FG_ACT_ID_MEMBERSHIP SET USER_ID_ = :USER_ID_, GROUP_ID_ = :GROUP_ID_ WHERE id = :id")
    public int update(@BindBean() FgActIDMembership entity);

    @SqlUpdate("DELETE FROM FG_ACT_ID_MEMBERSHIP WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_ID_MEMBERSHIP f JOIN FG_ACT_ID_GROUP f ON f.GROUP_ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActIDMembershipWithFgActIDGroupMapper.class)
    public FgActIDMembership findWithFgActIDGroup(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_ID_MEMBERSHIP f JOIN FG_ACT_ID_USER f ON f.USER_ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActIDMembershipWithFgActIDUserMapper.class)
    public FgActIDMembership findWithFgActIDUser(@Bind("id") Long id);
}
