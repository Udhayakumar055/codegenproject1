package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class ServicelogBkDTO {

    private Long ID;

    private String service;

    private String operation;

    private String zone;

    private String branch;

    private String sourcesystem;

    private String targetsystem;

    private String masterreference;

    private String eventreference;

    private String status;

    private String processtime;

    private String tirequest;

    private String tiresponse;

    private String bankrequest;

    private String bankresponse;

    private String tireqtime;

    private String bankreqtime;

    private String bankrestime;

    private String tirestime;

    private String transactionkey1;

    private String statickey1;

    private String narrative1;

    private String narrative2;

    private String isresubmitted;

    private Long resubmittedcount;

    private String resubmittedtime;

    private String description;

    private String typeflag;

    private String node;

    private java.time.LocalDateTime valuedate;

    private Long number1;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getSourcesystem() {
        return sourcesystem;
    }

    public void setSourcesystem(String sourcesystem) {
        this.sourcesystem = sourcesystem;
    }

    public String getTargetsystem() {
        return targetsystem;
    }

    public void setTargetsystem(String targetsystem) {
        this.targetsystem = targetsystem;
    }

    public String getMasterreference() {
        return masterreference;
    }

    public void setMasterreference(String masterreference) {
        this.masterreference = masterreference;
    }

    public String getEventreference() {
        return eventreference;
    }

    public void setEventreference(String eventreference) {
        this.eventreference = eventreference;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getProcesstime() {
        return processtime;
    }

    public void setProcesstime(String processtime) {
        this.processtime = processtime;
    }

    public String getTirequest() {
        return tirequest;
    }

    public void setTirequest(String tirequest) {
        this.tirequest = tirequest;
    }

    public String getTiresponse() {
        return tiresponse;
    }

    public void setTiresponse(String tiresponse) {
        this.tiresponse = tiresponse;
    }

    public String getBankrequest() {
        return bankrequest;
    }

    public void setBankrequest(String bankrequest) {
        this.bankrequest = bankrequest;
    }

    public String getBankresponse() {
        return bankresponse;
    }

    public void setBankresponse(String bankresponse) {
        this.bankresponse = bankresponse;
    }

    public String getTireqtime() {
        return tireqtime;
    }

    public void setTireqtime(String tireqtime) {
        this.tireqtime = tireqtime;
    }

    public String getBankreqtime() {
        return bankreqtime;
    }

    public void setBankreqtime(String bankreqtime) {
        this.bankreqtime = bankreqtime;
    }

    public String getBankrestime() {
        return bankrestime;
    }

    public void setBankrestime(String bankrestime) {
        this.bankrestime = bankrestime;
    }

    public String getTirestime() {
        return tirestime;
    }

    public void setTirestime(String tirestime) {
        this.tirestime = tirestime;
    }

    public String getTransactionkey1() {
        return transactionkey1;
    }

    public void setTransactionkey1(String transactionkey1) {
        this.transactionkey1 = transactionkey1;
    }

    public String getStatickey1() {
        return statickey1;
    }

    public void setStatickey1(String statickey1) {
        this.statickey1 = statickey1;
    }

    public String getNarrative1() {
        return narrative1;
    }

    public void setNarrative1(String narrative1) {
        this.narrative1 = narrative1;
    }

    public String getNarrative2() {
        return narrative2;
    }

    public void setNarrative2(String narrative2) {
        this.narrative2 = narrative2;
    }

    public String getIsresubmitted() {
        return isresubmitted;
    }

    public void setIsresubmitted(String isresubmitted) {
        this.isresubmitted = isresubmitted;
    }

    public Long getResubmittedcount() {
        return resubmittedcount;
    }

    public void setResubmittedcount(Long resubmittedcount) {
        this.resubmittedcount = resubmittedcount;
    }

    public String getResubmittedtime() {
        return resubmittedtime;
    }

    public void setResubmittedtime(String resubmittedtime) {
        this.resubmittedtime = resubmittedtime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTypeflag() {
        return typeflag;
    }

    public void setTypeflag(String typeflag) {
        this.typeflag = typeflag;
    }

    public String getNode() {
        return node;
    }

    public void setNode(String node) {
        this.node = node;
    }

    public java.time.LocalDateTime getValuedate() {
        return valuedate;
    }

    public void setValuedate(java.time.LocalDateTime valuedate) {
        this.valuedate = valuedate;
    }

    public Long getNumber1() {
        return number1;
    }

    public void setNumber1(Long number1) {
        this.number1 = number1;
    }

    public static class Builder {

        private ServicelogBkDTO instance = new ServicelogBkDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder service(String service) {
            instance.setService(service);
            return this;
        }

        public Builder operation(String operation) {
            instance.setOperation(operation);
            return this;
        }

        public Builder zone(String zone) {
            instance.setZone(zone);
            return this;
        }

        public Builder branch(String branch) {
            instance.setBranch(branch);
            return this;
        }

        public Builder sourcesystem(String sourcesystem) {
            instance.setSourcesystem(sourcesystem);
            return this;
        }

        public Builder targetsystem(String targetsystem) {
            instance.setTargetsystem(targetsystem);
            return this;
        }

        public Builder masterreference(String masterreference) {
            instance.setMasterreference(masterreference);
            return this;
        }

        public Builder eventreference(String eventreference) {
            instance.setEventreference(eventreference);
            return this;
        }

        public Builder status(String status) {
            instance.setStatus(status);
            return this;
        }

        public Builder processtime(String processtime) {
            instance.setProcesstime(processtime);
            return this;
        }

        public Builder tirequest(String tirequest) {
            instance.setTirequest(tirequest);
            return this;
        }

        public Builder tiresponse(String tiresponse) {
            instance.setTiresponse(tiresponse);
            return this;
        }

        public Builder bankrequest(String bankrequest) {
            instance.setBankrequest(bankrequest);
            return this;
        }

        public Builder bankresponse(String bankresponse) {
            instance.setBankresponse(bankresponse);
            return this;
        }

        public Builder tireqtime(String tireqtime) {
            instance.setTireqtime(tireqtime);
            return this;
        }

        public Builder bankreqtime(String bankreqtime) {
            instance.setBankreqtime(bankreqtime);
            return this;
        }

        public Builder bankrestime(String bankrestime) {
            instance.setBankrestime(bankrestime);
            return this;
        }

        public Builder tirestime(String tirestime) {
            instance.setTirestime(tirestime);
            return this;
        }

        public Builder transactionkey1(String transactionkey1) {
            instance.setTransactionkey1(transactionkey1);
            return this;
        }

        public Builder statickey1(String statickey1) {
            instance.setStatickey1(statickey1);
            return this;
        }

        public Builder narrative1(String narrative1) {
            instance.setNarrative1(narrative1);
            return this;
        }

        public Builder narrative2(String narrative2) {
            instance.setNarrative2(narrative2);
            return this;
        }

        public Builder isresubmitted(String isresubmitted) {
            instance.setIsresubmitted(isresubmitted);
            return this;
        }

        public Builder resubmittedcount(Long resubmittedcount) {
            instance.setResubmittedcount(resubmittedcount);
            return this;
        }

        public Builder resubmittedtime(String resubmittedtime) {
            instance.setResubmittedtime(resubmittedtime);
            return this;
        }

        public Builder description(String description) {
            instance.setDescription(description);
            return this;
        }

        public Builder typeflag(String typeflag) {
            instance.setTypeflag(typeflag);
            return this;
        }

        public Builder node(String node) {
            instance.setNode(node);
            return this;
        }

        public Builder valuedate(java.time.LocalDateTime valuedate) {
            instance.setValuedate(valuedate);
            return this;
        }

        public Builder number1(Long number1) {
            instance.setNumber1(number1);
            return this;
        }

        public ServicelogBkDTO build() {
            return instance;
        }
    }
}
