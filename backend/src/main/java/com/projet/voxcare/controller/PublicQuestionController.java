package com.projet.voxcare.controller;

import com.projet.voxcare.model.Question;
import com.projet.voxcare.service.QuestionService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public/questions")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class PublicQuestionController {

    private final QuestionService questionService;

    @PostMapping
    public ResponseEntity<Question> poserQuestion(
            @RequestBody Question question,
            @RequestParam Long userId,
            HttpServletRequest request) {
        
        String ipAddress = request.getRemoteAddr();
        
        // ✅ On passe bien le userId en 3ème paramètre
        return ResponseEntity.ok(questionService.enregistrerQuestion(question, ipAddress, userId));
    }
}