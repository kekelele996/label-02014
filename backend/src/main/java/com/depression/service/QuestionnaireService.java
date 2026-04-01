package com.depression.service;

import com.depression.entity.Questionnaire;
import com.depression.repository.QuestionnaireRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class QuestionnaireService {
    private final QuestionnaireRepository questionnaireRepository;

    public Questionnaire save(Questionnaire questionnaire) {
        log.info("保存问卷: {}", questionnaire.getTitle());
        return questionnaireRepository.save(questionnaire);
    }

    public List<Questionnaire> findAll() {
        return questionnaireRepository.findAll();
    }

    public List<Questionnaire> findActive() {
        return questionnaireRepository.findByStatus(1);
    }

    public Optional<Questionnaire> findById(Long id) {
        return questionnaireRepository.findById(id);
    }

    public void delete(Long id) {
        questionnaireRepository.deleteById(id);
    }

    public long count() {
        return questionnaireRepository.count();
    }
}
