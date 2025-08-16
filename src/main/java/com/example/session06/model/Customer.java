package com.example.session06.model;


public class Customer {
    private long Id;
    private String username;
    private String phone;
    private String address;
    private String gender;
    private String email;
    private ROLE role;

    public Customer(){
    }

    public Customer(long id, String username, String phone, String address, String gender, String email) {
        this.Id = id;
        this.username = username;
        this.phone = phone;
        this.address = address;
        this.gender = gender;
        this.email = email;
        this.role =role;
    }

    public long getId() {
        return Id;
    }

    public void setId(long id) {
        Id = id;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ROLE getRole() {
        return role;
    }

    public void setRole(ROLE role) {
        this.role = role;
    }
}
