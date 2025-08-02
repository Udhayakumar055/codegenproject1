package com.bsit.codegeneration.dto;

public class FgGroupPermissionDTO {

    private FgGroupDTO group;

    private FgPermissionDTO permission;

    private Long ID;

    private Long groupVersionID;

    private String activeCode;

    private String statusCode;

    private String createdOn;

    private Long createdBy;

    private Long lastUpdatedBy;

    private String lastUpdatedOn;

    private String lastAuthorisedOn;

    private Long lastAuthorisedBy;

    public FgGroupDTO getGroup() {
        return group;
    }

    public void setGroup(FgGroupDTO group) {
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

    public Long getGroupVersionID() {
        return groupVersionID;
    }

    public void setGroupVersionID(Long groupVersionID) {
        this.groupVersionID = groupVersionID;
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

    public Long getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    public void setLastUpdatedBy(Long lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy;
    }

    public String getLastUpdatedOn() {
        return lastUpdatedOn;
    }

    public void setLastUpdatedOn(String lastUpdatedOn) {
        this.lastUpdatedOn = lastUpdatedOn;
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

    public static class Builder {

        private FgGroupPermissionDTO instance = new FgGroupPermissionDTO();;

        public Builder group(FgGroupDTO group) {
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

        public Builder groupVersionID(Long groupVersionID) {
            instance.setGroupVersionID(groupVersionID);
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

        public Builder lastUpdatedBy(Long lastUpdatedBy) {
            instance.setLastUpdatedBy(lastUpdatedBy);
            return this;
        }

        public Builder lastUpdatedOn(String lastUpdatedOn) {
            instance.setLastUpdatedOn(lastUpdatedOn);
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

        public FgGroupPermissionDTO build() {
            return instance;
        }
    }
}
