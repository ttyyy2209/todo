package com.example.todo.dto;

public class CreateTodoRequest {
    private String title;
    private Boolean completed;

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public Boolean getCompleted() {return completed;}
    public void setCompleted(boolean completed) {this.completed = completed;}

}
