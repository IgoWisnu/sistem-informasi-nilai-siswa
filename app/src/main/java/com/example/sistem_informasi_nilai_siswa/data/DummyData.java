package com.example.sistem_informasi_nilai_siswa.data;

import com.example.sistem_informasi_nilai_siswa.model.ClassModel;
import com.example.sistem_informasi_nilai_siswa.model.Employee;
import com.example.sistem_informasi_nilai_siswa.model.Student;
import com.example.sistem_informasi_nilai_siswa.model.Subject;

import java.util.ArrayList;
import java.util.List;

public class DummyData {
    public static List<Employee> employees = new ArrayList<>();
    public static List<Student> students = new ArrayList<>();
    public static List<ClassModel> classes = new ArrayList<>();
    public static List<Subject> subjects = new ArrayList<>();

    static {
        employees.add(new Employee("Budi Santoso", "19820101", "Teacher", "08123456789"));
        employees.add(new Employee("Siti Aminah", "19830202", "Staff", "08198765432"));

        classes.add(new ClassModel("X-A", "Budi Santoso"));
        classes.add(new ClassModel("X-B", "Siti Aminah"));

        students.add(new Student("Andi Wibowo", "1001", "X-A", "08211111111"));
        students.add(new Student("Bunga Lestari", "1002", "X-B", "08222222222"));

        subjects.add(new Subject("MAT101", "Matematika", "Budi Santoso", "X-A"));
        subjects.add(new Subject("IND101", "Bahasa Indonesia", "Siti Aminah", "X-B"));
    }
}
