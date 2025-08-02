package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgTrdAccountsView;
import com.bsit.codegeneration.mapper.FgTrdAccountsViewMapper;

@RegisterRowMapper(FgTrdAccountsViewMapper.class)
public interface FgTrdAccountsViewDao {

    @SqlQuery("SELECT * FROM FG_TRD_ACCOUNTS_VIEW")
    public List<FgTrdAccountsView> findAll();

    @SqlQuery("SELECT * FROM FG_TRD_ACCOUNTS_VIEW WHERE ID = :ID")
    public Optional<FgTrdAccountsView> findById(@Bind("ID") String ID);

    @SqlUpdate("INSERT INTO FG_TRD_ACCOUNTS_VIEW (ID, REFERENCE_ID, TYPE_CODE, SUB_TYPE_CODE, ACTIVE_CODE, STAGE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, TEMPLATE, IS_TEMPLATE, ACC_NO, CUR_CODE, IN_ACC_CUR, DSP_AMT, EQU_DSP_AMT, APPLICANT_PARTY) VALUES (:ID, :REFERENCE_ID, :TYPE_CODE, :SUB_TYPE_CODE, :ACTIVE_CODE, :STAGE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :TEMPLATE, :IS_TEMPLATE, :ACC_NO, :CUR_CODE, :IN_ACC_CUR, :DSP_AMT, :EQU_DSP_AMT, :APPLICANT_PARTY)")
    @GetGeneratedKeys()
    public String insert(@BindBean() FgTrdAccountsView entity);

    @SqlUpdate("UPDATE FG_TRD_ACCOUNTS_VIEW SET ID = :ID, REFERENCE_ID = :REFERENCE_ID, TYPE_CODE = :TYPE_CODE, SUB_TYPE_CODE = :SUB_TYPE_CODE, ACTIVE_CODE = :ACTIVE_CODE, STAGE_CODE = :STAGE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, TEMPLATE = :TEMPLATE, IS_TEMPLATE = :IS_TEMPLATE, ACC_NO = :ACC_NO, CUR_CODE = :CUR_CODE, IN_ACC_CUR = :IN_ACC_CUR, DSP_AMT = :DSP_AMT, EQU_DSP_AMT = :EQU_DSP_AMT, APPLICANT_PARTY = :APPLICANT_PARTY WHERE ID = :ID")
    public int update(@BindBean() FgTrdAccountsView entity);

    @SqlUpdate("DELETE FROM FG_TRD_ACCOUNTS_VIEW WHERE ID = :ID")
    public int delete(@Bind("ID") String ID);
}
