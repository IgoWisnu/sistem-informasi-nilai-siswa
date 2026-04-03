package com.example.sistem_informasi_nilai_siswa.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.sistem_informasi_nilai_siswa.data.DummyData;
import com.example.sistem_informasi_nilai_siswa.model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentViewModel extends ViewModel {
    private MutableLiveData<List<Student>> studentList = new MutableLiveData<>();

    public StudentViewModel() {
        loadStudents();
    }

    public LiveData<List<Student>> getStudents() {
        return studentList;
    }

    private void loadStudents() {
        studentList.setValue(new ArrayList<>(DummyData.students));
    }

    public void addStudent(Student student) {
        DummyData.students.add(student);
        loadStudents();
    }

    public void updateStudent(String id, String name, String nisn, String sClass, String phone) {
        for (Student s : DummyData.students) {
            if (s.getId().equals(id)) {
                s.setName(name);
                s.setNisn(nisn);
                s.setStudentClass(sClass);
                s.setPhoneNumber(phone);
                break;
            }
        }
        loadStudents();
    }

    public void deleteStudent(String id) {
        DummyData.students.removeIf(s -> s.getId().equals(id));
        loadStudents();
    }
}
