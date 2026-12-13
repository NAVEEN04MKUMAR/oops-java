package com.naveen.oop.jdbc;

/** Merged result: name from {@code primarytable} plus address from {@code secondarytable}. */
public class Person {
    private String mobile;
    private String address;
    private String name;

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Person [mobile=" + mobile + ", name=" + name + ", address=" + address + "]";
    }
}
