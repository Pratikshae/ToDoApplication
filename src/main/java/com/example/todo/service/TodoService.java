package com.example.todo.service;

import com.example.todo.model.Todo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TodoService {

    private final Map<Long, Todo> store = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Todo> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Todo> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Todo create(String title) {
        long id = idCounter.getAndIncrement();
        Todo todo = new Todo(id, title, false);
        store.put(id, todo);
        return todo;
    }

    public Optional<Todo> update(Long id, String title, boolean completed) {
        return findById(id).map(todo -> {
            todo.setTitle(title);
            todo.setCompleted(completed);
            return todo;
        });
    }

    public Optional<Todo> toggleComplete(Long id) {
        return findById(id).map(todo -> {
            todo.setCompleted(!todo.isCompleted());
            return todo;
        });
    }

    public boolean delete(Long id) {
        return store.remove(id) != null;
    }
}
