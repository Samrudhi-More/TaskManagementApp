package com.example.taskorbit;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.Calendar;

public class AssignTaskActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assign_task);

        // ===== Toolbar with back arrow =====
        MaterialToolbar topAppBar = findViewById(R.id.topAppBar);
        setSupportActionBar(topAppBar); // make it ActionBar
        getSupportActionBar().setDisplayHomeAsUpEnabled(true); // enable back button

        // Back arrow click
        topAppBar.setNavigationOnClickListener(v -> {
            Intent intent = new Intent(AssignTaskActivity.this, AdminDashboardActivity.class);
            startActivity(intent);
            finish(); // close AssignTaskActivity
        });

        // ===== Form fields =====
        EditText etTitle = findViewById(R.id.etTitle);
        EditText etDescription = findViewById(R.id.etDescription);
        AutoCompleteTextView etDepartment = findViewById(R.id.etDepartment);
        EditText etDeadline = findViewById(R.id.etDeadline);
        Button btnAssign = findViewById(R.id.btnAssign);

        // ===== Department Dropdown =====
        String[] departments = {"HR", "Android Developer", "Web Developer", "IT Sales", "Marketing", "Operations"};
        ArrayAdapter<String> deptAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                departments
        );
        etDepartment.setAdapter(deptAdapter);
        etDepartment.setOnClickListener(v -> etDepartment.showDropDown());

        // ===== Deadline DatePicker =====
        etDeadline.setFocusable(false);
        etDeadline.setClickable(true);
        etDeadline.setOnClickListener(v -> {
            final Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePicker = new DatePickerDialog(this, (view, y, m, d) -> {
                String date = String.format("%04d-%02d-%02d", y, m + 1, d);
                etDeadline.setText(date);
            }, year, month, day);
            datePicker.show();
        });

        // ===== Assign Task Button =====
        btnAssign.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String department = etDepartment.getText().toString().trim();
            String deadline = etDeadline.getText().toString().trim();

            if (title.isEmpty() || description.isEmpty() || department.isEmpty() || deadline.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                // Add task to DataManager
                DataManager.taskList.add(new Task(title, description, deadline, department, "Pending"));
                Toast.makeText(this, "Task Assigned", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }

    // Optional: system back button behaves the same as toolbar arrow
    @Override
    public void onBackPressed() {
        Intent intent = new Intent(this, AdminDashboardActivity.class);
        startActivity(intent);
        finish();
    }
}
