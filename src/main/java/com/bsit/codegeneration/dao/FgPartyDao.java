package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgParty;
import com.bsit.codegeneration.mapper.FgPartyMapper;
import com.bsit.codegeneration.record.FgPartyAddress;
import com.bsit.codegeneration.mapper.FgPartyWithFgPartyAddressMapper;
import com.bsit.codegeneration.record.FgPartyContact;
import com.bsit.codegeneration.mapper.FgPartyWithFgPartyContactMapper;
import com.bsit.codegeneration.record.FgPartyProfile;
import com.bsit.codegeneration.mapper.FgPartyWithFgPartyProfileMapper;
import com.bsit.codegeneration.record.FgPartyRelation;
import com.bsit.codegeneration.mapper.FgPartyWithFgPartyRelationMapper;
import com.bsit.codegeneration.record.FgPartyRole;
import com.bsit.codegeneration.mapper.FgPartyWithFgPartyRoleMapper;
import com.bsit.codegeneration.record.FgScheduleCode;
import com.bsit.codegeneration.mapper.FgPartyWithFgScheduleCodeMapper;
import com.bsit.codegeneration.record.FgUser;
import com.bsit.codegeneration.mapper.FgPartyWithFgUserMapper;
import com.bsit.codegeneration.mapper.FgPartyWithFgPartysMapper;
import com.bsit.codegeneration.record.FgBusinessCode;
import com.bsit.codegeneration.mapper.FgPartyWithFgBusinessCodesMapper;
import com.bsit.codegeneration.mapper.FgPartyWithFgPartyAddresssMapper;
import com.bsit.codegeneration.mapper.FgPartyWithFgPartyContactsMapper;
import com.bsit.codegeneration.mapper.FgPartyWithFgPartyProfilesMapper;
import com.bsit.codegeneration.mapper.FgPartyWithFgPartyRelationsMapper;
import com.bsit.codegeneration.mapper.FgPartyWithFgPartyRolesMapper;
import com.bsit.codegeneration.mapper.FgPartyWithFgScheduleCodesMapper;
import com.bsit.codegeneration.mapper.FgPartyWithFgUsersMapper;

@RegisterRowMapper(FgPartyMapper.class)
public interface FgPartyDao {

    @SqlQuery("SELECT * FROM FG_PARTY")
    public List<FgParty> findAll();

