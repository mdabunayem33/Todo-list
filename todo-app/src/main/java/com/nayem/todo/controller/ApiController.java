package com.nayem.todo.controller;

import com.nayem.todo.model.Task;
import com.nayem.todo.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST API endpoints — test korte parba Postman/curl diye.
 * Base URL: http://localhost:8080/api/tasks
 */
@RestController
@RequestMapping("/api/tasks")
public class ApiController {

    private final TaskService service;

    public ApiController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    public List<Task> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Task add(@RequestBody Map<String, String> body) {
        return service.add(body.get("text"));
    }

    @PutMapping("/{id}/toggle")
    public void toggle(@PathVariable Long id) {
        service.toggle(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
