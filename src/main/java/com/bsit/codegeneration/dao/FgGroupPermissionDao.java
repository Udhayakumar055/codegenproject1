package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgGroupPermission;
import com.bsit.codegeneration.mapper.FgGroupPermissionMapper;
import com.bsit.codegeneration.record.FgGroup;
import com.bsit.codegeneration.mapper.FgGroupPermissionWithFgGroupMapper;
import com.bsit.codegeneration.record.FgPermission;
import com.bsit.codegeneration.mapper.FgGroupPermissionWithFgPermissionMapper;

@RegisterRowMapper(FgGroupPermissionMapper.class)
public interface FgGroupPermissionDao {

    @SqlQuery("SELECT * FROM FG_GROUP_PERMISSION")
    public List<FgGroupPermission> findAll();

    @SqlQuery("SELECT * FROM FG_GROUP_PERMISSION WHERE ID = :ID")
    public Optional<FgGroupPermission> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_GROUP_PERMISSION (ID, PERMISSION_ID, GROUP_ID, GROUP_VERSION_ID, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_BY, LAST_UPDATED_ON, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY) VALUES (:ID, :PERMISSION_ID, :GROUP_ID, :GROUP_VERSION_ID, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_BY, :LAST_UPDATED_ON, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgGroupPermission entity);

    @SqlUpdate("UPDATE FG_GROUP_PERMISSION SET ID = :ID, PERMISSION_ID = :PERMISSION_ID, GROUP_ID = :GROUP_ID, GROUP_VERSION_ID = :GROUP_VERSION_ID, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY WHERE ID = :ID")
    public int update(@BindBean() FgGroupPermission entity);

    @SqlUpdate("DELETE FROM FG_GROUP_PERMISSION WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_GROUP_PERMISSION f JOIN FG_GROUP f ON f.GROUP_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgGroupPermissionWithFgGroupMapper.class)
    public FgGroupPermission findWithFgGroup(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_GROUP_PERMISSION f JOIN FG_PERMISSION f ON f.PERMISSION_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgGroupPermissionWithFgPermissionMapper.class)
    public FgGroupPermission findWithFgPermission(@Bind("ID") Long ID);
}
