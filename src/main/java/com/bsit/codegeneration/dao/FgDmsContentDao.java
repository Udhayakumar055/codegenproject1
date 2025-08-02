package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgDmsContent;
import com.bsit.codegeneration.mapper.FgDmsContentMapper;
import com.bsit.codegeneration.record.FgDmsTag;
import com.bsit.codegeneration.mapper.FgDmsContentWithFgDmsTagMapper;
import com.bsit.codegeneration.mapper.FgDmsContentWithFgDmsTagsMapper;

@RegisterRowMapper(FgDmsContentMapper.class)
public interface FgDmsContentDao {

    @SqlQuery("SELECT * FROM FG_DMS_CONTENT")
    public List<FgDmsContent> findAll();

    @SqlQuery("SELECT * FROM FG_DMS_CONTENT WHERE ID = :ID")
    public Optional<FgDmsContent> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_DMS_CONTENT (ID, DMS_DOC_PATH, DMS_DOC_REFERENCE_ID, FILE_CONTENT, FILE_NAME, FILE_SIZE, FILE_TYPE, TITLE, DMS_EVENT_ID, DESCRIPTION, FILE_PURPOSE_CODE, DMS_REFERENCE, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY) VALUES (:ID, :DMS_DOC_PATH, :DMS_DOC_REFERENCE_ID, :FILE_CONTENT, :FILE_NAME, :FILE_SIZE, :FILE_TYPE, :TITLE, :DMS_EVENT_ID, :DESCRIPTION, :FILE_PURPOSE_CODE, :DMS_REFERENCE, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgDmsContent entity);

    @SqlUpdate("UPDATE FG_DMS_CONTENT SET ID = :ID, DMS_DOC_PATH = :DMS_DOC_PATH, DMS_DOC_REFERENCE_ID = :DMS_DOC_REFERENCE_ID, FILE_CONTENT = :FILE_CONTENT, FILE_NAME = :FILE_NAME, FILE_SIZE = :FILE_SIZE, FILE_TYPE = :FILE_TYPE, TITLE = :TITLE, DMS_EVENT_ID = :DMS_EVENT_ID, DESCRIPTION = :DESCRIPTION, FILE_PURPOSE_CODE = :FILE_PURPOSE_CODE, DMS_REFERENCE = :DMS_REFERENCE, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY WHERE ID = :ID")
    public int update(@BindBean() FgDmsContent entity);

    @SqlUpdate("DELETE FROM FG_DMS_CONTENT WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_DMS_CONTENT f LEFT JOIN FG_DMS_TAG f ON f.ID = f.DMS_CONTENT_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgDmsContentWithFgDmsTagMapper.class)
    public List<FgDmsTag> findWithFgDmsTag(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_DMS_TAG f LEFT JOIN FG_DMS_CONTENT f ON f.DMS_CONTENT_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgDmsContentWithFgDmsTagsMapper.class)
    public List<FgDmsTag> findFgDmsTags(@Bind("ID") Long ID);
}
