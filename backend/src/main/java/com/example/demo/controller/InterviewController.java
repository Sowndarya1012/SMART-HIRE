package com.example.demo.controller;

import com.example.demo.entity.Interview;
import com.example.demo.repository.InterviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interview")
@CrossOrigin(origins = "http://localhost:3000")
public class InterviewController {

    @Autowired
    private InterviewRepository interviewRepository;

    @PostMapping("/submit")
    public ResponseEntity<String> submitInterview(@RequestParam String name, @RequestBody String response) {
        try {
            Interview interview = new Interview();
            interview.setCandidateName(name);
            interview.setUserResponse(response);
            interview.setAiFeedback("Excellent work! Your technical depth is impressive."); // Mock feedback
            interview.setScore(85);

            interviewRepository.save(interview);
            return ResponseEntity.ok("Interview results saved successfully to MySQL!");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error saving to DB: " + e.getMessage());
        }
    }

    @GetMapping("/all")
    public List<Interview> getAllInterviews() {
        return interviewRepository.findAll();
    }
}