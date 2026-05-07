package com.ptit.taskweb.controller;

import com.ptit.taskweb.dto.TaskItemDTO;
import com.ptit.taskweb.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String showList(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        return "tasks/task-list";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItemDTO());
        return "tasks/task-form";
    }

    @PostMapping("/add")
    public String processForm(@Valid @ModelAttribute("taskItem") TaskItemDTO taskDTO,
                              BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "tasks/task-form";
        }

        taskService.saveTask(taskDTO);

        return "redirect:/tasks/";
    }
}