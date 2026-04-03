package com.example.sistem_informasi_nilai_siswa.model;

import java.util.UUID;

public class Subject {
    private String id;
    private String code;
    private String subjectName;
    private String teacher;
    private String subjectClass;

    public Subject(String code, String subjectName, String teacher, String subjectClass) {
        this.id = UUID.randomUUID().toString();
        this.code = code;
        this.subjectName = subjectName;
        this.teacher = teacher;
        this.subjectClass = subjectClass;
    }

    public String getId() { return id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
    public String getTeacher() { return teacher; }
    public void setTeacher(String teacher) { this.teacher = teacher; }
    public String getSubjectClass() { return subjectClass; }
    public void setSubjectClass(String subjectClass) { this.subjectClass = subjectClass; }
}
