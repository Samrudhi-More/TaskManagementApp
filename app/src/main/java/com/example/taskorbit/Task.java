package com.example.taskorbit;

public class Task {
    private String title;
    private String description;
    private String deadline;
    private String department;
    private String status;

    public Task(String title, String description, String deadline, String department, String status) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.department = department;
        this.status = status;
    }

    // Getters
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getDeadline() { return deadline; }
    public String getDepartment() { return department; }
    public String getStatus() { return status; }

    // Setters
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setDeadline(String deadline) { this.deadline = deadline; }
    public void setDepartment(String department) { this.department = department; }
    public void setStatus(String status) { this.status = status; }
}
