package com.projet.voxcare.controller;

import com.projet.voxcare.model.Question;
import com.projet.voxcare.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/questions")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class UserQuestionController {

    private final QuestionService questionService;

    @GetMapping
    public ResponseEntity<List<Question>> getMesQuestions(@RequestParam Long userId) {
        return ResponseEntity.ok(questionService.getQuestionsByUser(userId));
    }
}