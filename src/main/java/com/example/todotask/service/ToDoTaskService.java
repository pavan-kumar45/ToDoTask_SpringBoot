package com.example.todotask.service;

import com.example.todotask.dto.ToDoRequest;
import com.example.todotask.dto.ToDoResponse;
import com.example.todotask.exception.TaskNotFoundException;
import com.example.todotask.model.ToDoTask;
import com.example.todotask.repository.ToDoTaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ToDoTaskService {

    private final ToDoTaskRepository repo;

    public ToDoTaskService(ToDoTaskRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public Page<ToDoResponse> getTasks(String status, Pageable pageable) {
        Page<ToDoTask> tasks = (status != null && !status.isBlank())
                ? repo.findByStatusIgnoreCase(status.trim(), pageable)
                : repo.findAll(pageable);

        return tasks.map(ToDoResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    public ToDoResponse getTaskById(Integer id) {
        ToDoTask task = repo.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        return ToDoResponse.fromEntity(task);
    }

    @Transactional
    public ToDoResponse createTask(ToDoRequest request) {
        ToDoTask task = new ToDoTask();
        applyRequest(task, request);
        ToDoTask saved = repo.save(task);
        return ToDoResponse.fromEntity(saved);
    }

    @Transactional
    public ToDoResponse updateTask(Integer id, ToDoRequest request) {
        ToDoTask existing = repo.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        applyRequest(existing, request);
        ToDoTask updated = repo.save(existing);
        return ToDoResponse.fromEntity(updated);
    }

    @Transactional
    public void deleteTask(Integer id) {
        if (!repo.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        repo.deleteById(id);
    }

    private void applyRequest(ToDoTask task, ToDoRequest request) {
        task.setDescription(request.description());
        task.setPriority(request.priority());
        task.setStartDate(request.startDate());
        task.setEndDate(request.endDate());
        task.setStatus(request.status());
    }
}
