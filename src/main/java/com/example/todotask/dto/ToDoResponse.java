package com.example.todotask.dto;

import com.example.todotask.model.ToDoTask;

import java.time.LocalDate;

public record ToDoResponse(
        Integer taskId,
        String description,
        String priority,
        LocalDate startDate,
        LocalDate endDate,
        String status
) {
    public static ToDoResponse fromEntity(ToDoTask task) {
        return new ToDoResponse(
                task.getTaskId(),
                task.getDescription(),
                task.getPriority(),
                task.getStartDate(),
                task.getEndDate(),
                task.getStatus()
        );
    }
}
