package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgUserGroup;
import com.bsit.codegeneration.mapper.FgUserGroupMapper;
import com.bsit.codegeneration.record.FgGroup;
import com.bsit.codegeneration.mapper.FgUserGroupWithFgGroupMapper;

@RegisterRowMapper(FgUserGroupMapper.class)
public interface FgUserGroupDao {

    @SqlQuery("SELECT * FROM FG_USER_GROUP")
    public List<FgUserGroup> findAll();

    @SqlQuery("SELECT * FROM FG_USER_GROUP WHERE ID = :ID")
    public Optional<FgUserGroup> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_USER_GROUP (ID, PARTY_CODE, USER_ID, GROUP_ID, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY) VALUES (:ID, :PARTY_CODE, :USER_ID, :GROUP_ID, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgUserGroup entity);

    @SqlUpdate("UPDATE FG_USER_GROUP SET ID = :ID, PARTY_CODE = :PARTY_CODE, USER_ID = :USER_ID, GROUP_ID = :GROUP_ID, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY WHERE ID = :ID")
    public int update(@BindBean() FgUserGroup entity);

    @SqlUpdate("DELETE FROM FG_USER_GROUP WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_USER_GROUP f JOIN FG_GROUP f ON f.GROUP_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgUserGroupWithFgGroupMapper.class)
    public FgUserGroup findWithFgGroup(@Bind("ID") Long ID);
}
