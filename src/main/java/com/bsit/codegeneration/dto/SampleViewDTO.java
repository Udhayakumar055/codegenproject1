package com.bsit.codegeneration.dto;

public class SampleViewDTO {

    private String name;

    private String age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public static class Builder {

        private SampleViewDTO instance = new SampleViewDTO();;

        public Builder name(String name) {
            instance.setName(name);
            return this;
        }

        public Builder age(String age) {
            instance.setAge(age);
            return this;
        }

        public SampleViewDTO build() {
            return instance;
        }
    }
}
