package com.ptit.taskweb.entity;

import com.ptit.taskweb.entity.enums.TaskPriority;
import com.ptit.taskweb.util.IDGenerator;

import java.time.LocalDate;

public class TaskItem {
    private static int nextId = 1;
    private String id;
    private String title;
    private LocalDate deadline;
    private TaskPriority priority;

    public TaskItem(String title, LocalDate deadline, TaskPriority priority) {
        this.id = IDGenerator.generateID(nextId++);
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
    }

    public TaskItem() {
        this.id = IDGenerator.generateID(nextId++);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public void setPriority(TaskPriority priority) {
        this.priority = priority;
    }
}
