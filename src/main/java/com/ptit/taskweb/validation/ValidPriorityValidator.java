package com.ptit.taskweb.validation;

import com.ptit.taskweb.entity.enums.TaskPriority;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidPriorityValidator implements ConstraintValidator<ValidPriority, TaskPriority> {
    @Override
    public boolean isValid(TaskPriority value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        return value.equals(TaskPriority.HIGH) ||
                value.equals(TaskPriority.MEDIUM) ||
                value.equals(TaskPriority.LOW);
    }
}
