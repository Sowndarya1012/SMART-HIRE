package com.example.demo.controller;

import com.example.demo.entity.Interview;
import com.example.demo.repository.InterviewRepository;
import com.example.demo.service.CodeExecutionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/code")
@CrossOrigin(origins = "*")
public class CodeExecutionController {

    @Autowired
    private CodeExecutionService codeExecutionService;

    @Autowired
    private InterviewRepository interviewRepository;

    @PostMapping("/execute")
    public String execute(@RequestBody String code, @RequestParam String name, @RequestParam String lang) {
        // Dynamic expectation based on language
        String expected = "Java!";
        if (lang.equals("python")) expected = "Hello Python!";
        if (lang.equals("cpp")) expected = "Hello C++!";

        String output = codeExecutionService.executeWithValidation(code, expected, lang);

        // Save to Database
        Interview record = new Interview();
        record.setCandidateName(name);
        record.setAiFeedback("Language: " + lang + " | " + output);
        record.setScore(output.contains("✅ PASSED") ? 100 : 40);
        interviewRepository.save(record);

        return output;
    }
}