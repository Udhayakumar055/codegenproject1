package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgLayoutTemplateColumns;
import com.bsit.codegeneration.mapper.FgLayoutTemplateColumnsMapper;

@RegisterRowMapper(FgLayoutTemplateColumnsMapper.class)
public interface FgLayoutTemplateColumnsDao {

    @SqlQuery("SELECT * FROM FG_LAYOUT_TEMPLATE_COLUMNS")
    public List<FgLayoutTemplateColumns> findAll();

    @SqlQuery("SELECT * FROM FG_LAYOUT_TEMPLATE_COLUMNS WHERE ID = :ID")
    public Optional<FgLayoutTemplateColumns> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_LAYOUT_TEMPLATE_COLUMNS (ID, NAME, TYPE_CODE, SUB_TYPE_CODE, DESCRIPTION, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, TEMPLATE_COLUMNS) VALUES (:ID, :NAME, :TYPE_CODE, :SUB_TYPE_CODE, :DESCRIPTION, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :TEMPLATE_COLUMNS)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgLayoutTemplateColumns entity);

    @SqlUpdate("UPDATE FG_LAYOUT_TEMPLATE_COLUMNS SET ID = :ID, NAME = :NAME, TYPE_CODE = :TYPE_CODE, SUB_TYPE_CODE = :SUB_TYPE_CODE, DESCRIPTION = :DESCRIPTION, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, TEMPLATE_COLUMNS = :TEMPLATE_COLUMNS WHERE ID = :ID")
    public int update(@BindBean() FgLayoutTemplateColumns entity);

    @SqlUpdate("DELETE FROM FG_LAYOUT_TEMPLATE_COLUMNS WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);
}
