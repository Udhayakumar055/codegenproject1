package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.SpringSession;
import com.bsit.codegeneration.mapper.SpringSessionMapper;
import com.bsit.codegeneration.record.SpringSessionAttributes;
import com.bsit.codegeneration.mapper.SpringSessionWithSpringSessionAttributesMapper;
import com.bsit.codegeneration.mapper.SpringSessionWithSpringSessionAttributessMapper;

@RegisterRowMapper(SpringSessionMapper.class)
public interface SpringSessionDao {

    @SqlQuery("SELECT * FROM SPRING_SESSION")
    public List<SpringSession> findAll();

    @SqlQuery("SELECT * FROM SPRING_SESSION WHERE id = :id")
    public Optional<SpringSession> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO SPRING_SESSION (PRIMARY_ID, SESSION_ID, CREATION_TIME, LAST_ACCESS_TIME, MAX_INACTIVE_INTERVAL, EXPIRY_TIME, PRINCIPAL_NAME) VALUES (:PRIMARY_ID, :SESSION_ID, :CREATION_TIME, :LAST_ACCESS_TIME, :MAX_INACTIVE_INTERVAL, :EXPIRY_TIME, :PRINCIPAL_NAME)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() SpringSession entity);

    @SqlUpdate("UPDATE SPRING_SESSION SET PRIMARY_ID = :PRIMARY_ID, SESSION_ID = :SESSION_ID, CREATION_TIME = :CREATION_TIME, LAST_ACCESS_TIME = :LAST_ACCESS_TIME, MAX_INACTIVE_INTERVAL = :MAX_INACTIVE_INTERVAL, EXPIRY_TIME = :EXPIRY_TIME, PRINCIPAL_NAME = :PRINCIPAL_NAME WHERE id = :id")
    public int update(@BindBean() SpringSession entity);

    @SqlUpdate("DELETE FROM SPRING_SESSION WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT s.*, s.* FROM SPRING_SESSION s LEFT JOIN SPRING_SESSION_ATTRIBUTES s ON s.PRIMARY_ID = s.SESSION_PRIMARY_ID WHERE s.id = :id")
    @RegisterRowMapper(SpringSessionWithSpringSessionAttributesMapper.class)
    public List<SpringSessionAttributes> findWithSpringSessionAttributes(@Bind("id") Long id);

    @SqlQuery("SELECT s.* FROM SPRING_SESSION_ATTRIBUTES s LEFT JOIN SPRING_SESSION s ON s.SESSION_PRIMARY_ID = s.PRIMARY_ID WHERE s.PRIMARY_ID = :id")
    @RegisterRowMapper(SpringSessionWithSpringSessionAttributessMapper.class)
    public List<SpringSessionAttributes> findSpringSessionAttributess(@Bind("id") Long id);
}
