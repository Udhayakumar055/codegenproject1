package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgRole;
import com.bsit.codegeneration.mapper.FgRoleMapper;
import com.bsit.codegeneration.record.FgGroupRole;
import com.bsit.codegeneration.mapper.FgRoleWithFgGroupRolesMapper;
import com.bsit.codegeneration.record.FgPartyRole;
import com.bsit.codegeneration.mapper.FgRoleWithFgPartyRolesMapper;

@RegisterRowMapper(FgRoleMapper.class)
public interface FgRoleDao {

    @SqlQuery("SELECT * FROM FG_ROLE")
    public List<FgRole> findAll();

    @SqlQuery("SELECT * FROM FG_ROLE WHERE ID = :ID")
    public Optional<FgRole> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_ROLE (ID, VERSION_ID, IS_MASTER_VERSION, CODE, NAME, DESCRIPTION, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, TYPE_CODE, SUB_TYPE_CODE, TYPE) VALUES (:ID, :VERSION_ID, :IS_MASTER_VERSION, :CODE, :NAME, :DESCRIPTION, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :TYPE_CODE, :SUB_TYPE_CODE, :TYPE)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgRole entity);

    @SqlUpdate("UPDATE FG_ROLE SET ID = :ID, VERSION_ID = :VERSION_ID, IS_MASTER_VERSION = :IS_MASTER_VERSION, CODE = :CODE, NAME = :NAME, DESCRIPTION = :DESCRIPTION, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, TYPE_CODE = :TYPE_CODE, SUB_TYPE_CODE = :SUB_TYPE_CODE, TYPE = :TYPE WHERE ID = :ID")
    public int update(@BindBean() FgRole entity);

    @SqlUpdate("DELETE FROM FG_ROLE WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_GROUP_ROLE f LEFT JOIN FG_ROLE f ON f.ROLE_ID = f.VERSION_ID WHERE f.VERSION_ID = :ID")
    @RegisterRowMapper(FgRoleWithFgGroupRolesMapper.class)
    public List<FgGroupRole> findFgGroupRoles(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_PARTY_ROLE f LEFT JOIN FG_ROLE f ON f.ROLE_VERSION_ID = f.VERSION_ID WHERE f.VERSION_ID = :ID")
    @RegisterRowMapper(FgRoleWithFgPartyRolesMapper.class)
    public List<FgPartyRole> findFgPartyRoles(@Bind("ID") Long ID);
}
