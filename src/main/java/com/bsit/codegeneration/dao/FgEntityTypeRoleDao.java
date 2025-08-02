package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgEntityTypeRole;
import com.bsit.codegeneration.mapper.FgEntityTypeRoleMapper;

@RegisterRowMapper(FgEntityTypeRoleMapper.class)
public interface FgEntityTypeRoleDao {

    @SqlQuery("SELECT * FROM FG_ENTITY_TYPE_ROLE")
    public List<FgEntityTypeRole> findAll();

    @SqlQuery("SELECT * FROM FG_ENTITY_TYPE_ROLE WHERE ID = :ID")
    public Optional<FgEntityTypeRole> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_ENTITY_TYPE_ROLE (ID, ENTITY_TYPE_CODE, PARTY_TYPE_CODE, DESCRIPTION, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, ENTITY_SCOPE_CODE) VALUES (:ID, :ENTITY_TYPE_CODE, :PARTY_TYPE_CODE, :DESCRIPTION, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :ENTITY_SCOPE_CODE)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgEntityTypeRole entity);

    @SqlUpdate("UPDATE FG_ENTITY_TYPE_ROLE SET ID = :ID, ENTITY_TYPE_CODE = :ENTITY_TYPE_CODE, PARTY_TYPE_CODE = :PARTY_TYPE_CODE, DESCRIPTION = :DESCRIPTION, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, ENTITY_SCOPE_CODE = :ENTITY_SCOPE_CODE WHERE ID = :ID")
    public int update(@BindBean() FgEntityTypeRole entity);

    @SqlUpdate("DELETE FROM FG_ENTITY_TYPE_ROLE WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);
}
