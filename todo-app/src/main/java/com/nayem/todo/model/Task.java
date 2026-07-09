package com.nayem.todo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Kaj er nam khali rakha jabe na")
    @Column(nullable = false)
    private String text;

    @Column(nullable = false)
    private boolean done = false;

    // Constructors
    public Task() {}

    public Task(String text) {
        this.text = text;
        this.done = false;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public boolean isDone() { return done; }
    public void setDone(boolean done) { this.done = done; }
}
