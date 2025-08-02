package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgGroupRole;
import com.bsit.codegeneration.mapper.FgGroupRoleMapper;
import com.bsit.codegeneration.record.FgGroup;
import com.bsit.codegeneration.mapper.FgGroupRoleWithFgGroupMapper;
import com.bsit.codegeneration.record.FgRole;
import com.bsit.codegeneration.mapper.FgGroupRoleWithFgRoleMapper;

@RegisterRowMapper(FgGroupRoleMapper.class)
public interface FgGroupRoleDao {

    @SqlQuery("SELECT * FROM FG_GROUP_ROLE")
    public List<FgGroupRole> findAll();

    @SqlQuery("SELECT * FROM FG_GROUP_ROLE WHERE ID = :ID")
    public Optional<FgGroupRole> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_GROUP_ROLE (ID, GROUP_ID, GROUP_VERSION_ID, ROLE_ID, ROLE_VERSION_ID, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY) VALUES (:ID, :GROUP_ID, :GROUP_VERSION_ID, :ROLE_ID, :ROLE_VERSION_ID, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgGroupRole entity);

    @SqlUpdate("UPDATE FG_GROUP_ROLE SET ID = :ID, GROUP_ID = :GROUP_ID, GROUP_VERSION_ID = :GROUP_VERSION_ID, ROLE_ID = :ROLE_ID, ROLE_VERSION_ID = :ROLE_VERSION_ID, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY WHERE ID = :ID")
    public int update(@BindBean() FgGroupRole entity);

    @SqlUpdate("DELETE FROM FG_GROUP_ROLE WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_GROUP_ROLE f JOIN FG_GROUP f ON f.GROUP_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgGroupRoleWithFgGroupMapper.class)
    public FgGroupRole findWithFgGroup(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_GROUP_ROLE f JOIN FG_ROLE f ON f.ROLE_ID = f.VERSION_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgGroupRoleWithFgRoleMapper.class)
    public FgGroupRole findWithFgRole(@Bind("ID") Long ID);
}
