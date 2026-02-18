package com.example.taskorbit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;

public class AdminDashboardActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private MaterialToolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        // Initialize Views
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        toolbar = findViewById(R.id.topAppBar);

        setSupportActionBar(toolbar);

        // Open Drawer
        toolbar.setNavigationOnClickListener(v ->
                drawerLayout.openDrawer(GravityCompat.START)
        );

        navigationView.setCheckedItem(R.id.nav_dashboard);

        // ================= Drawer Menu Clicks =================
        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_dashboard) {

                Toast.makeText(this, "Dashboard", Toast.LENGTH_SHORT).show();

            } else if (id == R.id.nav_add_employee) {

                startActivity(new Intent(this, AddEmployeeActivity.class));

            } else if (id == R.id.nav_all_employees) {

                startActivity(new Intent(this, AllEmployeesActivity.class));

            } else if (id == R.id.nav_assign_task) {

                startActivity(new Intent(this, AssignTaskActivity.class));

            } else if (id == R.id.nav_all_tasks) {

                startActivity(new Intent(this, TaskListActivity.class));

            } else if (id == R.id.nav_logout) {

                Toast.makeText(this, "Logged Out", Toast.LENGTH_SHORT).show();
                finish();
            }

            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        // ================= Dashboard Card Clicks =================

        findViewById(R.id.cardAddEmployee).setOnClickListener(v ->
                startActivity(new Intent(this, AddEmployeeActivity.class)));

        findViewById(R.id.cardAllEmployees).setOnClickListener(v ->
                startActivity(new Intent(this, AllEmployeesActivity.class)));

        findViewById(R.id.cardAssignTask).setOnClickListener(v ->
                startActivity(new Intent(this, AssignTaskActivity.class)));

        findViewById(R.id.cardAllTasks).setOnClickListener(v ->
                startActivity(new Intent(this, TaskListActivity.class)));
    }

    // Close drawer on back press
    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}
