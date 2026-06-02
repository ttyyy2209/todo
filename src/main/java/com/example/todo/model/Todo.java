package com.example.todo.model;

public class Todo {
    private Long id;
    private String title;
    private Boolean completed;

    public Todo(Long id, String title, Boolean completed) {
        this.id = id;
        this.title = title;
        this.completed = completed;

    }

    public Todo(){

    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {this.completed = completed; }

    public void setTitle(String title) {this.title = title;}
}
