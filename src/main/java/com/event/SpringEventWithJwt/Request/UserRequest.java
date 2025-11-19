package com.event.SpringEventWithJwt.Request;

import jakarta.persistence.Column;

public class UserRequest {


    private String name;

    @Column(unique = true, nullable = false)
    private  String username;

    @Column(unique = true,nullable = false)
    private  String email;

    private String address;
    private  String password;
    private long number;
    private long gstNumber;
    private String company;
    private String role;


    public UserRequest() {
    }

    public void UserModel(String name, String username, String email, String password,String address, long number, long gstNumber, String company ,String role) {
        this.name = name;
        this.username = username;
        this.email = email;
        this.address = address;
        this.password = password;
        this.number = number;
        this.gstNumber = gstNumber;
        this.company = company;
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public long getNumber() {
        return number;
    }

    public void setNumber(long number) {
        this.number = number;
    }

    public long getGstNumber() {
        return gstNumber;
    }

    public void setGstNumber(long gstNumber) {
        this.gstNumber = gstNumber;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }
}
