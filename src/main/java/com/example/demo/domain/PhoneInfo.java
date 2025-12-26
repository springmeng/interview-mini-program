package com.example.demo.domain;


import java.util.HashMap;
import java.util.Map;

public class PhoneInfo {
    private Integer errcode;
    private String errmsg;
    private Map phone_info = new HashMap<>();

    public Integer getErrcode() {
        return errcode;
    }

    public void setErrcode(Integer errcode) {
        this.errcode = errcode;
    }

    public String getErrmsg() {
        return errmsg;
    }

    public void setErrmsg(String errmsg) {
        this.errmsg = errmsg;
    }

    public Map getPhone_info() {
        return phone_info;
    }

    public void setPhone_info(Map phone_info) {
        this.phone_info = phone_info;
    }
}
