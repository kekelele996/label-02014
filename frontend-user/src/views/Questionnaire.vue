<template>
  <div class="questionnaire" v-loading="loading">
    <div class="questionnaire-header">
      <h2>{{ questionnaire.title }}</h2>
      <p>{{ questionnaire.description }}</p>
      <div class="progress-info">
        <span>进度：{{ currentIndex + 1 }} / {{ questions.length }}</span>
        <el-progress :percentage="progress" :show-text="false" />
      </div>
    </div>

    <div class="question-card" v-if="currentQuestion">
      <div class="question-number">问题 {{ currentIndex + 1 }}</div>
      <div class="question-text">{{ currentQuestion.text }}</div>
      <div class="options">
        <div 
          v-for="option in currentQuestion.options" 
          :key="option.value"
          class="option-item"
          :class="{ selected: answers[currentQuestion.id] === option.value }"
          @click="selectOption(currentQuestion.id, option.value)"
        >
          <span class="option-radio"></span>
          <span class="option-text">{{ option.text }}</span>
        </div>
      </div>
    </div>

    <div class="actions">
      <el-button size="large" @click="prevQuestion" :disabled="currentIndex === 0">上一题</el-button>
      <el-button type="primary" size="large" @click="nextQuestion" v-if="currentIndex < questions.length - 1">下一题</el-button>
      <el-button type="success" size="large" @click="submitTest" v-else :loading="submitting">提交测评</el-button>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import api from '../api'

const route = useRoute()
const router = useRouter()
const loading = ref(false)
const submitting = ref(false)
const questionnaire = ref({})
const questions = ref([])
const currentIndex = ref(0)
const answers = ref({})

const currentQuestion = computed(() => questions.value[currentIndex.value])
const progress = computed(() => Math.round(((currentIndex.value + 1) / questions.value.length) * 100))

const loadData = async () => {
  loading.value = true
  try {
    const res = await api.get(`/diagnosis/questionnaire/${route.params.id}`)
    questionnaire.value = res.data
    questions.value = JSON.parse(res.data.questions)
  } finally {
    loading.value = false
  }
}

const selectOption = (questionId, value) => {
  answers.value[questionId] = value
}

const prevQuestion = () => {
  if (currentIndex.value > 0) {
    currentIndex.value--
  }
}

const nextQuestion = () => {
  if (answers.value[currentQuestion.value.id] === undefined) {
    ElMessage.warning('请选择一个选项')
    return
  }
  if (currentIndex.value < questions.value.length - 1) {
    currentIndex.value++
  }
}

const submitTest = async () => {
  if (answers.value[currentQuestion.value.id] === undefined) {
    ElMessage.warning('请选择一个选项')
    return
  }
  
  const unanswered = questions.value.filter(q => answers.value[q.id] === undefined)
  if (unanswered.length > 0) {
    ElMessage.warning('还有未回答的问题')
    return
  }

  submitting.value = true
  try {
    const res = await api.post('/diagnosis/submit', {
      questionnaireId: questionnaire.value.id,
      answers: answers.value
    })
    ElMessage.success('提交成功')
    router.push(`/result/${res.data.id}`)
  } finally {
    submitting.value = false
  }
}

onMounted(loadData)
</script>

<style scoped>
.questionnaire {
  max-width: 700px;
  margin: 0 auto;
}
.questionnaire-header {
  background: white;
  padding: 20px 16px;
  border-radius: 16px;
  margin-bottom: 16px;
  text-align: center;
  box-shadow: 0 4px 20px rgba(0,0,0,0.05);
}
.questionnaire-header h2 {
  color: #303133;
  margin-bottom: 8px;
  font-size: 18px;
}
.questionnaire-header p {
  color: #909399;
  margin-bottom: 16px;
  font-size: 13px;
}
.progress-info {
  display: flex;
  align-items: center;
  gap: 12px;
}
.progress-info span {
  color: #606266;
  white-space: nowrap;
  font-size: 13px;
}
.progress-info .el-progress {
  flex: 1;
}
.question-card {
  background: white;
  padding: 24px 16px;
  border-radius: 16px;
  margin-bottom: 16px;
  box-shadow: 0 4px 20px rgba(0,0,0,0.05);
}
.question-number {
  color: #409eff;
  font-size: 13px;
  margin-bottom: 10px;
}
.question-text {
  color: #303133;
  font-size: 17px;
  font-weight: 500;
  margin-bottom: 20px;
  line-height: 1.5;
}
.options {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.option-item {
  display: flex;
  align-items: center;
  padding: 14px 16px;
  border: 2px solid #e4e7ed;
  border-radius: 10px;
  cursor: pointer;
  transition: all 0.3s;
}
.option-item:hover {
  border-color: #409eff;
  background: #f0f5ff;
}
.option-item.selected {
  border-color: #409eff;
  background: #ecf5ff;
}
.option-radio {
  width: 18px;
  height: 18px;
  border: 2px solid #dcdfe6;
  border-radius: 50%;
  margin-right: 10px;
  transition: all 0.3s;
  flex-shrink: 0;
}
.option-item.selected .option-radio {
  border-color: #409eff;
  background: #409eff;
  box-shadow: inset 0 0 0 3px white;
}
.option-text {
  color: #606266;
  font-size: 14px;
}
.actions {
  display: flex;
  justify-content: center;
  gap: 12px;
}

@media (max-width: 768px) {
  .questionnaire-header {
    padding: 16px 14px;
  }
  .questionnaire-header h2 {
    font-size: 16px;
  }
  .question-card {
    padding: 20px 14px;
  }
  .question-text {
    font-size: 16px;
  }
  .option-item {
    padding: 12px 14px;
  }
  .option-text {
    font-size: 13px;
  }
  .actions {
    flex-direction: column;
    gap: 10px;
  }
  .actions .el-button {
    width: 100%;
    margin: 0;
  }
}
</style>
