package com.ptit.taskweb.repository;

import com.ptit.taskweb.entity.TaskItem;
import com.ptit.taskweb.entity.enums.TaskPriority;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    private List<TaskItem> tasks;

    public TaskRepository(List<TaskItem> tasks) {
        this.tasks = tasks;
        tasks.add(new TaskItem("Làm bài tập JAVA WEB APPLICATION", LocalDate.of(2026, 7, 6), TaskPriority.HIGH));
        tasks.add(new TaskItem("Dọn Nhà", LocalDate.of(2026, 8, 6), TaskPriority.MEDIUM));
        tasks.add(new TaskItem("Làm dự án TASK WEB", LocalDate.of(2026, 9, 30), TaskPriority.HIGH));
        tasks.add(new TaskItem("Đi chùa cầu duyên", LocalDate.of(2026, 7, 1), TaskPriority.LOW));
        tasks.add(new TaskItem("Đi cafe", LocalDate.of(2026, 5, 8), TaskPriority.LOW));
        tasks.add(new TaskItem("Đi thi HACKATHON JAVA WEB APPLICATION", LocalDate.of(2026, 6, 9), TaskPriority.MEDIUM));
        tasks.add(new TaskItem("Làm bài tập C++", LocalDate.of(2026, 12, 6), TaskPriority.MEDIUM));
        tasks.add(new TaskItem("Làm bài tập JAVASCRIPT", LocalDate.of(2026, 7, 30), TaskPriority.LOW));
        tasks.add(new TaskItem("Làm bài tập PYTHON", LocalDate.of(2026, 6, 3), TaskPriority.LOW));
        tasks.add(new TaskItem("Tham dự cuộc họp CLB Nghiên Cứu Khoa Học", LocalDate.of(2026, 11, 6), TaskPriority.HIGH));
    }

    public List<TaskItem> findAll() {
        return tasks;
    }

    public void save(TaskItem task) {
        tasks.add(task);
    }
}
