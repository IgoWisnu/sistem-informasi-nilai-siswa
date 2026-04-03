package com.example.sistem_informasi_nilai_siswa;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import com.example.sistem_informasi_nilai_siswa.databinding.ActivityDashboardBinding;

public class DashboardActivity extends AppCompatActivity {

    private ActivityDashboardBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, binding.drawerLayout, binding.toolbar, R.string.app_name, R.string.app_name);
        binding.drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        binding.navView.setNavigationItemSelectedListener(item -> {
            Intent intent = null;
            int itemId = item.getItemId();
            
            if (itemId == R.id.nav_employee) {
                intent = new Intent(DashboardActivity.this, EmployeeActivity.class);
            } else if (itemId == R.id.nav_student) {
                intent = new Intent(DashboardActivity.this, StudentActivity.class);
            } else if (itemId == R.id.nav_class) {
                intent = new Intent(DashboardActivity.this, ClassActivity.class);
            } else if (itemId == R.id.nav_subject) {
                intent = new Intent(DashboardActivity.this, SubjectActivity.class);
            }
            
            if (intent != null) {
                startActivity(intent);
            }
            
            binding.drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });
    }

    @Override
    public void onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}
