package com.example.sistem_informasi_nilai_siswa;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.sistem_informasi_nilai_siswa.adapter.StudentAdapter;
import com.example.sistem_informasi_nilai_siswa.databinding.ActivityStudentBinding;
import com.example.sistem_informasi_nilai_siswa.model.Student;
import com.example.sistem_informasi_nilai_siswa.viewmodel.StudentViewModel;

public class StudentActivity extends AppCompatActivity {

    private ActivityStudentBinding binding;
    private StudentViewModel viewModel;
    private StudentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityStudentBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        binding.toolbar.setNavigationOnClickListener(v -> finish());

        viewModel = new ViewModelProvider(this).get(StudentViewModel.class);

        adapter = new StudentAdapter(student -> {
            showFormDialog(student);
        });

        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);

        viewModel.getStudents().observe(this, students -> {
            adapter.setList(students);
        });

        binding.fabAdd.setOnClickListener(v -> showFormDialog(null));
    }

    private void showFormDialog(Student student) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(student == null ? "Tambah Siswa" : "Edit Siswa");

        android.view.View view = LayoutInflater.from(this).inflate(R.layout.dialog_student, null);
        builder.setView(view);

        EditText etName = view.findViewById(R.id.etName);
        EditText etNisn = view.findViewById(R.id.etNisn);
        EditText etClass = view.findViewById(R.id.etClass);
        EditText etPhone = view.findViewById(R.id.etPhone);

        if (student != null) {
            etName.setText(student.getName());
            etNisn.setText(student.getNisn());
            etClass.setText(student.getStudentClass());
            etPhone.setText(student.getPhoneNumber());
        }

        builder.setPositiveButton("Simpan", (dialog, which) -> {
            String name = etName.getText().toString();
            String nisn = etNisn.getText().toString();
            String sClass = etClass.getText().toString();
            String phone = etPhone.getText().toString();

            if (student == null) {
                viewModel.addStudent(new Student(name, nisn, sClass, phone));
                Toast.makeText(this, "Siswa ditambahkan", Toast.LENGTH_SHORT).show();
            } else {
                viewModel.updateStudent(student.getId(), name, nisn, sClass, phone);
                Toast.makeText(this, "Siswa diupdate", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Batal", (dialog, which) -> dialog.dismiss());

        if (student != null) {
            builder.setNeutralButton("Hapus", (dialog, which) -> {
                viewModel.deleteStudent(student.getId());
                Toast.makeText(this, "Siswa dihapus", Toast.LENGTH_SHORT).show();
            });
        }

        builder.show();
    }
}
