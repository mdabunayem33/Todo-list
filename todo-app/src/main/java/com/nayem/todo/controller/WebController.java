package com.nayem.todo.controller;

import com.nayem.todo.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {

    private final TaskService service;

    public WebController(TaskService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("tasks", service.getAll());
        long remaining = service.getAll().stream().filter(t -> !t.isDone()).count();
        model.addAttribute("remaining", remaining);
        return "index";
    }

    @PostMapping("/add")
    public String add(@RequestParam String text) {
        if (text != null && !text.trim().isEmpty()) {
            service.add(text.trim());
        }
        return "redirect:/";
    }

    @PostMapping("/toggle/{id}")
    public String toggle(@PathVariable Long id) {
        service.toggle(id);
        return "redirect:/";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }

    @PostMapping("/clear-completed")
    public String clearCompleted() {
        service.clearCompleted();
        return "redirect:/";
    }
}
