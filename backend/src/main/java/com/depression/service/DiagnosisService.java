package com.depression.service;

import com.depression.dto.DiagnosisSubmitRequest;
import com.depression.entity.DiagnosisRecord;
import com.depression.entity.Questionnaire;
import com.depression.repository.DiagnosisRecordRepository;
import com.depression.repository.QuestionnaireRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class DiagnosisService {
    private final DiagnosisRecordRepository diagnosisRecordRepository;
    private final QuestionnaireRepository questionnaireRepository;
    private final ObjectMapper objectMapper;

    public DiagnosisRecord submit(Long userId, DiagnosisSubmitRequest request) {
        // 验证问卷存在
        Questionnaire questionnaire = questionnaireRepository.findById(request.getQuestionnaireId())
                .orElseThrow(() -> new RuntimeException("问卷不存在"));
        
        // 在后端计算分数
        int score = calculateScore(questionnaire, request.getAnswers());
        
        DiagnosisRecord record = new DiagnosisRecord();
        record.setUserId(userId);
        record.setQuestionnaireId(request.getQuestionnaireId());
        record.setAnswers(toJson(request.getAnswers()));
        record.setScore(score);
        
        calculateResult(record);
        log.info("保存诊断记录, 用户ID: {}, 得分: {}", userId, score);
        return diagnosisRecordRepository.save(record);
    }

    private int calculateScore(Questionnaire questionnaire, Map<Integer, Integer> answers) {
        try {
            List<Map<String, Object>> questions = objectMapper.readValue(
                    questionnaire.getQuestions(), new TypeReference<>() {});
            
            int totalScore = 0;
            for (Map<String, Object> question : questions) {
                Integer questionId = (Integer) question.get("id");
                Integer selectedValue = answers.get(questionId);
                if (selectedValue != null) {
                    // 验证选项值是否有效
                    @SuppressWarnings("unchecked")
                    List<Map<String, Object>> options = (List<Map<String, Object>>) question.get("options");
                    boolean validOption = options.stream()
                            .anyMatch(opt -> selectedValue.equals(opt.get("value")));
                    if (validOption) {
                        totalScore += selectedValue;
                    }
                }
            }
            return totalScore;
        } catch (Exception e) {
            log.error("计算分数失败", e);
            throw new RuntimeException("计算分数失败");
        }
    }

    private String toJson(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            return "{}";
        }
    }

    private void calculateResult(DiagnosisRecord record) {
        int score = record.getScore();
        String level;
        String suggestion;
        
        if (score <= 4) {
            level = "无抑郁";
            suggestion = "您目前的心理状态良好，请继续保持积极乐观的生活态度，注意劳逸结合。";
        } else if (score <= 9) {
            level = "轻度抑郁";
            suggestion = "您可能存在轻度抑郁倾向，建议多参加户外活动，与亲友交流，保持规律作息。如症状持续，建议咨询专业心理医生。";
        } else if (score <= 14) {
            level = "中度抑郁";
            suggestion = "您可能存在中度抑郁症状，建议尽快寻求专业心理咨询或医疗帮助，同时注意自我调节，避免独处。";
        } else {
            level = "重度抑郁";
            suggestion = "您的测评结果显示可能存在重度抑郁症状，强烈建议立即就医，寻求专业精神科医生的帮助。请记住，抑郁症是可以治疗的。";
        }
        
        record.setLevel(level);
        record.setSuggestion(suggestion);
    }

    public List<DiagnosisRecord> findByUserId(Long userId) {
        return diagnosisRecordRepository.findByUserIdOrderByCreateTimeDesc(userId);
    }

    public List<DiagnosisRecord> findAll() {
        return diagnosisRecordRepository.findAll();
    }

    public Optional<DiagnosisRecord> findById(Long id) {
        return diagnosisRecordRepository.findById(id);
    }

    public Optional<DiagnosisRecord> findByIdAndUserId(Long id, Long userId) {
        return diagnosisRecordRepository.findByIdAndUserId(id, userId);
    }

    public void delete(Long id) {
        diagnosisRecordRepository.deleteById(id);
    }

    public long count() {
        return diagnosisRecordRepository.countTotal();
    }

    public Map<String, Long> countByLevel() {
        Map<String, Long> result = new HashMap<>();
        List<Object[]> data = diagnosisRecordRepository.countByLevel();
        for (Object[] row : data) {
            result.put((String) row[0], (Long) row[1]);
        }
        return result;
    }
}
