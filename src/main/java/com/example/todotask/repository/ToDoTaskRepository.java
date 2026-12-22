package com.example.todotask.repository;

import com.example.todotask.model.ToDoTask;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Spring Data JPA generates the SQL for both built-in CRUD and derived query methods.
@Repository
public interface ToDoTaskRepository extends JpaRepository<ToDoTask, Integer> {
    Page<ToDoTask> findByStatusIgnoreCase(String status, Pageable pageable);// only a method signature (no body): coz
                                                                            // spring automatically recognizes it
}
