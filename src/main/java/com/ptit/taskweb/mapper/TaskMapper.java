package com.ptit.taskweb.mapper;

import com.ptit.taskweb.dto.TaskItemDTO;
import com.ptit.taskweb.entity.TaskItem;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public TaskItem toEntity(TaskItemDTO dto) {
        if (dto == null) {
            return null;
        }
        
        TaskItem entity = new TaskItem();
        
        if (dto.getId() != null && !dto.getId().isEmpty()) {
            entity.setId(dto.getId());
        }
        
        entity.setTitle(dto.getTitle());
        entity.setDeadline(dto.getDeadline());
        entity.setPriority(dto.getPriority());
        
        return entity;
    }

    public TaskItemDTO toDto(TaskItem entity) {
        if (entity == null) {
            return null;
        }
        
        TaskItemDTO dto = new TaskItemDTO();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setDeadline(entity.getDeadline());
        dto.setPriority(entity.getPriority());
        
        return dto;
    }
}