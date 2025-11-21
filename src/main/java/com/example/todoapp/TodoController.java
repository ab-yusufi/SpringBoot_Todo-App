package com.example.todoapp;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {
    private final TodoRepository todoRepository;

    public TodoController(TodoRepository todoRepository){
        this.todoRepository = todoRepository;
    }

    @GetMapping
    public List<Todo> getAllTodos(){
        return todoRepository.findAll();
    }

    @PostMapping
    public Todo createTodo(@RequestBody  Todo todo){
        return todoRepository.save(todo);
    }

    @PutMapping("/{id}/completed")
    public Todo markAsCompleted(@PathVariable Long id){
        Todo todo = todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found"));

        todo.setCompleted(true);
        return todoRepository.save(todo);
    }

    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable Long id){
        todoRepository.deleteById(id);
    }
}
