package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgRolePermission;
import com.bsit.codegeneration.mapper.FgRolePermissionMapper;
import com.bsit.codegeneration.record.FgPermission;
import com.bsit.codegeneration.mapper.FgRolePermissionWithFgPermissionMapper;

@RegisterRowMapper(FgRolePermissionMapper.class)
public interface FgRolePermissionDao {

    @SqlQuery("SELECT * FROM FG_ROLE_PERMISSION")
    public List<FgRolePermission> findAll();

    @SqlQuery("SELECT * FROM FG_ROLE_PERMISSION WHERE ID = :ID")
    public Optional<FgRolePermission> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_ROLE_PERMISSION (ID, PERMISSION_ID, ROLE_ID, ROLE_VERSION_ID, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_BY, LAST_UPDATED_ON, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY) VALUES (:ID, :PERMISSION_ID, :ROLE_ID, :ROLE_VERSION_ID, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_BY, :LAST_UPDATED_ON, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgRolePermission entity);

    @SqlUpdate("UPDATE FG_ROLE_PERMISSION SET ID = :ID, PERMISSION_ID = :PERMISSION_ID, ROLE_ID = :ROLE_ID, ROLE_VERSION_ID = :ROLE_VERSION_ID, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY WHERE ID = :ID")
    public int update(@BindBean() FgRolePermission entity);

    @SqlUpdate("DELETE FROM FG_ROLE_PERMISSION WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_ROLE_PERMISSION f JOIN FG_PERMISSION f ON f.PERMISSION_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgRolePermissionWithFgPermissionMapper.class)
    public FgRolePermission findWithFgPermission(@Bind("ID") Long ID);
}
