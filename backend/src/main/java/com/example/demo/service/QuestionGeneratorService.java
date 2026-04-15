package com.example.demo.service;

import com.example.demo.entity.Question;
import com.example.demo.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class QuestionGeneratorService {

    @Autowired
    private QuestionRepository questionRepository;

    public List<Question> generateQuestionsFromSkills(String skills) {
        List<Question> bank = new ArrayList<>();
        String content = skills.toLowerCase();

        // 1. Deep Project-Specific Questions
        if (content.contains("hotel") || content.contains("order")) {
            bank.add(createQ("Project", "How did you manage database isolation levels in your Hotel System to prevent dirty reads during booking?"));
            bank.add(createQ("Project", "Explain the API design for the 'Order' module in your Hotel management system."));
        }
        if (content.contains("placement") || content.contains("portal")) {
            bank.add(createQ("Project", "In the Smart Placement Portal, how did you implement the automated eligibility checking for diverse company criteria?"));
            bank.add(createQ("Project", "What was your strategy for handling high-volume concurrent user logins during drive registrations?"));
        }

        // 2. Advanced Java & Spring Boot
        if (content.contains("java")) {
            bank.add(createQ("Java", "What is the difference between a ReentrantLock and the synchronized keyword in Java?"));
            bank.add(createQ("Java", "Explain how the Java Garbage Collector uses 'Generational Collection' to manage memory."));
        }
        if (content.contains("spring") || content.contains("boot")) {
            bank.add(createQ("Spring", "Explain the concept of 'AOP' (Aspect-Oriented Programming) and how you used it in your projects."));
            bank.add(createQ("Spring", "How does Spring Boot handle circular dependencies between beans?"));
        }

        // 3. Advanced React
        if (content.contains("react")) {
            bank.add(createQ("React", "Explain the 'Reconciliation' algorithm and how keys help React optimize rendering."));
            bank.add(createQ("React", "How would you implement a Global State without using Redux or the Context API?"));
        }

        // Shuffle and limit to provide a fresh experience each time
        Collections.shuffle(bank);
        return questionRepository.saveAll(bank);
    }

    private Question createQ(String cat, String text) {
        Question q = new Question();
        q.setCategory(cat);
        q.setQuestionText(text);
        return q;
    }
}