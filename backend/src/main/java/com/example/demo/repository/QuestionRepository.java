package com.example.demo.repository;

import com.example.demo.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * This is an Interface.
 * JpaRepository provides methods like save(), findAll(), and findById().
 */
@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    // No extra code needed here for basic operations!
}