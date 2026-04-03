package com.example.sistem_informasi_nilai_siswa;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.sistem_informasi_nilai_siswa.adapter.EmployeeAdapter;
import com.example.sistem_informasi_nilai_siswa.databinding.ActivityEmployeeBinding;
import com.example.sistem_informasi_nilai_siswa.model.Employee;
import com.example.sistem_informasi_nilai_siswa.viewmodel.EmployeeViewModel;

public class EmployeeActivity extends AppCompatActivity {

    private ActivityEmployeeBinding binding;
    private EmployeeViewModel viewModel;
    private EmployeeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityEmployeeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        binding.toolbar.setNavigationOnClickListener(v -> finish());

        viewModel = new ViewModelProvider(this).get(EmployeeViewModel.class);

        adapter = new EmployeeAdapter(employee -> {
            showFormDialog(employee);
        });

        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);

        viewModel.getEmployees().observe(this, employees -> {
            adapter.setList(employees);
        });

        binding.fabAdd.setOnClickListener(v -> showFormDialog(null));
    }

    private void showFormDialog(Employee employee) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(employee == null ? "Tambah Pegawai" : "Edit Pegawai");

        android.view.View view = LayoutInflater.from(this).inflate(R.layout.dialog_employee, null);
        builder.setView(view);

        EditText etName = view.findViewById(R.id.etName);
        EditText etNip = view.findViewById(R.id.etNip);
        EditText etRole = view.findViewById(R.id.etRole);
        EditText etPhone = view.findViewById(R.id.etPhone);

        if (employee != null) {
            etName.setText(employee.getName());
            etNip.setText(employee.getNip());
            etRole.setText(employee.getRole());
            etPhone.setText(employee.getPhoneNumber());
        }

        builder.setPositiveButton("Simpan", (dialog, which) -> {
            String name = etName.getText().toString();
            String nip = etNip.getText().toString();
            String role = etRole.getText().toString();
            String phone = etPhone.getText().toString();

            if (employee == null) {
                viewModel.addEmployee(new Employee(name, nip, role, phone));
                Toast.makeText(this, "Pegawai ditambahkan", Toast.LENGTH_SHORT).show();
            } else {
                viewModel.updateEmployee(employee.getId(), name, nip, role, phone);
                Toast.makeText(this, "Pegawai diupdate", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Batal", (dialog, which) -> dialog.dismiss());

        if (employee != null) {
            builder.setNeutralButton("Hapus", (dialog, which) -> {
                viewModel.deleteEmployee(employee.getId());
                Toast.makeText(this, "Pegawai dihapus", Toast.LENGTH_SHORT).show();
            });
        }

        builder.show();
    }
}
