package com.example.sistem_informasi_nilai_siswa.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.sistem_informasi_nilai_siswa.data.DummyData;
import com.example.sistem_informasi_nilai_siswa.model.Employee;
import java.util.ArrayList;
import java.util.List;

public class EmployeeViewModel extends ViewModel {
    private MutableLiveData<List<Employee>> employeeList = new MutableLiveData<>();

    public EmployeeViewModel() {
        loadEmployees();
    }

    public LiveData<List<Employee>> getEmployees() {
        return employeeList;
    }

    private void loadEmployees() {
        employeeList.setValue(new ArrayList<>(DummyData.employees));
    }

    public void addEmployee(Employee employee) {
        DummyData.employees.add(employee);
        loadEmployees();
    }

    public void updateEmployee(String id, String name, String nip, String role, String phone) {
        for (Employee e : DummyData.employees) {
            if (e.getId().equals(id)) {
                e.setName(name);
                e.setNip(nip);
                e.setRole(role);
                e.setPhoneNumber(phone);
                break;
            }
        }
        loadEmployees();
    }

    public void deleteEmployee(String id) {
        DummyData.employees.removeIf(e -> e.getId().equals(id));
        loadEmployees();
    }
}
