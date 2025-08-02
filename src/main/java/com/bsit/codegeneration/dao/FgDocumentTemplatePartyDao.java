package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgDocumentTemplateParty;
import com.bsit.codegeneration.mapper.FgDocumentTemplatePartyMapper;
import com.bsit.codegeneration.record.FgDocumentTemplate;
import com.bsit.codegeneration.mapper.FgDocumentTemplatePartyWithFgDocumentTemplateMapper;

@RegisterRowMapper(FgDocumentTemplatePartyMapper.class)
public interface FgDocumentTemplatePartyDao {

    @SqlQuery("SELECT * FROM FG_DOCUMENT_TEMPLATE_PARTY")
    public List<FgDocumentTemplateParty> findAll();

    @SqlQuery("SELECT * FROM FG_DOCUMENT_TEMPLATE_PARTY WHERE ID = :ID")
    public Optional<FgDocumentTemplateParty> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_DOCUMENT_TEMPLATE_PARTY (ID, PARTY_ID, PARTY_VERSION_ID, DOCUMENT_ID, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY) VALUES (:ID, :PARTY_ID, :PARTY_VERSION_ID, :DOCUMENT_ID, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgDocumentTemplateParty entity);

    @SqlUpdate("UPDATE FG_DOCUMENT_TEMPLATE_PARTY SET ID = :ID, PARTY_ID = :PARTY_ID, PARTY_VERSION_ID = :PARTY_VERSION_ID, DOCUMENT_ID = :DOCUMENT_ID, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY WHERE ID = :ID")
    public int update(@BindBean() FgDocumentTemplateParty entity);

    @SqlUpdate("DELETE FROM FG_DOCUMENT_TEMPLATE_PARTY WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_DOCUMENT_TEMPLATE_PARTY f JOIN FG_DOCUMENT_TEMPLATE f ON f.DOCUMENT_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgDocumentTemplatePartyWithFgDocumentTemplateMapper.class)
    public FgDocumentTemplateParty findWithFgDocumentTemplate(@Bind("ID") Long ID);
}
