package com.example.Login.auth.api.repository;

import com.example.Login.auth.api.model.User.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
    
}
