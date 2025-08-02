package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgPurposeCodeMaster;
import com.bsit.codegeneration.mapper.FgPurposeCodeMasterMapper;

@RegisterRowMapper(FgPurposeCodeMasterMapper.class)
public interface FgPurposeCodeMasterDao {

    @SqlQuery("SELECT * FROM FG_PURPOSE_CODE_MASTER")
    public List<FgPurposeCodeMaster> findAll();

    @SqlQuery("SELECT * FROM FG_PURPOSE_CODE_MASTER WHERE ID = :ID")
    public Optional<FgPurposeCodeMaster> findById(@Bind("ID") String ID);

    @SqlUpdate("INSERT INTO FG_PURPOSE_CODE_MASTER (ID, REFERENCE_ID, TYPE_CODE, SUB_TYPE_CODE, ACTIVE_CODE, STAGE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, TEMPLATE, IS_TEMPLATE, PURPOSE_CODE, DESCRIPTION, TYPE, PRODUCT_CODE, MT103, MT202, MT103_202, REQ_TYPE) VALUES (:ID, :REFERENCE_ID, :TYPE_CODE, :SUB_TYPE_CODE, :ACTIVE_CODE, :STAGE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :TEMPLATE, :IS_TEMPLATE, :PURPOSE_CODE, :DESCRIPTION, :TYPE, :PRODUCT_CODE, :MT103, :MT202, :MT103_202, :REQ_TYPE)")
    @GetGeneratedKeys()
    public String insert(@BindBean() FgPurposeCodeMaster entity);

    @SqlUpdate("UPDATE FG_PURPOSE_CODE_MASTER SET ID = :ID, REFERENCE_ID = :REFERENCE_ID, TYPE_CODE = :TYPE_CODE, SUB_TYPE_CODE = :SUB_TYPE_CODE, ACTIVE_CODE = :ACTIVE_CODE, STAGE_CODE = :STAGE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, TEMPLATE = :TEMPLATE, IS_TEMPLATE = :IS_TEMPLATE, PURPOSE_CODE = :PURPOSE_CODE, DESCRIPTION = :DESCRIPTION, TYPE = :TYPE, PRODUCT_CODE = :PRODUCT_CODE, MT103 = :MT103, MT202 = :MT202, MT103_202 = :MT103_202, REQ_TYPE = :REQ_TYPE WHERE ID = :ID")
    public int update(@BindBean() FgPurposeCodeMaster entity);

    @SqlUpdate("DELETE FROM FG_PURPOSE_CODE_MASTER WHERE ID = :ID")
    public int delete(@Bind("ID") String ID);
}
