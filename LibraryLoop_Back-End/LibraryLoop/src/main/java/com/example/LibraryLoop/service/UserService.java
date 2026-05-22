package com.example.LibraryLoop.service;

import com.example.LibraryLoop.Repository.userRepository;
import com.example.LibraryLoop.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final userRepository userRepository;

    // O (required = false) diz para o Spring: "Se o JPA estiver desligado, pode injetar null aqui e subir o sistema!"
    @Autowired
    public UserService(@Autowired(required = false) userRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Create User
    public User createUser(User user) {
        if (userRepository == null) return user; // Evita NullPointerException se o banco estiver desligado
        return userRepository.save(user);
    }

    // Get all Users
    public List<User> findAll() {
        if (userRepository == null) return Collections.emptyList();
        return userRepository.findAll();
    }

    // Get by ID
    public Optional<User> findById(Long id) {
        if (userRepository == null) return Optional.empty();
        return userRepository.findById(id);
    }

    // Delete User by ID
    public void deleteUser(Long id) {
        if (userRepository != null) {
            userRepository.deleteById(id);
        }
    }

    // Update User
    public User updateUser(User user, Long id) {
        if (userRepository == null) return null;

        Optional<User> usuarioExistenteOptional = userRepository.findById(id);

        if (usuarioExistenteOptional.isPresent()) {
            user.setId(id);
            // Corrigido um pequeno bug aqui: o ideal é salvar o username que veio no parâmetro (user.getUsername())
            return userRepository.save(user);
        } else {
            return null;
        }
    }
}