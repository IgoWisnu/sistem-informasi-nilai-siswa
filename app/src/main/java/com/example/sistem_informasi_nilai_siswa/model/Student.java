package com.example.sistem_informasi_nilai_siswa.model;

import java.util.UUID;

public class Student {
    private String id;
    private String name;
    private String nisn;
    private String studentClass;
    private String phoneNumber;

    public Student(String name, String nisn, String studentClass, String phoneNumber) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.nisn = nisn;
        this.studentClass = studentClass;
        this.phoneNumber = phoneNumber;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getNisn() { return nisn; }
    public void setNisn(String nisn) { this.nisn = nisn; }
    public String getStudentClass() { return studentClass; }
    public void setStudentClass(String studentClass) { this.studentClass = studentClass; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}
