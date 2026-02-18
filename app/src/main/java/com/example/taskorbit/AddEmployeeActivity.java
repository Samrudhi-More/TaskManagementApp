package com.example.taskorbit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;

public class AddEmployeeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_employees);

        // ===== Toolbar setup with back arrow =====
        MaterialToolbar topAppBar = findViewById(R.id.topAppBar);
        topAppBar.setNavigationOnClickListener(v -> {
            // Navigate back to Admin Dashboard
            Intent intent = new Intent(AddEmployeeActivity.this, AdminDashboardActivity.class);
            startActivity(intent);
            finish(); // Close AddEmployeeActivity
        });

        // ===== Form fields =====
        EditText etName = findViewById(R.id.etName);
        EditText etEmail = findViewById(R.id.etEmail);
        AutoCompleteTextView departmentDropdown = findViewById(R.id.etDepartment);
        AutoCompleteTextView roleDropdown = findViewById(R.id.etRole);

        // ===== Initialize Department Dropdown =====
        String[] departments = {"Android Developer", "Web Developer", "IT Sales", "Digital Marketing", "Operations", "HR"};
        ArrayAdapter<String> deptAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                departments
        );
        departmentDropdown.setAdapter(deptAdapter);
        departmentDropdown.setOnClickListener(v -> departmentDropdown.showDropDown());

        // ===== Initialize Role Dropdown =====
        String[] roles = {"Employee", "Manager", "Team Leader", "HR"};
        ArrayAdapter<String> roleAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                roles
        );
        roleDropdown.setAdapter(roleAdapter);
        roleDropdown.setOnClickListener(v -> roleDropdown.showDropDown());

        // ===== Button click to save employee =====
        findViewById(R.id.btnSave).setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String department = departmentDropdown.getText().toString().trim();
            String role = roleDropdown.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || department.isEmpty() || role.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                // Add employee to the list
                DataManager.employeeList.add(new Employee(name, email, department, role));
                Toast.makeText(this, "Employee Added", Toast.LENGTH_SHORT).show();
                finish(); // Close AddEmployeeActivity
            }
        });
    }

    // Optional: system back button also goes to Admin Dashboard
    @Override
    public void onBackPressed() {
        Intent intent = new Intent(this, AdminDashboardActivity.class);
        startActivity(intent);
        finish();
    }
}
