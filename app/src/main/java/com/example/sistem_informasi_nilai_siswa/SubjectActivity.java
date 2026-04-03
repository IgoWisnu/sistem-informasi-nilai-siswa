package com.example.sistem_informasi_nilai_siswa;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.sistem_informasi_nilai_siswa.adapter.SubjectAdapter;
import com.example.sistem_informasi_nilai_siswa.databinding.ActivitySubjectBinding;
import com.example.sistem_informasi_nilai_siswa.model.Subject;
import com.example.sistem_informasi_nilai_siswa.viewmodel.SubjectViewModel;

public class SubjectActivity extends AppCompatActivity {

    private ActivitySubjectBinding binding;
    private SubjectViewModel viewModel;
    private SubjectAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySubjectBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        binding.toolbar.setNavigationOnClickListener(v -> finish());

        viewModel = new ViewModelProvider(this).get(SubjectViewModel.class);

        adapter = new SubjectAdapter(subject -> {
            showFormDialog(subject);
        });

        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);

        viewModel.getSubjects().observe(this, subjects -> {
            adapter.setList(subjects);
        });

        binding.fabAdd.setOnClickListener(v -> showFormDialog(null));
    }

    private void showFormDialog(Subject subject) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(subject == null ? "Tambah Mata Pelajaran" : "Edit Mata Pelajaran");

        android.view.View view = LayoutInflater.from(this).inflate(R.layout.dialog_subject, null);
        builder.setView(view);

        EditText etCode = view.findViewById(R.id.etCode);
        EditText etSubjectName = view.findViewById(R.id.etSubjectName);
        EditText etTeacher = view.findViewById(R.id.etTeacher);
        EditText etClass = view.findViewById(R.id.etClass);

        if (subject != null) {
            etCode.setText(subject.getCode());
            etSubjectName.setText(subject.getSubjectName());
            etTeacher.setText(subject.getTeacher());
            etClass.setText(subject.getSubjectClass());
        }

        builder.setPositiveButton("Simpan", (dialog, which) -> {
            String code = etCode.getText().toString();
            String name = etSubjectName.getText().toString();
            String teacher = etTeacher.getText().toString();
            String sClass = etClass.getText().toString();

            if (subject == null) {
                viewModel.addSubject(new Subject(code, name, teacher, sClass));
                Toast.makeText(this, "Mata Pelajaran ditambahkan", Toast.LENGTH_SHORT).show();
            } else {
                viewModel.updateSubject(subject.getId(), code, name, teacher, sClass);
                Toast.makeText(this, "Mata Pelajaran diupdate", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Batal", (dialog, which) -> dialog.dismiss());

        if (subject != null) {
            builder.setNeutralButton("Hapus", (dialog, which) -> {
                viewModel.deleteSubject(subject.getId());
                Toast.makeText(this, "Mata Pelajaran dihapus", Toast.LENGTH_SHORT).show();
            });
        }

        builder.show();
    }
}
