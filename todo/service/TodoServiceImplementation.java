package com.example.todo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.CacheEvict;

import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import com.example.todo.repository.TodoRepository;

@Service
public class TodoServiceImplementation implements TodoService {

    private final TodoRepository todoRepository;

    public TodoServiceImplementation(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Override
    public TodoModel postTodo(TodoRequest request) {
        TodoModel todo = new TodoModel();
        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(request.completed() != null && request.completed());
        return todoRepository.save(todo);
    }

    @Override
    public List<TodoModel> getAllTodo() {
        return todoRepository.findAll();
    }

    @Override
    @Cacheable(value = "todos", key = "#id")
    public TodoModel getTodoById(Long id) {
        return todoRepository.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Data not found"
        ));
    }

    @Override
    @CachePut(value = "todos", key = "#id")
    public TodoModel updateTodo(Long id, TodoRequest request) {
        TodoModel todo = getTodoById(id);
        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(request.completed() != null && request.completed());
        return todoRepository.save(todo);
    }

    @Override
    @CacheEvict(value = "todos", key = "#id")
    public void deleteTodo(Long id) {
        TodoModel todo = getTodoById(id);
        todoRepository.delete(todo);
    }

    @Override
    public Page<TodoModel> pagination(Pageable pageable) {
        return todoRepository.findAll(pageable);
    }
}
