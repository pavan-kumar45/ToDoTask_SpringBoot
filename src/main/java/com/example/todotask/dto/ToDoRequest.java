package com.example.todotask.dto;

import com.example.todotask.validation.ValidDateRange;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@ValidDateRange
public record ToDoRequest(
        @NotBlank(message = "Description is required.")
        @Size(max = 200, message = "Description cannot be longer than 200 characters.")
        String description,

        @NotBlank(message = "Priority is required.")
        @Size(max = 20, message = "Priority cannot be longer than 20 characters.")
        String priority,

        @NotNull(message = "Start Date is required.")
        LocalDate startDate,

        @NotNull(message = "End Date is required.")
        LocalDate endDate,

        @NotBlank(message = "Status is required.")
        @Size(max = 20, message = "Status cannot be longer than 20 characters.")
        String status
) {
}
