package com.naveen.oop.jdbc;

/** Row of {@code primarytable}: mobile number and name. */
public class Contact {
    private String mobile;
    private String name;

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Contact [mobile=" + mobile + ", name=" + name + "]";
    }
}
