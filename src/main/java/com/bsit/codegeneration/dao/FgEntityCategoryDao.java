package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgEntityCategory;
import com.bsit.codegeneration.mapper.FgEntityCategoryMapper;

@RegisterRowMapper(FgEntityCategoryMapper.class)
public interface FgEntityCategoryDao {

    @SqlQuery("SELECT * FROM FG_ENTITY_CATEGORY")
    public List<FgEntityCategory> findAll();

    @SqlQuery("SELECT * FROM FG_ENTITY_CATEGORY WHERE ID = :ID")
    public Optional<FgEntityCategory> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_ENTITY_CATEGORY (ID, CODE, CONFIG_STATUS_CODE, NAME, PARENT_CATEGORY_CODE, DESCRIPTION, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY) VALUES (:ID, :CODE, :CONFIG_STATUS_CODE, :NAME, :PARENT_CATEGORY_CODE, :DESCRIPTION, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgEntityCategory entity);

    @SqlUpdate("UPDATE FG_ENTITY_CATEGORY SET ID = :ID, CODE = :CODE, CONFIG_STATUS_CODE = :CONFIG_STATUS_CODE, NAME = :NAME, PARENT_CATEGORY_CODE = :PARENT_CATEGORY_CODE, DESCRIPTION = :DESCRIPTION, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY WHERE ID = :ID")
    public int update(@BindBean() FgEntityCategory entity);

    @SqlUpdate("DELETE FROM FG_ENTITY_CATEGORY WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);
}
