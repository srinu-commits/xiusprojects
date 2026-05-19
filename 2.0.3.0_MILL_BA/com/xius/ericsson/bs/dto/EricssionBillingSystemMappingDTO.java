package com.xius.ericsson.bs.dto;
public class EricssionBillingSystemMappingDTO {
    private Params params;

    // Getters and setters
    public Params getParams() {
        return params;
    }

    public void setParams(Params params) {
        this.params = params;
    }

    public static class Params {
        private Param param;

        // Getters and setters
        public Param getParam() {
            return param;
        }

        public void setParam(Param param) {
            this.param = param;
        }
    }

    public static class Param {
        private Value value;

        // Getters and setters
        public Value getValue() {
            return value;
        }

        public void setValue(Value value) {
            this.value = value;
        }
    }

    public static class Value {
        private Struct struct;

        // Getters and setters
        public Struct getStruct() {
            return struct;
        }

        public void setStruct(Struct struct) {
            this.struct = struct;
        }
    }

    public static class Struct {
        private Member member;

        // Getters and setters
        public Member getMember() {
            return member;
        }

        public void setMember(Member member) {
            this.member = member;
        }
    }

    public static class Member {
        private String name;
        private Value value;

        // Getters and setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Value getValue() {
            return value;
        }

        public void setValue(Value value) {
            this.value = value;
        }
    }
}
