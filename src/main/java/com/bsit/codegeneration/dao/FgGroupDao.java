package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgGroup;
import com.bsit.codegeneration.mapper.FgGroupMapper;
import com.bsit.codegeneration.record.FgGroupPermission;
import com.bsit.codegeneration.mapper.FgGroupWithFgGroupPermissionMapper;
import com.bsit.codegeneration.record.FgGroupRole;
import com.bsit.codegeneration.mapper.FgGroupWithFgGroupRoleMapper;
import com.bsit.codegeneration.record.FgPartyGroup;
import com.bsit.codegeneration.mapper.FgGroupWithFgPartyGroupMapper;
import com.bsit.codegeneration.record.FgUserGroup;
import com.bsit.codegeneration.mapper.FgGroupWithFgUserGroupMapper;
import com.bsit.codegeneration.record.FgPermission;
import com.bsit.codegeneration.mapper.FgGroupWithFgPermissionsMapper;
import com.bsit.codegeneration.mapper.FgGroupWithFgGroupPermissionsMapper;
import com.bsit.codegeneration.mapper.FgGroupWithFgGroupRolesMapper;
import com.bsit.codegeneration.mapper.FgGroupWithFgPartyGroupsMapper;
import com.bsit.codegeneration.mapper.FgGroupWithFgUserGroupsMapper;

@RegisterRowMapper(FgGroupMapper.class)
public interface FgGroupDao {

    @SqlQuery("SELECT * FROM FG_GROUP")
    public List<FgGroup> findAll();

    @SqlQuery("SELECT * FROM FG_GROUP WHERE ID = :ID")
    public Optional<FgGroup> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_GROUP (ID, NAME, DESCRIPTION, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, CODE, TYPE_CODE, SUB_TYPE_CODE, PARTY_TYPE_CODE, REFERENCE_ID, CONFIG_STATUS_CODE, ORG_TYPE_CODE, ORG_CODE) VALUES (:ID, :NAME, :DESCRIPTION, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :CODE, :TYPE_CODE, :SUB_TYPE_CODE, :PARTY_TYPE_CODE, :REFERENCE_ID, :CONFIG_STATUS_CODE, :ORG_TYPE_CODE, :ORG_CODE)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgGroup entity);

    @SqlUpdate("UPDATE FG_GROUP SET ID = :ID, NAME = :NAME, DESCRIPTION = :DESCRIPTION, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, CODE = :CODE, TYPE_CODE = :TYPE_CODE, SUB_TYPE_CODE = :SUB_TYPE_CODE, PARTY_TYPE_CODE = :PARTY_TYPE_CODE, REFERENCE_ID = :REFERENCE_ID, CONFIG_STATUS_CODE = :CONFIG_STATUS_CODE, ORG_TYPE_CODE = :ORG_TYPE_CODE, ORG_CODE = :ORG_CODE WHERE ID = :ID")
    public int update(@BindBean() FgGroup entity);

    @SqlUpdate("DELETE FROM FG_GROUP WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_GROUP f LEFT JOIN FG_GROUP_PERMISSION f ON f.ID = f.GROUP_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgGroupWithFgGroupPermissionMapper.class)
    public List<FgGroupPermission> findWithFgGroupPermission(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_GROUP f LEFT JOIN FG_GROUP_ROLE f ON f.ID = f.GROUP_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgGroupWithFgGroupRoleMapper.class)
    public List<FgGroupRole> findWithFgGroupRole(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_GROUP f LEFT JOIN FG_PARTY_GROUP f ON f.ID = f.GROUP_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgGroupWithFgPartyGroupMapper.class)
    public List<FgPartyGroup> findWithFgPartyGroup(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_GROUP f LEFT JOIN FG_USER_GROUP f ON f.ID = f.GROUP_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgGroupWithFgUserGroupMapper.class)
    public List<FgUserGroup> findWithFgUserGroup(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_GROUP f JOIN FG_GROUP_PERMISSION f ON f.ID = f.PERMISSION_ID JOIN FG_PERMISSION f ON f.ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgGroupWithFgPermissionsMapper.class)
    public List<FgPermission> findWithFgPermissions(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_GROUP_PERMISSION f LEFT JOIN FG_GROUP f ON f.GROUP_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgGroupWithFgGroupPermissionsMapper.class)
    public List<FgGroupPermission> findFgGroupPermissions(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_GROUP_ROLE f LEFT JOIN FG_GROUP f ON f.GROUP_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgGroupWithFgGroupRolesMapper.class)
    public List<FgGroupRole> findFgGroupRoles(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_PARTY_GROUP f LEFT JOIN FG_GROUP f ON f.GROUP_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgGroupWithFgPartyGroupsMapper.class)
    public List<FgPartyGroup> findFgPartyGroups(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_USER_GROUP f LEFT JOIN FG_GROUP f ON f.GROUP_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgGroupWithFgUserGroupsMapper.class)
    public List<FgUserGroup> findFgUserGroups(@Bind("ID") Long ID);
}
