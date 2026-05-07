package com.ptit.taskweb.util;

import com.ptit.taskweb.entity.enums.TaskPriority;

public class PriorityUtils {
    public static String getPriorityClass(TaskPriority priority) {
        if (priority == null) return "";
        
        return switch (priority) {
            case HIGH -> "priority-high";
            case MEDIUM -> "priority-medium";
            case LOW -> "priority-low";
            default -> "";
        };
    }
}