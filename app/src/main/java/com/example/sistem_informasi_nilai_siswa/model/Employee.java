package com.example.sistem_informasi_nilai_siswa.model;

import java.util.UUID;

public class Employee {
    private String id;
    private String name;
    private String nip;
    private String role;
    private String phoneNumber;

    public Employee(String name, String nip, String role, String phoneNumber) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.nip = nip;
        this.role = role;
        this.phoneNumber = phoneNumber;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getNip() { return nip; }
    public void setNip(String nip) { this.nip = nip; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}
