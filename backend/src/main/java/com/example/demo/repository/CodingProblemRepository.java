package com.example.demo.repository;

import com.example.demo.entity.CodingProblem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CodingProblemRepository extends JpaRepository<CodingProblem, Long> {
    // Methods for saving and retrieving coding challenges
}
