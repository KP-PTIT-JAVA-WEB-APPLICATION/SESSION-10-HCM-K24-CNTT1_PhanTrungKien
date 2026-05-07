package com.ptit.taskweb.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Constraint(validatedBy = ValidPriorityValidator.class)
@Target(FIELD)
@Retention(RUNTIME)
public @interface ValidPriority {
    String message() default "Mức độ ưu tiên chỉ có thể là (HIGH, MEDIUM, LOW)";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };
}
