package com.example.healthapp;

public class users {
    String uname;
    String uage;
    String ugender;
    String uweight;
    String uheight;

    public users(String uname, String uage, String ugender, String uweight, String uheight) {
        this.uname = uname;
        this.uage = uage;
        this.ugender = ugender;
        this.uweight = uweight;
        this.uheight = uheight;
    }

    public String getUname() {
        return uname;
    }

    public String getUage() {
        return uage;
    }

    public String getUgender() {
        return ugender;
    }

    public String getUweight() {
        return uweight;
    }

    public String getUheight() {
        return uheight;
    }
}

