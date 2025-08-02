package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgPartyRole;
import com.bsit.codegeneration.mapper.FgPartyRoleMapper;
import com.bsit.codegeneration.record.FgParty;
import com.bsit.codegeneration.mapper.FgPartyRoleWithFgPartyMapper;
import com.bsit.codegeneration.record.FgRole;
import com.bsit.codegeneration.mapper.FgPartyRoleWithFgRoleMapper;

@RegisterRowMapper(FgPartyRoleMapper.class)
public interface FgPartyRoleDao {

    @SqlQuery("SELECT * FROM FG_PARTY_ROLE")
    public List<FgPartyRole> findAll();

    @SqlQuery("SELECT * FROM FG_PARTY_ROLE WHERE ID = :ID")
    public Optional<FgPartyRole> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_PARTY_ROLE (ID, PARTY_ID, PARTY_VERSION_ID, ROLE_ID, ROLE_VERSION_ID, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_BY, LAST_AUTHORISED_ON) VALUES (:ID, :PARTY_ID, :PARTY_VERSION_ID, :ROLE_ID, :ROLE_VERSION_ID, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_BY, :LAST_AUTHORISED_ON)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgPartyRole entity);

    @SqlUpdate("UPDATE FG_PARTY_ROLE SET ID = :ID, PARTY_ID = :PARTY_ID, PARTY_VERSION_ID = :PARTY_VERSION_ID, ROLE_ID = :ROLE_ID, ROLE_VERSION_ID = :ROLE_VERSION_ID, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON WHERE ID = :ID")
    public int update(@BindBean() FgPartyRole entity);

    @SqlUpdate("DELETE FROM FG_PARTY_ROLE WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PARTY_ROLE f JOIN FG_PARTY f ON f.PARTY_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyRoleWithFgPartyMapper.class)
    public FgPartyRole findWithFgParty(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PARTY_ROLE f JOIN FG_ROLE f ON f.ROLE_VERSION_ID = f.VERSION_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyRoleWithFgRoleMapper.class)
    public FgPartyRole findWithFgRole(@Bind("ID") Long ID);
}
