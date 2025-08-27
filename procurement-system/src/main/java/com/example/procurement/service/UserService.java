package com.example.procurement.service;

import com.example.procurement.domain.User;

public interface UserService {

    User registerUser(String username, String email, String password);

    User findByUsername(String username);

    User findByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    void saveUser(User user);
}
