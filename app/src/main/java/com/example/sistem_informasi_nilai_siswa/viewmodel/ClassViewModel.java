package com.example.sistem_informasi_nilai_siswa.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.sistem_informasi_nilai_siswa.data.DummyData;
import com.example.sistem_informasi_nilai_siswa.model.ClassModel;
import java.util.ArrayList;
import java.util.List;

public class ClassViewModel extends ViewModel {
    private MutableLiveData<List<ClassModel>> classList = new MutableLiveData<>();

    public ClassViewModel() {
        loadClasses();
    }

    public LiveData<List<ClassModel>> getClasses() {
        return classList;
    }

    private void loadClasses() {
        classList.setValue(new ArrayList<>(DummyData.classes));
    }

    public void addClass(ClassModel classModel) {
        DummyData.classes.add(classModel);
        loadClasses();
    }

    public void updateClass(String id, String className, String homeroomTeacher) {
        for (ClassModel c : DummyData.classes) {
            if (c.getId().equals(id)) {
                c.setClassName(className);
                c.setHomeroomTeacher(homeroomTeacher);
                break;
            }
        }
        loadClasses();
    }

    public void deleteClass(String id) {
        DummyData.classes.removeIf(c -> c.getId().equals(id));
        loadClasses();
    }
}
