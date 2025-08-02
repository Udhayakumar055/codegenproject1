package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgTdMaturityMaster;
import com.bsit.codegeneration.mapper.FgTdMaturityMasterMapper;

@RegisterRowMapper(FgTdMaturityMasterMapper.class)
public interface FgTdMaturityMasterDao {

    @SqlQuery("SELECT * FROM FG_TD_MATURITY_MASTER")
    public List<FgTdMaturityMaster> findAll();

    @SqlQuery("SELECT * FROM FG_TD_MATURITY_MASTER WHERE ID = :ID")
    public Optional<FgTdMaturityMaster> findById(@Bind("ID") String ID);

    @SqlUpdate("INSERT INTO FG_TD_MATURITY_MASTER (ID, REFERENCE_ID, TYPE_CODE, SUB_TYPE_CODE, ACTIVE_CODE, STAGE_CODE, STATUS_CODE, PROCESS_ID, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, TEMPLATE, APPLICANT_PARTY, FULFILLMENT_PARTY, IS_TEMPLATE, MATURITY_CODE, MATURITY_VALUE, MATURITY_DESCRIPTION, ORIGIN) VALUES (:ID, :REFERENCE_ID, :TYPE_CODE, :SUB_TYPE_CODE, :ACTIVE_CODE, :STAGE_CODE, :STATUS_CODE, :PROCESS_ID, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :TEMPLATE, :APPLICANT_PARTY, :FULFILLMENT_PARTY, :IS_TEMPLATE, :MATURITY_CODE, :MATURITY_VALUE, :MATURITY_DESCRIPTION, :ORIGIN)")
    @GetGeneratedKeys()
    public String insert(@BindBean() FgTdMaturityMaster entity);

    @SqlUpdate("UPDATE FG_TD_MATURITY_MASTER SET ID = :ID, REFERENCE_ID = :REFERENCE_ID, TYPE_CODE = :TYPE_CODE, SUB_TYPE_CODE = :SUB_TYPE_CODE, ACTIVE_CODE = :ACTIVE_CODE, STAGE_CODE = :STAGE_CODE, STATUS_CODE = :STATUS_CODE, PROCESS_ID = :PROCESS_ID, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, TEMPLATE = :TEMPLATE, APPLICANT_PARTY = :APPLICANT_PARTY, FULFILLMENT_PARTY = :FULFILLMENT_PARTY, IS_TEMPLATE = :IS_TEMPLATE, MATURITY_CODE = :MATURITY_CODE, MATURITY_VALUE = :MATURITY_VALUE, MATURITY_DESCRIPTION = :MATURITY_DESCRIPTION, ORIGIN = :ORIGIN WHERE ID = :ID")
    public int update(@BindBean() FgTdMaturityMaster entity);

    @SqlUpdate("DELETE FROM FG_TD_MATURITY_MASTER WHERE ID = :ID")
    public int delete(@Bind("ID") String ID);
}
