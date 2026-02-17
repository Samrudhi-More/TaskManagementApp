package com.example.taskorbit;

import java.util.ArrayList;
import java.util.List;

public class DataManager {

    public static List<Employee> employeeList = new ArrayList<>();
    public static List<Task> taskList = new ArrayList<>();

    static {
        // Sample employees
        employeeList.add(new Employee("Priya Sharma", "priya@email.com", "HR", "Manager"));
        employeeList.add(new Employee("Rahul Singh", "rahul@email.com", "Android Developer", "Employee"));

        // Optional sample tasks
        taskList.add(new Task("Prepare Report", "Prepare monthly report", "2026-02-20", "HR", "Pending"));
        taskList.add(new Task("Client Meeting", "Meet client for new project", "2026-02-18", "Marketing", "Completed"));
    }
}
