package com.nayem.todo.repository;

import com.nayem.todo.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // JpaRepository already gives: findAll, findById, save, deleteById, etc.
}
