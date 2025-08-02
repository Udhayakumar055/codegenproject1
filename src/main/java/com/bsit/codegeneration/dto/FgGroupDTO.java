package com.bsit.codegeneration.dto;

import java.util.List;

public class FgGroupDTO {

    private FgGroupPermissionDTO group;

    private FgPermissionDTO permission;

    private Long ID;

    private String name;

    private String description;

    private String activeCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private String code;

    private String typeCode;

    private String subTypeCode;

    private String partyTypeCode;

    private String referenceID;

    private String configStatusCode;

    private String orgTypeCode;

    private String orgCode;

    private List<FgGroupPermissionDTO> fgGroupPermissionList;

    private List<FgGroupRoleDTO> fgGroupRoleList;

    private List<FgPartyGroupDTO> fgPartyGroupList;

    private List<FgUserGroupDTO> fgUserGroupList;

    public FgGroupPermissionDTO getGroup() {
        return group;
    }

    public void setGroup(FgGroupPermissionDTO group) {
        this.group = group;
    }

    public FgPermissionDTO getPermission() {
        return permission;
    }

    public void setPermission(FgPermissionDTO permission) {
        this.permission = permission;
    }

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getActiveCode() {
        return activeCode;
    }

    public void setActiveCode(String activeCode) {
        this.activeCode = activeCode;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(String createdOn) {
        this.createdOn = createdOn;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public String getLastUpdatedOn() {
        return lastUpdatedOn;
    }

    public void setLastUpdatedOn(String lastUpdatedOn) {
        this.lastUpdatedOn = lastUpdatedOn;
    }

    public Long getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    public void setLastUpdatedBy(Long lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy;
    }

    public String getLastAuthorisedOn() {
        return lastAuthorisedOn;
    }

    public void setLastAuthorisedOn(String lastAuthorisedOn) {
        this.lastAuthorisedOn = lastAuthorisedOn;
    }

    public Long getLastAuthorisedBy() {
        return lastAuthorisedBy;
    }

    public void setLastAuthorisedBy(Long lastAuthorisedBy) {
        this.lastAuthorisedBy = lastAuthorisedBy;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTypeCode() {
        return typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public String getSubTypeCode() {
        return subTypeCode;
    }

    public void setSubTypeCode(String subTypeCode) {
        this.subTypeCode = subTypeCode;
    }

    public String getPartyTypeCode() {
        return partyTypeCode;
    }

    public void setPartyTypeCode(String partyTypeCode) {
        this.partyTypeCode = partyTypeCode;
    }

    public String getReferenceID() {
        return referenceID;
    }

    public void setReferenceID(String referenceID) {
        this.referenceID = referenceID;
    }

    public String getConfigStatusCode() {
        return configStatusCode;
    }

    public void setConfigStatusCode(String configStatusCode) {
        this.configStatusCode = configStatusCode;
    }

    public String getOrgTypeCode() {
        return orgTypeCode;
    }

    public void setOrgTypeCode(String orgTypeCode) {
        this.orgTypeCode = orgTypeCode;
    }

    public String getOrgCode() {
        return orgCode;
    }

    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }

    public List<FgGroupPermissionDTO> getFgGroupPermissionList() {
        return fgGroupPermissionList;
    }

    public void setFgGroupPermissionList(List<FgGroupPermissionDTO> fgGroupPermissionList) {
        this.fgGroupPermissionList = fgGroupPermissionList;
    }

    public List<FgGroupRoleDTO> getFgGroupRoleList() {
        return fgGroupRoleList;
    }

    public void setFgGroupRoleList(List<FgGroupRoleDTO> fgGroupRoleList) {
        this.fgGroupRoleList = fgGroupRoleList;
    }

    public List<FgPartyGroupDTO> getFgPartyGroupList() {
        return fgPartyGroupList;
    }

    public void setFgPartyGroupList(List<FgPartyGroupDTO> fgPartyGroupList) {
        this.fgPartyGroupList = fgPartyGroupList;
    }

    public List<FgUserGroupDTO> getFgUserGroupList() {
        return fgUserGroupList;
    }

    public void setFgUserGroupList(List<FgUserGroupDTO> fgUserGroupList) {
        this.fgUserGroupList = fgUserGroupList;
    }

    public static class Builder {

        private FgGroupDTO instance = new FgGroupDTO();;

        public Builder group(FgGroupPermissionDTO group) {
            instance.setGroup(group);
            return this;
        }

        public Builder permission(FgPermissionDTO permission) {
            instance.setPermission(permission);
            return this;
        }

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder name(String name) {
            instance.setName(name);
            return this;
        }

        public Builder description(String description) {
            instance.setDescription(description);
            return this;
        }

        public Builder activeCode(String activeCode) {
            instance.setActiveCode(activeCode);
            return this;
        }

        public Builder statusCode(String statusCode) {
            instance.setStatusCode(statusCode);
            return this;
        }

        public Builder createdOn(String createdOn) {
            instance.setCreatedOn(createdOn);
            return this;
        }

        public Builder createdBy(Long createdBy) {
            instance.setCreatedBy(createdBy);
            return this;
        }

        public Builder lastUpdatedOn(String lastUpdatedOn) {
            instance.setLastUpdatedOn(lastUpdatedOn);
            return this;
        }

        public Builder lastUpdatedBy(Long lastUpdatedBy) {
            instance.setLastUpdatedBy(lastUpdatedBy);
            return this;
        }

        public Builder lastAuthorisedOn(String lastAuthorisedOn) {
            instance.setLastAuthorisedOn(lastAuthorisedOn);
            return this;
        }

        public Builder lastAuthorisedBy(Long lastAuthorisedBy) {
            instance.setLastAuthorisedBy(lastAuthorisedBy);
            return this;
        }

        public Builder code(String code) {
            instance.setCode(code);
            return this;
        }

        public Builder typeCode(String typeCode) {
            instance.setTypeCode(typeCode);
            return this;
        }

        public Builder subTypeCode(String subTypeCode) {
            instance.setSubTypeCode(subTypeCode);
            return this;
        }

        public Builder partyTypeCode(String partyTypeCode) {
            instance.setPartyTypeCode(partyTypeCode);
            return this;
        }

        public Builder referenceID(String referenceID) {
            instance.setReferenceID(referenceID);
            return this;
        }

        public Builder configStatusCode(String configStatusCode) {
            instance.setConfigStatusCode(configStatusCode);
            return this;
        }

        public Builder orgTypeCode(String orgTypeCode) {
            instance.setOrgTypeCode(orgTypeCode);
            return this;
        }

        public Builder orgCode(String orgCode) {
            instance.setOrgCode(orgCode);
            return this;
        }

        public Builder fgGroupPermissionList(List<FgGroupPermissionDTO> fgGroupPermissionList) {
            instance.setFgGroupPermissionList(fgGroupPermissionList);
            return this;
        }

        public Builder fgGroupRoleList(List<FgGroupRoleDTO> fgGroupRoleList) {
            instance.setFgGroupRoleList(fgGroupRoleList);
            return this;
        }

        public Builder fgPartyGroupList(List<FgPartyGroupDTO> fgPartyGroupList) {
            instance.setFgPartyGroupList(fgPartyGroupList);
            return this;
        }

        public Builder fgUserGroupList(List<FgUserGroupDTO> fgUserGroupList) {
            instance.setFgUserGroupList(fgUserGroupList);
            return this;
        }

        public FgGroupDTO build() {
            return instance;
        }
    }
}
