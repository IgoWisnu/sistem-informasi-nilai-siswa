package com.example.sistem_informasi_nilai_siswa;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.sistem_informasi_nilai_siswa.adapter.ClassAdapter;
import com.example.sistem_informasi_nilai_siswa.databinding.ActivityClassBinding;
import com.example.sistem_informasi_nilai_siswa.model.ClassModel;
import com.example.sistem_informasi_nilai_siswa.viewmodel.ClassViewModel;

public class ClassActivity extends AppCompatActivity {

    private ActivityClassBinding binding;
    private ClassViewModel viewModel;
    private ClassAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityClassBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        binding.toolbar.setNavigationOnClickListener(v -> finish());

        viewModel = new ViewModelProvider(this).get(ClassViewModel.class);

        adapter = new ClassAdapter(classModel -> {
            showFormDialog(classModel);
        });

        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);

        viewModel.getClasses().observe(this, classes -> {
            adapter.setList(classes);
        });

        binding.fabAdd.setOnClickListener(v -> showFormDialog(null));
    }

    private void showFormDialog(ClassModel classModel) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(classModel == null ? "Tambah Kelas" : "Edit Kelas");

        android.view.View view = LayoutInflater.from(this).inflate(R.layout.dialog_class, null);
        builder.setView(view);

        EditText etClassName = view.findViewById(R.id.etClassName);
        EditText etHomeroom = view.findViewById(R.id.etHomeroom);

        if (classModel != null) {
            etClassName.setText(classModel.getClassName());
            etHomeroom.setText(classModel.getHomeroomTeacher());
        }

        builder.setPositiveButton("Simpan", (dialog, which) -> {
            String className = etClassName.getText().toString();
            String homeroom = etHomeroom.getText().toString();

            if (classModel == null) {
                viewModel.addClass(new ClassModel(className, homeroom));
                Toast.makeText(this, "Kelas ditambahkan", Toast.LENGTH_SHORT).show();
            } else {
                viewModel.updateClass(classModel.getId(), className, homeroom);
                Toast.makeText(this, "Kelas diupdate", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Batal", (dialog, which) -> dialog.dismiss());

        if (classModel != null) {
            builder.setNeutralButton("Hapus", (dialog, which) -> {
                viewModel.deleteClass(classModel.getId());
                Toast.makeText(this, "Kelas dihapus", Toast.LENGTH_SHORT).show();
            });
        }

        builder.show();
    }
}
