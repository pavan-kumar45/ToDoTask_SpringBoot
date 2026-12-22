package com.example.todotask.validation;

import com.example.todotask.dto.ToDoRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DateRangeValidator implements ConstraintValidator<ValidDateRange, ToDoRequest> {

    @Override
    public boolean isValid(ToDoRequest request, ConstraintValidatorContext context) {
        // Let @NotNull handle missing dates
        if (request == null || request.startDate() == null || request.endDate() == null) {
            return true;
        }
        return request.endDate().isAfter(request.startDate());
    }
}
