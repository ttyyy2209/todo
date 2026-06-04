package com.example.todo.service;

import com.example.todo.dto.CreateTodoRequest;
import com.example.todo.dto.ErrorResponse;
import com.example.todo.dto.UpdateTodoCompletedRequest;
import com.example.todo.dto.UpdateTodoTitleRequest;
import com.example.todo.model.Todo;
import com.example.todo.model.TodoStats;
import com.example.todo.repository.TodoRepository;
import org.springframework.http.HttpStatus;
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

    public ResponseEntity<?> getTodobyId(Long id) {
        Todo todo = todoRepository.findById(id) ;
        if(todo == null) return ResponseEntity.status(404).body(new ErrorResponse("Todo not found"));
        else return ResponseEntity.ok(todo) ;
    }

    public ResponseEntity<?> createTodo(CreateTodoRequest request){
        // service 负责校验 request；
        if (request == null || isTitleInvalid(request.getTitle())) {
            return ResponseEntity.badRequest().body(new ErrorResponse("Title is required"));
        }
        // sercive 校验成功后创建 todo；
        Todo todoToSave = new Todo(null, request.getTitle(), request.getCompleted());
        Todo newTodo = todoRepository.save(todoToSave) ;
        return ResponseEntity.ok(newTodo) ;
    }

    public ResponseEntity<?> deleteTodo(Long id){
        boolean deleted = todoRepository.deleteById(id);
        if(deleted) return ResponseEntity.ok().build();
        else return ResponseEntity.status(404).body(new ErrorResponse("Todo not found"));
    }

    public ResponseEntity<?> completedTodo(Long id){
        Todo todo = todoRepository.findById(id);

        if (todo == null) {
            return ResponseEntity.status(404).body(new ErrorResponse("Todo not found"));
        }

        todo.setCompleted(true);
        return ResponseEntity.ok(todo);
    }

    public ResponseEntity<?> titleTodo(Long id, UpdateTodoTitleRequest request){
        if(request == null || isTitleInvalid(request.getTitle())){
            return ResponseEntity.badRequest().body(new ErrorResponse("Title is required"));
        }
        Todo existingTodo = todoRepository.findById(id);
        if(existingTodo == null) return ResponseEntity.status(404).body(new ErrorResponse("Todo not found"));
        existingTodo.setTitle(request.getTitle());
        return ResponseEntity.ok(existingTodo);

    }

    private boolean isTitleInvalid(String title){
        if(title == null || title.isBlank()){
            return true;
        }
        return false;
    }

    // 更新一条 todo 的状态
    public ResponseEntity<?> updateCompleted(Long id, UpdateTodoCompletedRequest request){
        if(request == null || request.getCompleted() == null){
            return ResponseEntity.badRequest().body(new ErrorResponse("Completed is required"));
        }
        boolean status = request.getCompleted();
        for(Todo item : todoRepository.findAll()){
            if(item.getId().equals(id)){
                item.setCompleted(status);
                return ResponseEntity.ok(item);
            }
        }
        return ResponseEntity.status(404).body(new ErrorResponse("Todo not found"));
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

    public ResponseEntity<Void> deleteCompletedTodo(){
        todoRepository.deleteCompleted();
        return ResponseEntity.ok().build();
    }


}
