package com.bsit.codegeneration.dto;

public class TestTableDTO {

    private Long ID;

    private String longData;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getLongData() {
        return longData;
    }

    public void setLongData(String longData) {
        this.longData = longData;
    }

    public static class Builder {

        private TestTableDTO instance = new TestTableDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder longData(String longData) {
            instance.setLongData(longData);
            return this;
        }

        public TestTableDTO build() {
            return instance;
        }
    }
}
