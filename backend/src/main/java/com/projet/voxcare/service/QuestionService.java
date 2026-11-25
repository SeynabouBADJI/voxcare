package com.projet.voxcare.service;

import com.projet.voxcare.model.Question;
import com.projet.voxcare.model.User;
import com.projet.voxcare.repository.QuestionRepository;
import com.projet.voxcare.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final UserRepository userRepository;


    public Question enregistrerQuestion(Question question, String ipAddress, Long userId) {
    // On lie la question à l'utilisateur
    User auteur = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
    
    question.setAuteur(auteur);
    question.setNumeroTelephoneHash(passwordEncoder.encode(ipAddress));
    question.setDateAppel(LocalDateTime.now());
    question.setEstTraitee(false);
    
    return questionRepository.save(question);
}

    public List<Question> getQuestionsNonTraitees() {
        return questionRepository.findByEstTraiteeFalse();
    }

    public  List<Question> getAllQuestions(){
        return questionRepository.findAll();
    }
    
    public List<Question> getQuestionsByUser(Long userId) {
    return questionRepository.findByAuteurId(userId);
}

    public Question repondreQuestion(Long id, String reponse) {
    Question question = questionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Question introuvable."));
    
    question.setReponse(reponse);
    question.setEstTraitee(true); // Une fois répondu, elle est traitée
    
    return questionRepository.save(question);
}

    public Question marquerCommeTraitee(Long questionId) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question introuvable."));
        question.setEstTraitee(true);
        return questionRepository.save(question);
    }
}