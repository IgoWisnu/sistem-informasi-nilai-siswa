package com.example.sistem_informasi_nilai_siswa.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.sistem_informasi_nilai_siswa.data.DummyData;
import com.example.sistem_informasi_nilai_siswa.model.Subject;
import java.util.ArrayList;
import java.util.List;

public class SubjectViewModel extends ViewModel {
    private MutableLiveData<List<Subject>> subjectList = new MutableLiveData<>();

    public SubjectViewModel() {
        loadSubjects();
    }

    public LiveData<List<Subject>> getSubjects() {
        return subjectList;
    }

    private void loadSubjects() {
        subjectList.setValue(new ArrayList<>(DummyData.subjects));
    }

    public void addSubject(Subject subject) {
        DummyData.subjects.add(subject);
        loadSubjects();
    }

    public void updateSubject(String id, String code, String name, String teacher, String sClass) {
        for (Subject s : DummyData.subjects) {
            if (s.getId().equals(id)) {
                s.setCode(code);
                s.setSubjectName(name);
                s.setTeacher(teacher);
                s.setSubjectClass(sClass);
                break;
            }
        }
        loadSubjects();
    }

    public void deleteSubject(String id) {
        DummyData.subjects.removeIf(s -> s.getId().equals(id));
        loadSubjects();
    }
}
