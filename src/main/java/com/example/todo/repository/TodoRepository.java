package com.example.todo.repository;

import com.example.todo.model.Todo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TodoRepository {
    private final List<Todo> todos = new ArrayList<>();

    public TodoRepository() {
        todos.add(new Todo(1L, "学习 Spring Boot", true));
        todos.add(new Todo(2L, "写第一个 Todo 接口", true));
        todos.add(new Todo(3L,"连接前端页面",false));
    }


    // 返回 todo 列表
    public List<Todo> findAll(){
        return todos;
    }

    // 根据 id 找 todo
    public Todo findById(Long id){
        for(Todo item : todos){
            if(item.getId().equals(id)){
                return item;
            }
        }
        return null;
    }

    // 添加一个 todo
    public Todo save(Todo todo){
        Long maxId = 0L;
        for(Todo item : todos){
            if(item.getId()>maxId){
                maxId = item.getId();
            }
        }
        Long newId = maxId + 1;
        Todo newTodo = new Todo(newId,todo.getTitle(),todo.getCompleted());
        todos.add(newTodo);
        return  newTodo;

    }

    // 删除一个 todo ，成功->true;失败->false
    public boolean deleteById(Long id){
        for(Todo i:todos){
            if(i.getId().equals(id)){
                todos.remove(i);
                return true;
            }
        }
        return false;
    }

    public int deleteCompleted(){
        int before =  todos.size();
        todos.removeIf(item -> item.getCompleted().equals(true));
        int after =  todos.size();
        return before - after;
    }


}
