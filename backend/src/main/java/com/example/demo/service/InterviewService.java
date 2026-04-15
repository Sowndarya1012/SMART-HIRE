package com.example.demo.service;

import com.example.demo.entity.Interview;
import com.example.demo.repository.InterviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.HashMap;

@Service
public class InterviewService {

    @Autowired
    private InterviewRepository interviewRepository;

    /**
     * Analyzes the candidate's response for confidence based on filler words.
     */
    public Map<String, Object> analyzeResponse(String answer) {
        if (answer == null || answer.isEmpty()) {
            Map<String, Object> errorResult = new HashMap<>();
            errorResult.put("confidenceScore", 0);
            errorResult.put("feedback", "No response detected. Please try speaking again.");
            return errorResult;
        }

        String lowerAnswer = answer.toLowerCase();
        // Common filler words indicating hesitation
        String[] fillerWords = {"um", "uh", "actually", "basically", "like", "sort of", "maybe"};

        long fillerCount = 0;
        for (String word : fillerWords) {
            // Check for occurrences to simulate NLP confidence scoring
            if (lowerAnswer.contains(word)) {
                fillerCount++;
            }
        }

        // Scoring: 100 base, deduct 10 points per filler word
        int confidenceScore = 100 - (int) (fillerCount * 10);
        confidenceScore = Math.max(0, confidenceScore);

        Map<String, Object> result = new HashMap<>();
        result.put("confidenceScore", confidenceScore);

        // Generate constructive AI feedback
        String feedback = fillerCount > 2
                ? "Improvement Needed: You used " + fillerCount + " filler words. Try to pause instead of using 'um' or 'like'."
                : "Excellent Delivery: Your response was clear and showed high confidence.";

        result.put("feedback", feedback);

        return result;
    }

    /**
     * Evaluates the response and saves the record to MySQL.
     */
    public Interview evaluateAndSave(String name, String response) {
        Map<String, Object> analysis = analyzeResponse(response);

        Interview record = new Interview();
        record.setCandidateName(name != null ? name : "Anonymous");
        record.setScore((int) analysis.get("confidenceScore"));
        record.setAiFeedback((String) analysis.get("feedback"));

        // Save to MySQL so Admin can view it later
        return interviewRepository.save(record);
    }
}