package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgSdkBatchSchema;
import com.bsit.codegeneration.mapper.FgSdkBatchSchemaMapper;

@RegisterRowMapper(FgSdkBatchSchemaMapper.class)
public interface FgSdkBatchSchemaDao {

    @SqlQuery("SELECT * FROM FG_SDK_BATCH_SCHEMA")
    public List<FgSdkBatchSchema> findAll();

    @SqlQuery("SELECT * FROM FG_SDK_BATCH_SCHEMA WHERE ID = :ID")
    public Optional<FgSdkBatchSchema> findById(@Bind("ID") String ID);

    @SqlUpdate("INSERT INTO FG_SDK_BATCH_SCHEMA (ID, REFERENCE_ID, APPLICANT_PARTY_CODE, APPLICANT_REF_ID, ISSUING_PARTY_CODE, TYPE_CODE, SUB_TYPE_CODE, ACTIVE_CODE, STAGE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, TEMPLATE, IS_TEMPLATE, NAME, ENTITY_TYPE) VALUES (:ID, :REFERENCE_ID, :APPLICANT_PARTY_CODE, :APPLICANT_REF_ID, :ISSUING_PARTY_CODE, :TYPE_CODE, :SUB_TYPE_CODE, :ACTIVE_CODE, :STAGE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :TEMPLATE, :IS_TEMPLATE, :NAME, :ENTITY_TYPE)")
    @GetGeneratedKeys()
    public String insert(@BindBean() FgSdkBatchSchema entity);

    @SqlUpdate("UPDATE FG_SDK_BATCH_SCHEMA SET ID = :ID, REFERENCE_ID = :REFERENCE_ID, APPLICANT_PARTY_CODE = :APPLICANT_PARTY_CODE, APPLICANT_REF_ID = :APPLICANT_REF_ID, ISSUING_PARTY_CODE = :ISSUING_PARTY_CODE, TYPE_CODE = :TYPE_CODE, SUB_TYPE_CODE = :SUB_TYPE_CODE, ACTIVE_CODE = :ACTIVE_CODE, STAGE_CODE = :STAGE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, TEMPLATE = :TEMPLATE, IS_TEMPLATE = :IS_TEMPLATE, NAME = :NAME, ENTITY_TYPE = :ENTITY_TYPE WHERE ID = :ID")
    public int update(@BindBean() FgSdkBatchSchema entity);

    @SqlUpdate("DELETE FROM FG_SDK_BATCH_SCHEMA WHERE ID = :ID")
    public int delete(@Bind("ID") String ID);
}
