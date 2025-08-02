package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgPermission;
import com.bsit.codegeneration.mapper.FgPermissionMapper;
import com.bsit.codegeneration.record.FgRolePermission;
import com.bsit.codegeneration.mapper.FgPermissionWithFgRolePermissionMapper;
import com.bsit.codegeneration.record.FgGroup;
import com.bsit.codegeneration.mapper.FgPermissionWithFgGroupsMapper;
import com.bsit.codegeneration.record.FgGroupPermission;
import com.bsit.codegeneration.mapper.FgPermissionWithFgGroupPermissionsMapper;
import com.bsit.codegeneration.mapper.FgPermissionWithFgRolePermissionsMapper;

@RegisterRowMapper(FgPermissionMapper.class)
public interface FgPermissionDao {

    @SqlQuery("SELECT * FROM FG_PERMISSION")
    public List<FgPermission> findAll();

    @SqlQuery("SELECT * FROM FG_PERMISSION WHERE ID = :ID")
    public Optional<FgPermission> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_PERMISSION (ID, CLASS_CODE, FIELD_CODE, TYPE_CODE, CATEGORY_CODE, SUB_TYPE_CODE, OPERATION_CODE, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY) VALUES (:ID, :CLASS_CODE, :FIELD_CODE, :TYPE_CODE, :CATEGORY_CODE, :SUB_TYPE_CODE, :OPERATION_CODE, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgPermission entity);

    @SqlUpdate("UPDATE FG_PERMISSION SET ID = :ID, CLASS_CODE = :CLASS_CODE, FIELD_CODE = :FIELD_CODE, TYPE_CODE = :TYPE_CODE, CATEGORY_CODE = :CATEGORY_CODE, SUB_TYPE_CODE = :SUB_TYPE_CODE, OPERATION_CODE = :OPERATION_CODE, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY WHERE ID = :ID")
    public int update(@BindBean() FgPermission entity);

    @SqlUpdate("DELETE FROM FG_PERMISSION WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PERMISSION f LEFT JOIN FG_ROLE_PERMISSION f ON f.ID = f.PERMISSION_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPermissionWithFgRolePermissionMapper.class)
    public List<FgRolePermission> findWithFgRolePermission(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PERMISSION f JOIN FG_GROUP_PERMISSION f ON f.ID = f.GROUP_ID JOIN FG_GROUP f ON f.ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPermissionWithFgGroupsMapper.class)
    public List<FgGroup> findWithFgGroups(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_GROUP_PERMISSION f LEFT JOIN FG_PERMISSION f ON f.PERMISSION_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPermissionWithFgGroupPermissionsMapper.class)
    public List<FgGroupPermission> findFgGroupPermissions(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_ROLE_PERMISSION f LEFT JOIN FG_PERMISSION f ON f.PERMISSION_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPermissionWithFgRolePermissionsMapper.class)
    public List<FgRolePermission> findFgRolePermissions(@Bind("ID") Long ID);
}
