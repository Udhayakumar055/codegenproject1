package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgBusinessCodeType;
import com.bsit.codegeneration.mapper.FgBusinessCodeTypeMapper;

@RegisterRowMapper(FgBusinessCodeTypeMapper.class)
public interface FgBusinessCodeTypeDao {

    @SqlQuery("SELECT * FROM FG_BUSINESS_CODE_TYPE")
    public List<FgBusinessCodeType> findAll();

    @SqlQuery("SELECT * FROM FG_BUSINESS_CODE_TYPE WHERE ID = :ID")
    public Optional<FgBusinessCodeType> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_BUSINESS_CODE_TYPE (ID, PARTY_ID, PARTY_VERSION_ID, CODE_TYPE, NAME, DESCRIPTION, ACTIVE_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, TAGS) VALUES (:ID, :PARTY_ID, :PARTY_VERSION_ID, :CODE_TYPE, :NAME, :DESCRIPTION, :ACTIVE_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :TAGS)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgBusinessCodeType entity);

    @SqlUpdate("UPDATE FG_BUSINESS_CODE_TYPE SET ID = :ID, PARTY_ID = :PARTY_ID, PARTY_VERSION_ID = :PARTY_VERSION_ID, CODE_TYPE = :CODE_TYPE, NAME = :NAME, DESCRIPTION = :DESCRIPTION, ACTIVE_CODE = :ACTIVE_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, TAGS = :TAGS WHERE ID = :ID")
    public int update(@BindBean() FgBusinessCodeType entity);

    @SqlUpdate("DELETE FROM FG_BUSINESS_CODE_TYPE WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);
}
