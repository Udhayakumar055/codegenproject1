package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgUserRole;
import com.bsit.codegeneration.mapper.FgUserRoleMapper;
import com.bsit.codegeneration.record.FgUser;
import com.bsit.codegeneration.mapper.FgUserRoleWithFgUserMapper;

@RegisterRowMapper(FgUserRoleMapper.class)
public interface FgUserRoleDao {

    @SqlQuery("SELECT * FROM FG_USER_ROLE")
    public List<FgUserRole> findAll();

    @SqlQuery("SELECT * FROM FG_USER_ROLE WHERE ID = :ID")
    public Optional<FgUserRole> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_USER_ROLE (ID, ROLE_ID, ROLE_VERSION_ID, USER_ID, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY) VALUES (:ID, :ROLE_ID, :ROLE_VERSION_ID, :USER_ID, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgUserRole entity);

    @SqlUpdate("UPDATE FG_USER_ROLE SET ID = :ID, ROLE_ID = :ROLE_ID, ROLE_VERSION_ID = :ROLE_VERSION_ID, USER_ID = :USER_ID, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY WHERE ID = :ID")
    public int update(@BindBean() FgUserRole entity);

    @SqlUpdate("DELETE FROM FG_USER_ROLE WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_USER_ROLE f JOIN FG_USER f ON f.USER_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgUserRoleWithFgUserMapper.class)
    public FgUserRole findWithFgUser(@Bind("ID") Long ID);
}
