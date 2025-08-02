package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgDocumentTemplate;
import com.bsit.codegeneration.mapper.FgDocumentTemplateMapper;
import com.bsit.codegeneration.record.FgDocumentTemplateParty;
import com.bsit.codegeneration.mapper.FgDocumentTemplateWithFgDocumentTemplatePartyMapper;
import com.bsit.codegeneration.mapper.FgDocumentTemplateWithFgDocumentTemplatePartysMapper;

@RegisterRowMapper(FgDocumentTemplateMapper.class)
public interface FgDocumentTemplateDao {

    @SqlQuery("SELECT * FROM FG_DOCUMENT_TEMPLATE")
    public List<FgDocumentTemplate> findAll();

    @SqlQuery("SELECT * FROM FG_DOCUMENT_TEMPLATE WHERE ID = :ID")
    public Optional<FgDocumentTemplate> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_DOCUMENT_TEMPLATE (ID, REFERENCE_ID, NAME, TYPE_CODE, SUB_TYPE_CODE, IS_DEFAULT, PURPOSE_CODE, RENDER_TYPE_CODE, DESCRIPTION, TEMPLATE, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY) VALUES (:ID, :REFERENCE_ID, :NAME, :TYPE_CODE, :SUB_TYPE_CODE, :IS_DEFAULT, :PURPOSE_CODE, :RENDER_TYPE_CODE, :DESCRIPTION, :TEMPLATE, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgDocumentTemplate entity);

    @SqlUpdate("UPDATE FG_DOCUMENT_TEMPLATE SET ID = :ID, REFERENCE_ID = :REFERENCE_ID, NAME = :NAME, TYPE_CODE = :TYPE_CODE, SUB_TYPE_CODE = :SUB_TYPE_CODE, IS_DEFAULT = :IS_DEFAULT, PURPOSE_CODE = :PURPOSE_CODE, RENDER_TYPE_CODE = :RENDER_TYPE_CODE, DESCRIPTION = :DESCRIPTION, TEMPLATE = :TEMPLATE, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY WHERE ID = :ID")
    public int update(@BindBean() FgDocumentTemplate entity);

    @SqlUpdate("DELETE FROM FG_DOCUMENT_TEMPLATE WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_DOCUMENT_TEMPLATE f LEFT JOIN FG_DOCUMENT_TEMPLATE_PARTY f ON f.ID = f.DOCUMENT_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgDocumentTemplateWithFgDocumentTemplatePartyMapper.class)
    public List<FgDocumentTemplateParty> findWithFgDocumentTemplateParty(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_DOCUMENT_TEMPLATE_PARTY f LEFT JOIN FG_DOCUMENT_TEMPLATE f ON f.DOCUMENT_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgDocumentTemplateWithFgDocumentTemplatePartysMapper.class)
    public List<FgDocumentTemplateParty> findFgDocumentTemplatePartys(@Bind("ID") Long ID);
}
