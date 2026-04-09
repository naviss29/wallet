package com.devya.wallet.controller;

import com.devya.wallet.model.User;
import com.devya.wallet.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

private final UserService userService;

@GetMapping
public List<User> getAll() {
    return userService.findAll();
}

@GetMapping("/{id}")
public User getById(@PathVariable UUID id) {
    return userService.findById(id);
}

@PostMapping
public User create(@RequestBody User entity) {
    return userService.save(entity);
}

@DeleteMapping("/{id}")
public void delete(@PathVariable UUID id) {
    userService.delete(id);
}

}