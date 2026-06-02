package com.example.todo.model;

public class TodoStats {
    private int total;// todo 列表里共有多少条 todo
    private int completed;// todo 列表里共有多少条已完成的 todo
    private int active;// todo 列表里共有多少条未完成的 todo

    public  int getTotal() {return total;}
    public void setTotal(int total) {this.total = total;}

    public int getCompleted() {return completed;}
    public void setCompleted(int completed) {this.completed = completed;}

    public int getActive() {return active;}
    public void setActive(int active) {this.active = active;}

    public TodoStats(int total, int completed, int active) {
        this.total = total;
        this.completed = completed;
        this.active = active;
    }

}
