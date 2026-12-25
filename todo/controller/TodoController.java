package com.example.todo.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import com.example.todo.service.TodoService;

import jakarta.validation.Valid;
@RestController //post , get , delete , put
//http://localhost:8080/api/todo/posttodo
//http://localhost:8080/api/cart
@RequestMapping("/api/todo")

public class TodoController {
    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }
    @PostMapping("/posttodo")
    public ResponseEntity<TodoModel> postTodo(@Valid @RequestBody TodoRequest request) {
        TodoModel todo = todoService.postTodo(request);//service
        return ResponseEntity.status(HttpStatus.CREATED).body(todo);
    }
    @GetMapping("/getalltodo")
    public ResponseEntity<List<TodoModel>> getAllTodo() {
        return ResponseEntity.ok(
            todoService.getAllTodo());
    }
    @GetMapping("/gettodo/{id}")
    public ResponseEntity<TodoModel> getTodoById(@PathVariable Long id) {
        TodoModel todo = todoService.getTodoById(id);
        return ResponseEntity.ok(todo);
    }
    @PutMapping("/updatetodo/{id}")
    public ResponseEntity<TodoModel> updateTodo(@PathVariable Long id, @RequestBody TodoRequest request) {
        TodoModel todo = todoService.updateTodo(id, request);
        return ResponseEntity.ok(todo);
    }
    @DeleteMapping("/deletetodo/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/pagination")
    public ResponseEntity<Page<TodoModel>> pagination(
            @PageableDefault(
                    page = 0,
                    size = 5,
                    sort = "id",
                    direction = Sort.Direction.ASC
            ) Pageable pageable) {
        return ResponseEntity.ok(todoService.pagination(pageable));    }
}
