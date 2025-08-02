package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgDmsTag;
import com.bsit.codegeneration.mapper.FgDmsTagMapper;
import com.bsit.codegeneration.record.FgDmsContent;
import com.bsit.codegeneration.mapper.FgDmsTagWithFgDmsContentMapper;

@RegisterRowMapper(FgDmsTagMapper.class)
public interface FgDmsTagDao {

    @SqlQuery("SELECT * FROM FG_DMS_TAG")
    public List<FgDmsTag> findAll();

    @SqlQuery("SELECT * FROM FG_DMS_TAG WHERE ID = :ID")
    public Optional<FgDmsTag> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_DMS_TAG (ID, TAG_NAME, DMS_CONTENT_ID, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY) VALUES (:ID, :TAG_NAME, :DMS_CONTENT_ID, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgDmsTag entity);

    @SqlUpdate("UPDATE FG_DMS_TAG SET ID = :ID, TAG_NAME = :TAG_NAME, DMS_CONTENT_ID = :DMS_CONTENT_ID, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY WHERE ID = :ID")
    public int update(@BindBean() FgDmsTag entity);

    @SqlUpdate("DELETE FROM FG_DMS_TAG WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_DMS_TAG f JOIN FG_DMS_CONTENT f ON f.DMS_CONTENT_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgDmsTagWithFgDmsContentMapper.class)
    public FgDmsTag findWithFgDmsContent(@Bind("ID") Long ID);
}
