package com.devya.wallet.service;

import com.devya.wallet.model.User;
import com.devya.wallet.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

private final UserRepository userRepository;

public List<User> findAll() {
    return userRepository.findAll();
}

public User findById(UUID id) {
    return userRepository.findById(id).orElseThrow();
}

public User save(User entity) {
    return userRepository.save(entity);
}

public void delete(UUID id) {
    userRepository.deleteById(id);
}

}