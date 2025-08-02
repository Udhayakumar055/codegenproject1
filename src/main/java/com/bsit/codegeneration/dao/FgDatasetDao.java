package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgDataset;
import com.bsit.codegeneration.mapper.FgDatasetMapper;

@RegisterRowMapper(FgDatasetMapper.class)
public interface FgDatasetDao {

    @SqlQuery("SELECT * FROM FG_DATASET")
    public List<FgDataset> findAll();

    @SqlQuery("SELECT * FROM FG_DATASET WHERE ID = :ID")
    public Optional<FgDataset> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_DATASET (ID, DATASOURCE_ID, CODE, NAME, MODEL_CODE, CONFIG, DESCRIPTION, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, UUID, MASTER_TEMPLATE, MASTER_CONTENT_HASH, IS_MASTER_VERSION, VERSION_ID) VALUES (:ID, :DATASOURCE_ID, :CODE, :NAME, :MODEL_CODE, :CONFIG, :DESCRIPTION, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :UUID, :MASTER_TEMPLATE, :MASTER_CONTENT_HASH, :IS_MASTER_VERSION, :VERSION_ID)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgDataset entity);

    @SqlUpdate("UPDATE FG_DATASET SET ID = :ID, DATASOURCE_ID = :DATASOURCE_ID, CODE = :CODE, NAME = :NAME, MODEL_CODE = :MODEL_CODE, CONFIG = :CONFIG, DESCRIPTION = :DESCRIPTION, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, UUID = :UUID, MASTER_TEMPLATE = :MASTER_TEMPLATE, MASTER_CONTENT_HASH = :MASTER_CONTENT_HASH, IS_MASTER_VERSION = :IS_MASTER_VERSION, VERSION_ID = :VERSION_ID WHERE ID = :ID")
    public int update(@BindBean() FgDataset entity);

    @SqlUpdate("DELETE FROM FG_DATASET WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);
}