    @SqlQuery("SELECT * FROM FG_PARTY WHERE ID = :ID")
    public Optional<FgParty> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO FG_PARTY (ID, VERSION_ID, IS_MASTER_VERSION, ISO_CODE, LANGUAGE_CODE, NAME, TIME_ZONE_CODE, TYPE_CODE, SUB_TYPE_CODE, REFERENCE_ID, ABBV_NAME, CURRENCY_CODE, DESCRIPTION, CONFIG_STATUS_CODE, OWNER_PARTY_CODE, ADDL_CODE_01, ADDL_CODE_02, ADDL_CODE_03, ADDL_CODE_04, ADDL_CODE_05, ADDL_CODE_06, ADDL_CODE_07, ADDL_CODE_08, ADDL_CODE_09, ADDL_CODE_10, ADDL_CODE_11, ADDL_CODE_12, ADDL_CODE_13, ADDL_CODE_14, ADDL_CODE_15, ADDL_CODE_16, ADDL_CODE_17, ADDL_CODE_18, ADDL_CODE_19, ADDL_CODE_20, ACTIVE_CODE, STATUS_CODE, CREATED_ON, CREATED_BY, LAST_UPDATED_ON, LAST_UPDATED_BY, LAST_AUTHORISED_ON, LAST_AUTHORISED_BY, PROCESS_ID, UPLOAD_REF_ID, BRANCH_NAME, BRANCH_CODE, ATTACHMENT_ID, PARTY_SUB_TYPE_CODE, DEMOCRACY_TYPE_CODE, DEMOCRACY_SUB_TYPE_CODE, CONSTITUTION_TYPE_CODE, PARENT_PARTY_CODE, SYSTEM_SOURCE_CODE, EMP_CODE, TASK_REASON_CODE, TASK_REASON_TEXT, MASTER_TEMPLATE, TRANSACTION_TYPE, REG_STATUS, MIGRATION_STATUS_CODE, MIGRATION_SYS_CODE, MIGRATION_SYS_REF_CODE, MIGRATION_DATETIME, STAGE_CODE, BO_STATUS_CODE, BO_STATUS_REFERENCE, BO_STATUS_REASSON, BO_STATUS_MESSAGE, PORTAL_ENABLEMENT_STATUS_CODE, CHANNEL, CHANNEL_TYPE, TEMPLATE) VALUES (:ID, :VERSION_ID, :IS_MASTER_VERSION, :ISO_CODE, :LANGUAGE_CODE, :NAME, :TIME_ZONE_CODE, :TYPE_CODE, :SUB_TYPE_CODE, :REFERENCE_ID, :ABBV_NAME, :CURRENCY_CODE, :DESCRIPTION, :CONFIG_STATUS_CODE, :OWNER_PARTY_CODE, :ADDL_CODE_01, :ADDL_CODE_02, :ADDL_CODE_03, :ADDL_CODE_04, :ADDL_CODE_05, :ADDL_CODE_06, :ADDL_CODE_07, :ADDL_CODE_08, :ADDL_CODE_09, :ADDL_CODE_10, :ADDL_CODE_11, :ADDL_CODE_12, :ADDL_CODE_13, :ADDL_CODE_14, :ADDL_CODE_15, :ADDL_CODE_16, :ADDL_CODE_17, :ADDL_CODE_18, :ADDL_CODE_19, :ADDL_CODE_20, :ACTIVE_CODE, :STATUS_CODE, :CREATED_ON, :CREATED_BY, :LAST_UPDATED_ON, :LAST_UPDATED_BY, :LAST_AUTHORISED_ON, :LAST_AUTHORISED_BY, :PROCESS_ID, :UPLOAD_REF_ID, :BRANCH_NAME, :BRANCH_CODE, :ATTACHMENT_ID, :PARTY_SUB_TYPE_CODE, :DEMOCRACY_TYPE_CODE, :DEMOCRACY_SUB_TYPE_CODE, :CONSTITUTION_TYPE_CODE, :PARENT_PARTY_CODE, :SYSTEM_SOURCE_CODE, :EMP_CODE, :TASK_REASON_CODE, :TASK_REASON_TEXT, :MASTER_TEMPLATE, :TRANSACTION_TYPE, :REG_STATUS, :MIGRATION_STATUS_CODE, :MIGRATION_SYS_CODE, :MIGRATION_SYS_REF_CODE, :MIGRATION_DATETIME, :STAGE_CODE, :BO_STATUS_CODE, :BO_STATUS_REFERENCE, :BO_STATUS_REASSON, :BO_STATUS_MESSAGE, :PORTAL_ENABLEMENT_STATUS_CODE, :CHANNEL, :CHANNEL_TYPE, :TEMPLATE)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgParty entity);

    @SqlUpdate("UPDATE FG_PARTY SET ID = :ID, VERSION_ID = :VERSION_ID, IS_MASTER_VERSION = :IS_MASTER_VERSION, ISO_CODE = :ISO_CODE, LANGUAGE_CODE = :LANGUAGE_CODE, NAME = :NAME, TIME_ZONE_CODE = :TIME_ZONE_CODE, TYPE_CODE = :TYPE_CODE, SUB_TYPE_CODE = :SUB_TYPE_CODE, REFERENCE_ID = :REFERENCE_ID, ABBV_NAME = :ABBV_NAME, CURRENCY_CODE = :CURRENCY_CODE, DESCRIPTION = :DESCRIPTION, CONFIG_STATUS_CODE = :CONFIG_STATUS_CODE, OWNER_PARTY_CODE = :OWNER_PARTY_CODE, ADDL_CODE_01 = :ADDL_CODE_01, ADDL_CODE_02 = :ADDL_CODE_02, ADDL_CODE_03 = :ADDL_CODE_03, ADDL_CODE_04 = :ADDL_CODE_04, ADDL_CODE_05 = :ADDL_CODE_05, ADDL_CODE_06 = :ADDL_CODE_06, ADDL_CODE_07 = :ADDL_CODE_07, ADDL_CODE_08 = :ADDL_CODE_08, ADDL_CODE_09 = :ADDL_CODE_09, ADDL_CODE_10 = :ADDL_CODE_10, ADDL_CODE_11 = :ADDL_CODE_11, ADDL_CODE_12 = :ADDL_CODE_12, ADDL_CODE_13 = :ADDL_CODE_13, ADDL_CODE_14 = :ADDL_CODE_14, ADDL_CODE_15 = :ADDL_CODE_15, ADDL_CODE_16 = :ADDL_CODE_16, ADDL_CODE_17 = :ADDL_CODE_17, ADDL_CODE_18 = :ADDL_CODE_18, ADDL_CODE_19 = :ADDL_CODE_19, ADDL_CODE_20 = :ADDL_CODE_20, ACTIVE_CODE = :ACTIVE_CODE, STATUS_CODE = :STATUS_CODE, CREATED_ON = :CREATED_ON, CREATED_BY = :CREATED_BY, LAST_UPDATED_ON = :LAST_UPDATED_ON, LAST_UPDATED_BY = :LAST_UPDATED_BY, LAST_AUTHORISED_ON = :LAST_AUTHORISED_ON, LAST_AUTHORISED_BY = :LAST_AUTHORISED_BY, PROCESS_ID = :PROCESS_ID, UPLOAD_REF_ID = :UPLOAD_REF_ID, BRANCH_NAME = :BRANCH_NAME, BRANCH_CODE = :BRANCH_CODE, ATTACHMENT_ID = :ATTACHMENT_ID, PARTY_SUB_TYPE_CODE = :PARTY_SUB_TYPE_CODE, DEMOCRACY_TYPE_CODE = :DEMOCRACY_TYPE_CODE, DEMOCRACY_SUB_TYPE_CODE = :DEMOCRACY_SUB_TYPE_CODE, CONSTITUTION_TYPE_CODE = :CONSTITUTION_TYPE_CODE, PARENT_PARTY_CODE = :PARENT_PARTY_CODE, SYSTEM_SOURCE_CODE = :SYSTEM_SOURCE_CODE, EMP_CODE = :EMP_CODE, TASK_REASON_CODE = :TASK_REASON_CODE, TASK_REASON_TEXT = :TASK_REASON_TEXT, MASTER_TEMPLATE = :MASTER_TEMPLATE, TRANSACTION_TYPE = :TRANSACTION_TYPE, REG_STATUS = :REG_STATUS, MIGRATION_STATUS_CODE = :MIGRATION_STATUS_CODE, MIGRATION_SYS_CODE = :MIGRATION_SYS_CODE, MIGRATION_SYS_REF_CODE = :MIGRATION_SYS_REF_CODE, MIGRATION_DATETIME = :MIGRATION_DATETIME, STAGE_CODE = :STAGE_CODE, BO_STATUS_CODE = :BO_STATUS_CODE, BO_STATUS_REFERENCE = :BO_STATUS_REFERENCE, BO_STATUS_REASSON = :BO_STATUS_REASSON, BO_STATUS_MESSAGE = :BO_STATUS_MESSAGE, PORTAL_ENABLEMENT_STATUS_CODE = :PORTAL_ENABLEMENT_STATUS_CODE, CHANNEL = :CHANNEL, CHANNEL_TYPE = :CHANNEL_TYPE, TEMPLATE = :TEMPLATE WHERE ID = :ID")
    public int update(@BindBean() FgParty entity);

    @SqlUpdate("DELETE FROM FG_PARTY WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PARTY f LEFT JOIN FG_PARTY_ADDRESS f ON f.ID = f.PARTY_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgPartyAddressMapper.class)
    public List<FgPartyAddress> findWithFgPartyAddress(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PARTY f LEFT JOIN FG_PARTY_CONTACT f ON f.ID = f.PARTY_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgPartyContactMapper.class)
    public List<FgPartyContact> findWithFgPartyContact(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PARTY f LEFT JOIN FG_PARTY_PROFILE f ON f.ID = f.ORG_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgPartyProfileMapper.class)
    public List<FgPartyProfile> findWithFgPartyProfile(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PARTY f LEFT JOIN FG_PARTY_RELATION f ON f.ID = f.FROM_PARTY_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgPartyRelationMapper.class)
    public List<FgPartyRelation> findWithFgPartyRelation(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PARTY f LEFT JOIN FG_PARTY_ROLE f ON f.ID = f.PARTY_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgPartyRoleMapper.class)
    public List<FgPartyRole> findWithFgPartyRole(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PARTY f LEFT JOIN FG_SCHEDULE_CODE f ON f.ID = f.PARTY_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgScheduleCodeMapper.class)
    public List<FgScheduleCode> findWithFgScheduleCode(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PARTY f LEFT JOIN FG_USER f ON f.ID = f.PARTY_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgUserMapper.class)
    public List<FgUser> findWithFgUser(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.*, f.* FROM FG_PARTY f JOIN FG_PARTY_CONTACT f ON f.ID = f.PARTY_VERSION_ID JOIN FG_PARTY f ON f.VERSION_ID = f.VERSION_ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgPartysMapper.class)
    public List<FgParty> findWithFgPartys(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_BUSINESS_CODE f LEFT JOIN FG_PARTY f ON f.PARTY_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgBusinessCodesMapper.class)
    public List<FgBusinessCode> findFgBusinessCodes(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_PARTY_ADDRESS f LEFT JOIN FG_PARTY f ON f.PARTY_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgPartyAddresssMapper.class)
    public List<FgPartyAddress> findFgPartyAddresss(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_PARTY_CONTACT f LEFT JOIN FG_PARTY f ON f.PARTY_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgPartyContactsMapper.class)
    public List<FgPartyContact> findFgPartyContacts(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_PARTY_PROFILE f LEFT JOIN FG_PARTY f ON f.ORG_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgPartyProfilesMapper.class)
    public List<FgPartyProfile> findFgPartyProfiles(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_PARTY_RELATION f LEFT JOIN FG_PARTY f ON f.FROM_PARTY_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgPartyRelationsMapper.class)
    public List<FgPartyRelation> findFgPartyRelations(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_PARTY_ROLE f LEFT JOIN FG_PARTY f ON f.PARTY_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgPartyRolesMapper.class)
    public List<FgPartyRole> findFgPartyRoles(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_SCHEDULE_CODE f LEFT JOIN FG_PARTY f ON f.PARTY_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgScheduleCodesMapper.class)
    public List<FgScheduleCode> findFgScheduleCodes(@Bind("ID") Long ID);

    @SqlQuery("SELECT f.* FROM FG_USER f LEFT JOIN FG_PARTY f ON f.PARTY_ID = f.ID WHERE f.ID = :ID")
    @RegisterRowMapper(FgPartyWithFgUsersMapper.class)
    public List<FgUser> findFgUsers(@Bind("ID") Long ID);
}
