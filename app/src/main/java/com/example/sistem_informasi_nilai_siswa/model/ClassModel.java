package com.example.sistem_informasi_nilai_siswa.model;

import java.util.UUID;

public class ClassModel {
    private String id;
    private String className;
    private String homeroomTeacher;

    public ClassModel(String className, String homeroomTeacher) {
        this.id = UUID.randomUUID().toString();
        this.className = className;
        this.homeroomTeacher = homeroomTeacher;
    }

    public String getId() { return id; }
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
    public String getHomeroomTeacher() { return homeroomTeacher; }
    public void setHomeroomTeacher(String homeroomTeacher) { this.homeroomTeacher = homeroomTeacher; }
}
