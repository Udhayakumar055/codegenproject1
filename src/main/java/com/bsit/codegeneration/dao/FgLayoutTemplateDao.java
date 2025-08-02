package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgLayoutTemplate;
import com.bsit.codegeneration.mapper.FgLayoutTemplateMapper;
import com.bsit.codegeneration.mapper.FgLayoutTemplateWithFgLayoutTemplatesMapper;
import com.bsit.codegeneration.record.FgLayoutParty;
import com.bsit.codegeneration.mapper.FgLayoutTemplateWithFgLayoutPartysMapper;

@RegisterRowMapper(FgLayoutTemplateMapper.class)
public interface FgLayoutTemplateDao {

    @SqlQuery("SELECT * FROM FG_LAYOUT_TEMPLATE")
    public List<FgLayoutTemplate> findAll();

    @SqlQuery("SELECT * FROM FG_LAYOUT_TEMPLATE WHERE ID = :ID")
    public Optional<FgLayoutTemplate> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_LAYOUT_TEMPLATE (ID, FILE_EXTENSION, FILE_TYPE, NAME, TEMPLATE, TYPE_CODE, SUB_TYPE_CODE, DESCRIPTION, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, PROCESS_ID, REFERENCE_ID, CATEGORY, CONTENT, UUID, CATEGORY_TYPE, CATEGORY_SUB_TYPE, TAGS, VERSION_ID, IS_MASTER_VERSION, STAGE_CODE, APPLICANT_PARTY_CODE, DEVICE_TYPE, VERSION_NO, MASTER_CONTENT_HASH, TEMPLATE_HASH, MASTER_TEMPLATE) VALUES (:ID, :FILE_EXTENSION, :FILE_TYPE, :NAME, :TEMPLATE, :TYPE_CODE, :SUB_TYPE_CODE, :DESCRIPTION, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :PROCESS_ID, :REFERENCE_ID, :CATEGORY, :CONTENT, :UUID, :CATEGORY_TYPE, :CATEGORY_SUB_TYPE, :TAGS, :VERSION_ID, :IS_MASTER_VERSION, :STAGE_CODE, :APPLICANT_PARTY_CODE, :DEVICE_TYPE, :VERSION_NO, :MASTER_CONTENT_HASH, :TEMPLATE_HASH, :MASTER_TEMPLATE)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgLayoutTemplate entity);

    @SqlUpdate("UPDATE FG_LAYOUT_TEMPLATE SET ID = :ID, FILE_EXTENSION = :FILE_EXTENSION, FILE_TYPE = :FILE_TYPE, NAME = :NAME, TEMPLATE = :TEMPLATE, TYPE_CODE = :TYPE_CODE, SUB_TYPE_CODE = :SUB_TYPE_CODE, DESCRIPTION = :DESCRIPTION, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, PROCESS_ID = :PROCESS_ID, REFERENCE_ID = :REFERENCE_ID, CATEGORY = :CATEGORY, CONTENT = :CONTENT, UUID = :UUID, CATEGORY_TYPE = :CATEGORY_TYPE, CATEGORY_SUB_TYPE = :CATEGORY_SUB_TYPE, TAGS = :TAGS, VERSION_ID = :VERSION_ID, IS_MASTER_VERSION = :IS_MASTER_VERSION, STAGE_CODE = :STAGE_CODE, APPLICANT_PARTY_CODE = :APPLICANT_PARTY_CODE, DEVICE_TYPE = :DEVICE_TYPE, VERSION_NO = :VERSION_NO, MASTER_CONTENT_HASH = :MASTER_CONTENT_HASH, TEMPLATE_HASH = :TEMPLATE_HASH, MASTER_TEMPLATE = :MASTER_TEMPLATE WHERE ID = :ID")
    public int update(@BindBean() FgLayoutTemplate entity);

    @SqlUpdate("DELETE FROM FG_LAYOUT_TEMPLATE WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_LAYOUT_TEMPLATE f JOIN FG_LAYOUT_PARTY f ON f.ID = f.LAYOUT_VERSION_ID JOIN FG_LAYOUT_TEMPLATE f ON f.VERSION_ID = f.VERSION_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgLayoutTemplateWithFgLayoutTemplatesMapper.class)
    public List<FgLayoutTemplate> findWithFgLayoutTemplates(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_LAYOUT_PARTY f LEFT JOIN FG_LAYOUT_TEMPLATE f ON f.LAYOUT_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgLayoutTemplateWithFgLayoutPartysMapper.class)
    public List<FgLayoutParty> findFgLayoutPartys(@Bind("ID") Long ID);
}
