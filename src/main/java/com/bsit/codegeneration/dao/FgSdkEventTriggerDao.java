package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgSdkEventTrigger;
import com.bsit.codegeneration.mapper.FgSdkEventTriggerMapper;

@RegisterRowMapper(FgSdkEventTriggerMapper.class)
public interface FgSdkEventTriggerDao {

    @SqlQuery("SELECT * FROM FG_SDK_EVENT_TRIGGER")
    public List<FgSdkEventTrigger> findAll();

    @SqlQuery("SELECT * FROM FG_SDK_EVENT_TRIGGER WHERE ID = :ID")
    public Optional<FgSdkEventTrigger> findById(@Bind("ID") String ID);

    @SqlUpdate("INSERT INTO FG_SDK_EVENT_TRIGGER (ID, REFERENCE_ID, APPLICANT_PARTY_CODE, APPLICANT_REF_ID, ISSUING_PARTY_CODE, TYPE_CODE, SUB_TYPE_CODE, ACTIVE_CODE, STAGE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, TEMPLATE, IS_TEMPLATE, NAME) VALUES (:ID, :REFERENCE_ID, :APPLICANT_PARTY_CODE, :APPLICANT_REF_ID, :ISSUING_PARTY_CODE, :TYPE_CODE, :SUB_TYPE_CODE, :ACTIVE_CODE, :STAGE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :TEMPLATE, :IS_TEMPLATE, :NAME)")
    @GetGeneratedKeys()
    public String insert(@BindBean() FgSdkEventTrigger entity);

    @SqlUpdate("UPDATE FG_SDK_EVENT_TRIGGER SET ID = :ID, REFERENCE_ID = :REFERENCE_ID, APPLICANT_PARTY_CODE = :APPLICANT_PARTY_CODE, APPLICANT_REF_ID = :APPLICANT_REF_ID, ISSUING_PARTY_CODE = :ISSUING_PARTY_CODE, TYPE_CODE = :TYPE_CODE, SUB_TYPE_CODE = :SUB_TYPE_CODE, ACTIVE_CODE = :ACTIVE_CODE, STAGE_CODE = :STAGE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, TEMPLATE = :TEMPLATE, IS_TEMPLATE = :IS_TEMPLATE, NAME = :NAME WHERE ID = :ID")
    public int update(@BindBean() FgSdkEventTrigger entity);

    @SqlUpdate("DELETE FROM FG_SDK_EVENT_TRIGGER WHERE ID = :ID")
    public int delete(@Bind("ID") String ID);
}
