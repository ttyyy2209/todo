package com.example.todo.service;

import com.example.todo.model.Todo;
import com.example.todo.model.TodoStats;
import com.example.todo.repository.TodoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;


@Service

public class TodoService {
    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> getTodos(Boolean completed) {
        if (completed == null) return todoRepository.findAll();
        List<Todo> todos = todoRepository.findAll();
        List<Todo> newTodos = new ArrayList<>();
        for(Todo item : todos) {
            if(completed.equals(item.getCompleted())) {
                newTodos.add(item);
            }
        }
        return newTodos;
    }

    public ResponseEntity<Todo> getTodobyId(Long id) {
        Todo todo = todoRepository.findById(id) ;
        if(todo == null) return ResponseEntity.notFound().build();
        else return ResponseEntity.ok(todo) ;
    }

    public ResponseEntity<Todo> createTodo(Todo todo){
        if (todo == null || isTitleInvalid(todo.getTitle())) {
            return ResponseEntity.badRequest().build();
        }
        Todo newTodo = todoRepository.save(todo) ;
        return ResponseEntity.ok(newTodo) ;
    }

    public ResponseEntity<Void> deleteTodo(Long id){
        boolean deleted = todoRepository.deleteById(id);
        if(deleted) return ResponseEntity.ok().build();
        else return ResponseEntity.notFound().build();
    }

    public ResponseEntity<Todo> completedTodo(Long id){
        Todo todo = todoRepository.findById(id);

        if (todo == null) {
            return ResponseEntity.notFound().build();
        }

        todo.setCompleted(true);
        return ResponseEntity.ok(todo);
    }

    public ResponseEntity<Todo> titleTodo(Long id, Todo todo){
        if(todo == null || isTitleInvalid(todo.getTitle())){
            return ResponseEntity.badRequest().build();
        }
        Todo existingTodo = todoRepository.findById(id);
        if(existingTodo == null) return ResponseEntity.notFound().build();
        existingTodo.setTitle(todo.getTitle());
        return ResponseEntity.ok(existingTodo);

    }

    private boolean isTitleInvalid(String title){
        if(title == null || title.isBlank()){
            return true;
        }
        return false;
    }

    public ResponseEntity<Todo> updateCompleted(Long id,Todo todo){
        if(todo == null || todo.getCompleted() == null){
            return ResponseEntity.badRequest().build();
        }
        boolean status = todo.getCompleted();
        for(Todo item : todoRepository.findAll()){
            if(item.getId().equals(id)){
                item.setCompleted(status);
                return ResponseEntity.ok(item);
            }
        }
        return ResponseEntity.notFound().build();
    }

    public TodoStats getTodoStats(){
        List<Todo> todos = todoRepository.findAll();
        int total = todos.size();
        int completed = 0,active = 0;
        for(Todo item:todos){
            if(item.getCompleted().equals(true)){
                completed++;
            }
            else {
                active++;
            }
        }
        TodoStats stats = new TodoStats(total,completed,active);
        return stats;
    }
}
