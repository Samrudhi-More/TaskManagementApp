package com.example.taskorbit;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;

public class AdminDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        // Toolbar
        MaterialToolbar toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar);

        // Button Clicks
        findViewById(R.id.btnAddEmployee).setOnClickListener(v ->
                startActivity(new Intent(AdminDashboardActivity.this, AddEmployeeActivity.class)));

        findViewById(R.id.btnAllEmployees).setOnClickListener(v ->
                startActivity(new Intent(AdminDashboardActivity.this, AllEmployeesActivity.class)));

        findViewById(R.id.btnAssignTask).setOnClickListener(v ->
                startActivity(new Intent(AdminDashboardActivity.this, AssignTaskActivity.class)));

        findViewById(R.id.btnTaskList).setOnClickListener(v ->
                startActivity(new Intent(AdminDashboardActivity.this, TaskListActivity.class)));
    }
}
