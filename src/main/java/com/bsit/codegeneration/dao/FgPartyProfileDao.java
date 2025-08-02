package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgPartyProfile;
import com.bsit.codegeneration.mapper.FgPartyProfileMapper;
import com.bsit.codegeneration.record.FgParty;
import com.bsit.codegeneration.mapper.FgPartyProfileWithFgPartyMapper;

@RegisterRowMapper(FgPartyProfileMapper.class)
public interface FgPartyProfileDao {

    @SqlQuery("SELECT * FROM FG_PARTY_PROFILE")
    public List<FgPartyProfile> findAll();

    @SqlQuery("SELECT * FROM FG_PARTY_PROFILE WHERE ID = :ID")
    public Optional<FgPartyProfile> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_PARTY_PROFILE (ID, ORG_ID, ORG_VERSION_ID, ORG_CODE, PROFILE_TYPE_CODE, PROFILE_TEXT, TEMPLATE, USER_ID, USER_VERSION_ID, STATUS_CODE, AUTH_STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY) VALUES (:ID, :ORG_ID, :ORG_VERSION_ID, :ORG_CODE, :PROFILE_TYPE_CODE, :PROFILE_TEXT, :TEMPLATE, :USER_ID, :USER_VERSION_ID, :STATUS_CODE, :AUTH_STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgPartyProfile entity);

    @SqlUpdate("UPDATE FG_PARTY_PROFILE SET ID = :ID, ORG_ID = :ORG_ID, ORG_VERSION_ID = :ORG_VERSION_ID, ORG_CODE = :ORG_CODE, PROFILE_TYPE_CODE = :PROFILE_TYPE_CODE, PROFILE_TEXT = :PROFILE_TEXT, TEMPLATE = :TEMPLATE, USER_ID = :USER_ID, USER_VERSION_ID = :USER_VERSION_ID, STATUS_CODE = :STATUS_CODE, AUTH_STATUS_CODE = :AUTH_STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY WHERE ID = :ID")
    public int update(@BindBean() FgPartyProfile entity);

    @SqlUpdate("DELETE FROM FG_PARTY_PROFILE WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PARTY_PROFILE f JOIN FG_PARTY f ON f.ORG_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyProfileWithFgPartyMapper.class)
    public FgPartyProfile findWithFgParty(@Bind("ID") Long ID);
}
