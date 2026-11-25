package com.projet.voxcare.controller;

import com.projet.voxcare.model.Question;
import com.projet.voxcare.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/questions")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class AdminQuestionController {

    private final QuestionService questionService;

    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestions() {
        //return ResponseEntity.ok(questionService.getQuestionsNonTraitees());
            return ResponseEntity.ok(questionService.getAllQuestions()); 

    }

    @PutMapping("/{id}/traiter")
    public ResponseEntity<Question> traiterQuestion(@PathVariable Long id) {
        return ResponseEntity.ok(questionService.marquerCommeTraitee(id));
    }

    @PutMapping("/{id}/repondre")
    public ResponseEntity<Question> repondreQuestion(
            @PathVariable Long id, 
            @RequestBody Map<String, String> body) {
        
        String reponse = body.get("reponse");
        return ResponseEntity.ok(questionService.repondreQuestion(id, reponse));
    }
}