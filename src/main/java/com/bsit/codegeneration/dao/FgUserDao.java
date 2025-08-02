package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgUser;
import com.bsit.codegeneration.mapper.FgUserMapper;
import com.bsit.codegeneration.record.FgParty;
import com.bsit.codegeneration.mapper.FgUserWithFgPartyMapper;
import com.bsit.codegeneration.record.FgUserRole;
import com.bsit.codegeneration.mapper.FgUserWithFgUserRoleMapper;
import com.bsit.codegeneration.mapper.FgUserWithFgUserRolesMapper;

@RegisterRowMapper(FgUserMapper.class)
public interface FgUserDao {

    @SqlQuery("SELECT * FROM FG_USER")
    public List<FgUser> findAll();

    @SqlQuery("SELECT * FROM FG_USER WHERE ID = :ID")
    public Optional<FgUser> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_USER (ID, USER_PASSWORD, USER_SECRET, USER_TYPE_CODE, PARTY_ID, PARTY_VERSION_ID, IS_USING_2FA, FIRST_TIME_LOGIN, LOGIN_ATTEMPTS, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, USER_ID, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, IS_AUTHORISE_OWN_TNX, LAST_LOGIN_TIME, CURRENT_LOGIN_TIME, LAST_LOGOUT_TIME, CURR_SESSION_ID, LAST_SESSION_ID) VALUES (:ID, :USER_PASSWORD, :USER_SECRET, :USER_TYPE_CODE, :PARTY_ID, :PARTY_VERSION_ID, :IS_USING_2FA, :FIRST_TIME_LOGIN, :LOGIN_ATTEMPTS, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :USER_ID, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :IS_AUTHORISE_OWN_TNX, :LAST_LOGIN_TIME, :CURRENT_LOGIN_TIME, :LAST_LOGOUT_TIME, :CURR_SESSION_ID, :LAST_SESSION_ID)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgUser entity);

    @SqlUpdate("UPDATE FG_USER SET ID = :ID, USER_PASSWORD = :USER_PASSWORD, USER_SECRET = :USER_SECRET, USER_TYPE_CODE = :USER_TYPE_CODE, PARTY_ID = :PARTY_ID, PARTY_VERSION_ID = :PARTY_VERSION_ID, IS_USING_2FA = :IS_USING_2FA, FIRST_TIME_LOGIN = :FIRST_TIME_LOGIN, LOGIN_ATTEMPTS = :LOGIN_ATTEMPTS, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, USER_ID = :USER_ID, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, IS_AUTHORISE_OWN_TNX = :IS_AUTHORISE_OWN_TNX, LAST_LOGIN_TIME = :LAST_LOGIN_TIME, CURRENT_LOGIN_TIME = :CURRENT_LOGIN_TIME, LAST_LOGOUT_TIME = :LAST_LOGOUT_TIME, CURR_SESSION_ID = :CURR_SESSION_ID, LAST_SESSION_ID = :LAST_SESSION_ID WHERE ID = :ID")
    public int update(@BindBean() FgUser entity);

    @SqlUpdate("DELETE FROM FG_USER WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_USER f JOIN FG_PARTY f ON f.PARTY_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgUserWithFgPartyMapper.class)
    public FgUser findWithFgParty(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_USER f LEFT JOIN FG_USER_ROLE f ON f.ID = f.USER_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgUserWithFgUserRoleMapper.class)
    public List<FgUserRole> findWithFgUserRole(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_USER_ROLE f LEFT JOIN FG_USER f ON f.USER_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgUserWithFgUserRolesMapper.class)
    public List<FgUserRole> findFgUserRoles(@Bind("ID") Long ID);
}
