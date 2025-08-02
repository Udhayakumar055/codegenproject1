package com.bsit.codegeneration.dto;

public class FgAuditItemDTO {

    private FgAuditMasterDTO auditMaster;

    private String uuid;

    private String outputContext;

    private String errorContext;

    public FgAuditMasterDTO getAuditMaster() {
        return auditMaster;
    }

    public void setAuditMaster(FgAuditMasterDTO auditMaster) {
        this.auditMaster = auditMaster;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getOutputContext() {
        return outputContext;
    }

    public void setOutputContext(String outputContext) {
        this.outputContext = outputContext;
    }

    public String getErrorContext() {
        return errorContext;
    }

    public void setErrorContext(String errorContext) {
        this.errorContext = errorContext;
    }

    public static class Builder {

        private FgAuditItemDTO instance = new FgAuditItemDTO();;

        public Builder auditMaster(FgAuditMasterDTO auditMaster) {
            instance.setAuditMaster(auditMaster);
            return this;
        }

        public Builder uuid(String uuid) {
            instance.setUuid(uuid);
            return this;
        }

        public Builder outputContext(String outputContext) {
            instance.setOutputContext(outputContext);
            return this;
        }

        public Builder errorContext(String errorContext) {
            instance.setErrorContext(errorContext);
            return this;
        }

        public FgAuditItemDTO build() {
            return instance;
        }
    }
}
