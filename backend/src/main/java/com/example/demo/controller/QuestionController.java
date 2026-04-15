package com.example.demo.controller;

import com.example.demo.entity.Question;
import com.example.demo.repository.QuestionRepository; // Added this import
import com.example.demo.service.QuestionGeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*")
public class QuestionController {

    @Autowired
    private QuestionGeneratorService service;

    @Autowired
    private QuestionRepository questionRepository; // This line fixes the error

    @PostMapping("/generate")
    public List<Question> getQuestions(@RequestBody String skills) {
        // Now 'questionRepository' is resolved and can delete old data
        questionRepository.deleteAll();
        return service.generateQuestionsFromSkills(skills);
    }
}