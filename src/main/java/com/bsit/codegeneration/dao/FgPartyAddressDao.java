package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgPartyAddress;
import com.bsit.codegeneration.mapper.FgPartyAddressMapper;
import com.bsit.codegeneration.record.FgAddress;
import com.bsit.codegeneration.mapper.FgPartyAddressWithFgAddressMapper;
import com.bsit.codegeneration.record.FgParty;
import com.bsit.codegeneration.mapper.FgPartyAddressWithFgPartyMapper;

@RegisterRowMapper(FgPartyAddressMapper.class)
public interface FgPartyAddressDao {

    @SqlQuery("SELECT * FROM FG_PARTY_ADDRESS")
    public List<FgPartyAddress> findAll();

    @SqlQuery("SELECT * FROM FG_PARTY_ADDRESS WHERE ID = :ID")
    public Optional<FgPartyAddress> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_PARTY_ADDRESS (ID, PURPOSE_CODE, ADDRESS_ID, PARTY_ID, PARTY_VERSION_ID, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY) VALUES (:ID, :PURPOSE_CODE, :ADDRESS_ID, :PARTY_ID, :PARTY_VERSION_ID, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgPartyAddress entity);

    @SqlUpdate("UPDATE FG_PARTY_ADDRESS SET ID = :ID, PURPOSE_CODE = :PURPOSE_CODE, ADDRESS_ID = :ADDRESS_ID, PARTY_ID = :PARTY_ID, PARTY_VERSION_ID = :PARTY_VERSION_ID, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY WHERE ID = :ID")
    public int update(@BindBean() FgPartyAddress entity);

    @SqlUpdate("DELETE FROM FG_PARTY_ADDRESS WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PARTY_ADDRESS f JOIN FG_ADDRESS f ON f.ADDRESS_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyAddressWithFgAddressMapper.class)
    public FgPartyAddress findWithFgAddress(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PARTY_ADDRESS f JOIN FG_PARTY f ON f.PARTY_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyAddressWithFgPartyMapper.class)
    public FgPartyAddress findWithFgParty(@Bind("ID") Long ID);
}
