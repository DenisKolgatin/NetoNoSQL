package com.example.NetoNoSQL.controller;

import com.example.NetoNoSQL.exception.ResourceNotFoundException;
import com.example.NetoNoSQL.model.User;
import com.example.NetoNoSQL.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    @GetMapping("/name/{name}")
    public List<User> getByName(@PathVariable String name) {
        return repository.findByName(name);
    }

    @GetMapping("/age/{age}")
    public List<User> getByAge(@PathVariable int age) {
        return repository.findByAge(age);
    }

    @PostMapping
    public User createUser(@Valid @RequestBody User user) {
        return repository.save(user);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable String id, @Valid @RequestBody User user) {

        User existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        existing.setAge(user.getAge());

        return repository.save(existing);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable String id) {

        User existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        repository.delete(existing);
    }
}