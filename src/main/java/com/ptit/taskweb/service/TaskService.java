package com.ptit.taskweb.service;

import com.ptit.taskweb.dto.TaskItemDTO;
import com.ptit.taskweb.entity.TaskItem;
import com.ptit.taskweb.mapper.TaskMapper;
import com.ptit.taskweb.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    public TaskService(TaskRepository taskRepository, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
    }

    public List<TaskItem> getAllTasks() {
        return taskRepository.findAll();
    }

    public void saveTask(TaskItemDTO taskDTO) {
        if (taskDTO != null) {
            TaskItem task = taskMapper.toEntity(taskDTO);
            taskRepository.save(task);
        }
    }
}
