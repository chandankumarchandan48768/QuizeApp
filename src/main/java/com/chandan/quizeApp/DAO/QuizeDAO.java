package com.chandan.quizeApp.DAO;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chandan.quizeApp.model.Quiz;

public interface QuizeDAO extends JpaRepository<Quiz, Integer> {
    
}
