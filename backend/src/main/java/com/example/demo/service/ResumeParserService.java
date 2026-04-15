package com.example.demo.service;

import org.apache.tika.Tika;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ResumeParserService {
    public String parseResume(MultipartFile file) throws Exception {
        Tika tika = new Tika();
        // Returns the extracted text content from the PDF
        return tika.parseToString(file.getInputStream());
    }
}