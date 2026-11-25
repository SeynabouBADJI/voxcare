package com.projet.voxcare.repository;

import com.projet.voxcare.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByEstTraiteeFalse();
    List<Question> findByLangueId(Long langueId);
    List<Question> findByAuteurId(Long userId);
}