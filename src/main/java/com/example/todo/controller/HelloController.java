package com.example.todo.controller;

import com.example.todo.model.Todo;
import com.example.todo.model.TodoStats;
import com.example.todo.service.TodoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.http.ResponseEntity; //Spring 里可以用这个类型控制 HTTP 状态码：

import java.util.List;
import java.util.ArrayList;

@RestController
public class HelloController {
    private final TodoService todoService;

    public HelloController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping("/Hello")
    public String hello() {
        return "Todo";
    }

    @GetMapping("/todos")
    public List<Todo> getTodos(@RequestParam(required = false) Boolean completed) {
        return todoService.getTodos(completed);
    }

    @GetMapping("/todos/{id}")
    public ResponseEntity<Todo> getTodobyId(@PathVariable long id) {
        return todoService.getTodobyId(id);
    }

    @PostMapping("/todos")
    public ResponseEntity<Todo> createTodo(@RequestBody Todo todo){
        return todoService.createTodo(todo);
    }

    @DeleteMapping("/todos/{id}")   //当前端或者 Postman 发送一个 DELETE 请求 到这个地址时，就会执行下面的方法。
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id){    //PathVariable指从 URL 地址里面拿到 id,URL--网页在互联网的门牌号
        return todoService.deleteTodo(id);
    }

    @PutMapping("/todos/{id}/complete")
    public ResponseEntity<Todo> completedTodo(@PathVariable Long id){
        return todoService.completedTodo(id);
    }

    @PutMapping("/todos/{id}")
    public ResponseEntity<Todo> titleTodo(@PathVariable Long id, @RequestBody Todo todo){
        return todoService.titleTodo(id,todo);
    }

    @PutMapping("/todos/{id}/completed")
    public ResponseEntity<Todo> updateCompleted(@PathVariable Long id,@RequestBody Todo todo){
        return todoService.updateCompleted(id,todo);
    }

    @GetMapping("todos/stats")
    public TodoStats getTodoStats() {
        return todoService.getTodoStats();
    }

}