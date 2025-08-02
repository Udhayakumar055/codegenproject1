package com.bsit.codegeneration.dto;

public class LongTableDTO {

    private Long ID;

    private String longColumn;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getLongColumn() {
        return longColumn;
    }

    public void setLongColumn(String longColumn) {
        this.longColumn = longColumn;
    }

    public static class Builder {

        private LongTableDTO instance = new LongTableDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder longColumn(String longColumn) {
            instance.setLongColumn(longColumn);
            return this;
        }

        public LongTableDTO build() {
            return instance;
        }
    }
}
