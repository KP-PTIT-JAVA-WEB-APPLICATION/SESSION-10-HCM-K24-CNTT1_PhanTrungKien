package com.ptit.taskweb.dto;

import com.ptit.taskweb.entity.enums.TaskPriority;
import com.ptit.taskweb.validation.ValidPriority;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class TaskItemDTO {
    private String id;

    @NotBlank(message = "Tên công vệc là bắt buộc!")
    @Size(min = 5, message = "Độ dài tối thiểu 5 ký tự!")
    private String title;

    @NotNull(message = "Hạn hoàn thành là bắt buộc!")
    @Future(message = "Hạn hoàn thành phải trong tương lai!")
    private LocalDate deadline;

    @NotNull(message = "Mức độ ưu tiên là bắt buộc!")
    @ValidPriority
    private TaskPriority priority;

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
