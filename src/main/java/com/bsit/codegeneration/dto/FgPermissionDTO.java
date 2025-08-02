package com.bsit.codegeneration.dto;

import java.util.List;

public class FgPermissionDTO {

    private FgRolePermissionDTO permission;

    private FgGroupDTO group;

    private Long ID;

    private String classCode;

    private String fieldCode;

    private String typeCode;

    private String categoryCode;

    private String subTypeCode;

    private String operationCode;

    private String activeCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private String lastUpdatedOn;

    private Long lastUpdatedBy;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    private List<FgGroupPermissionDTO> fgGroupPermissionList;

    private List<FgRolePermissionDTO> fgRolePermissionList;

    public FgRolePermissionDTO getPermission() {
        return permission;
    }

    public void setPermission(FgRolePermissionDTO permission) {
        this.permission = permission;
    }

    public FgGroupDTO getGroup() {
        return group;
    }

    public void setGroup(FgGroupDTO group) {
        this.group = group;
    }

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getClassCode() {
        return classCode;
    }

    public void setClassCode(String classCode) {
        this.classCode = classCode;
    }

    public String getFieldCode() {
        return fieldCode;
    }

    public void setFieldCode(String fieldCode) {
        this.fieldCode = fieldCode;
    }

    public String getTypeCode() {
        return typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    public String getSubTypeCode() {
        return subTypeCode;
    }

    public void setSubTypeCode(String subTypeCode) {
        this.subTypeCode = subTypeCode;
    }

    public String getOperationCode() {
        return operationCode;
    }

    public void setOperationCode(String operationCode) {
        this.operationCode = operationCode;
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

    public List<FgGroupPermissionDTO> getFgGroupPermissionList() {
        return fgGroupPermissionList;
    }

    public void setFgGroupPermissionList(List<FgGroupPermissionDTO> fgGroupPermissionList) {
        this.fgGroupPermissionList = fgGroupPermissionList;
    }

    public List<FgRolePermissionDTO> getFgRolePermissionList() {
        return fgRolePermissionList;
    }

    public void setFgRolePermissionList(List<FgRolePermissionDTO> fgRolePermissionList) {
        this.fgRolePermissionList = fgRolePermissionList;
    }

    public static class Builder {

        private FgPermissionDTO instance = new FgPermissionDTO();;

        public Builder permission(FgRolePermissionDTO permission) {
            instance.setPermission(permission);
            return this;
        }

        public Builder group(FgGroupDTO group) {
            instance.setGroup(group);
            return this;
        }

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder classCode(String classCode) {
            instance.setClassCode(classCode);
            return this;
        }

        public Builder fieldCode(String fieldCode) {
            instance.setFieldCode(fieldCode);
            return this;
        }

        public Builder typeCode(String typeCode) {
            instance.setTypeCode(typeCode);
            return this;
        }

        public Builder categoryCode(String categoryCode) {
            instance.setCategoryCode(categoryCode);
            return this;
        }

        public Builder subTypeCode(String subTypeCode) {
            instance.setSubTypeCode(subTypeCode);
            return this;
        }

        public Builder operationCode(String operationCode) {
            instance.setOperationCode(operationCode);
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

        public Builder fgGroupPermissionList(List<FgGroupPermissionDTO> fgGroupPermissionList) {
            instance.setFgGroupPermissionList(fgGroupPermissionList);
            return this;
        }

        public Builder fgRolePermissionList(List<FgRolePermissionDTO> fgRolePermissionList) {
            instance.setFgRolePermissionList(fgRolePermissionList);
            return this;
        }

        public FgPermissionDTO build() {
            return instance;
        }
    }
}
