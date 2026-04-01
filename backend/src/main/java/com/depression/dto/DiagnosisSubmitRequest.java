package com.depression.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.Map;

@Data
public class DiagnosisSubmitRequest {
    @NotNull(message = "问卷ID不能为空")
    private Long questionnaireId;
    
    @NotNull(message = "答案不能为空")
    private Map<Integer, Integer> answers; // questionId -> selectedValue
}
