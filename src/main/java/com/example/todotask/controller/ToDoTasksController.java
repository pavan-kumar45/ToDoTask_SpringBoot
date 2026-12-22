package com.example.todotask.controller;

import com.example.todotask.dto.ToDoRequest;
import com.example.todotask.dto.ToDoResponse;
import com.example.todotask.service.ToDoTaskService;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/ToDoTasks")
public class ToDoTasksController {

    private final ToDoTaskService service;

    public ToDoTasksController(ToDoTaskService service) {
        this.service = service;
    }

    // GET /api/ToDoTasks/todo?status=Pending&page=0&size=5&sort=taskId,asc
    @GetMapping("/todo")
    public ResponseEntity<Page<ToDoResponse>> getToDoList(
            @RequestParam(required = false) String status,
            @ParameterObject @PageableDefault(size = 5, sort = "taskId") Pageable pageable) {
        return ResponseEntity.ok(service.getTasks(status, pageable));
    }

    // GET /api/ToDoTasks/todo/{id}
    @GetMapping("/todo/{id}")
    public ResponseEntity<ToDoResponse> getToDoTask(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getTaskById(id));
    }

    // POST /api/ToDoTasks/todo
    @PostMapping("/todo")
    public ResponseEntity<ToDoResponse> postToDoTask(@Valid @RequestBody ToDoRequest request) {
        ToDoResponse saved = service.createTask(request);
        URI location = URI.create("/api/ToDoTasks/todo/" + saved.taskId());
        return ResponseEntity.created(location).body(saved);
    }

    // PUT /api/ToDoTasks/todo/{id}
    @PutMapping("/todo/{id}")
    public ResponseEntity<ToDoResponse> putToDoTask(
            @PathVariable Integer id,
            @Valid @RequestBody ToDoRequest request) {
        return ResponseEntity.ok(service.updateTask(id, request));
    }

    // DELETE /api/ToDoTasks/todo/{id}
    @DeleteMapping("/todo/{id}")
    public ResponseEntity<String> deleteToDoTask(@PathVariable Integer id) {
        service.deleteTask(id);
        return ResponseEntity.ok("Deleted Successfully!");
    }
}
