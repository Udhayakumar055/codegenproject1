package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgPartyGroup;
import com.bsit.codegeneration.mapper.FgPartyGroupMapper;
import com.bsit.codegeneration.record.FgGroup;
import com.bsit.codegeneration.mapper.FgPartyGroupWithFgGroupMapper;

@RegisterRowMapper(FgPartyGroupMapper.class)
public interface FgPartyGroupDao {

    @SqlQuery("SELECT * FROM FG_PARTY_GROUP")
    public List<FgPartyGroup> findAll();

    @SqlQuery("SELECT * FROM FG_PARTY_GROUP WHERE ID = :ID")
    public Optional<FgPartyGroup> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_PARTY_GROUP (ID, PARTY_SUB_TYPE_CODE, PARTY_CODE, GROUP_ID, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, PARENT_PARTY_CODE, REFERENCE_ID, SUB_TYPE_CODE, TYPE_CODE) VALUES (:ID, :PARTY_SUB_TYPE_CODE, :PARTY_CODE, :GROUP_ID, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :PARENT_PARTY_CODE, :REFERENCE_ID, :SUB_TYPE_CODE, :TYPE_CODE)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgPartyGroup entity);

    @SqlUpdate("UPDATE FG_PARTY_GROUP SET ID = :ID, PARTY_SUB_TYPE_CODE = :PARTY_SUB_TYPE_CODE, PARTY_CODE = :PARTY_CODE, GROUP_ID = :GROUP_ID, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, PARENT_PARTY_CODE = :PARENT_PARTY_CODE, REFERENCE_ID = :REFERENCE_ID, SUB_TYPE_CODE = :SUB_TYPE_CODE, TYPE_CODE = :TYPE_CODE WHERE ID = :ID")
    public int update(@BindBean() FgPartyGroup entity);

    @SqlUpdate("DELETE FROM FG_PARTY_GROUP WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PARTY_GROUP f JOIN FG_GROUP f ON f.GROUP_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyGroupWithFgGroupMapper.class)
    public FgPartyGroup findWithFgGroup(@Bind("ID") Long ID);
}
