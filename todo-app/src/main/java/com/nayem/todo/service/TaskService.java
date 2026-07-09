package com.nayem.todo.service;

import com.nayem.todo.model.Task;
import com.nayem.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> getAll() {
        return repo.findAll();
    }

    public Task add(String text) {
        return repo.save(new Task(text));
    }

    public void toggle(Long id) {
        Task task = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task pawa jay ni: " + id));
        task.setDone(!task.isDone());
        repo.save(task);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public void clearCompleted() {
        List<Task> done = repo.findAll().stream()
                .filter(Task::isDone)
                .toList();
        repo.deleteAll(done);
    }
}
