<template>
  <div class="result" v-loading="loading">
    <div class="result-card">
      <div class="result-header">
        <div class="result-icon" :class="levelClass">
          {{ levelIcon }}
        </div>
        <h2>测评结果</h2>
      </div>
      
      <div class="score-section">
        <div class="score-value">{{ record.score }}</div>
        <div class="score-label">总分</div>
      </div>

      <div class="level-section">
        <el-tag :type="levelType" size="large">{{ record.level }}</el-tag>
      </div>

      <div class="suggestion-section">
        <h3>专业建议</h3>
        <p>{{ record.suggestion }}</p>
      </div>

      <div class="actions">
        <el-button type="primary" size="large" @click="goHome">返回首页</el-button>
        <el-button size="large" @click="goRecords">查看历史记录</el-button>
      </div>

      <div class="disclaimer">
        <p>⚠️ 本测评结果仅供参考，不能替代专业医疗诊断。如您感到困扰，请及时寻求专业帮助。</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import api from '../api'

const route = useRoute()
const router = useRouter()
const loading = ref(false)
const record = ref({})

const levelType = computed(() => {
  const types = {
    '无抑郁': 'success',
    '轻度抑郁': 'warning',
    '中度抑郁': 'danger',
    '重度抑郁': 'info'
  }
  return types[record.value.level] || 'primary'
})

const levelClass = computed(() => {
  const classes = {
    '无抑郁': 'level-none',
    '轻度抑郁': 'level-mild',
    '中度抑郁': 'level-moderate',
    '重度抑郁': 'level-severe'
  }
  return classes[record.value.level] || ''
})

const levelIcon = computed(() => {
  const icons = {
    '无抑郁': '😊',
    '轻度抑郁': '😐',
    '中度抑郁': '😔',
    '重度抑郁': '😢'
  }
  return icons[record.value.level] || '📋'
})

const loadData = async () => {
  loading.value = true
  try {
    const res = await api.get(`/diagnosis/record/${route.params.id}`)
    record.value = res.data
  } finally {
    loading.value = false
  }
}

const goHome = () => router.push('/home')
const goRecords = () => router.push('/records')

onMounted(loadData)
</script>

<style scoped>
.result {
  max-width: 600px;
  margin: 0 auto;
}
.result-card {
  background: white;
  padding: 36px 24px;
  border-radius: 20px;
  text-align: center;
  box-shadow: 0 10px 40px rgba(0,0,0,0.08);
}
.result-header {
  margin-bottom: 24px;
}
.result-icon {
  width: 70px;
  height: 70px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 36px;
  margin: 0 auto 16px;
}
.level-none { background: linear-gradient(135deg, #67c23a, #85ce61); }
.level-mild { background: linear-gradient(135deg, #e6a23c, #f0c78a); }
.level-moderate { background: linear-gradient(135deg, #f56c6c, #f89898); }
.level-severe { background: linear-gradient(135deg, #909399, #b4b4b4); }
.result-header h2 {
  color: #303133;
  font-size: 20px;
}
.score-section {
  margin-bottom: 16px;
}
.score-value {
  font-size: 48px;
  font-weight: bold;
  color: #303133;
  line-height: 1.2;
}
.score-label {
  color: #909399;
  font-size: 14px;
}
.level-section {
  margin-bottom: 24px;
}
.suggestion-section {
  background: #f5f7fa;
  padding: 20px 16px;
  border-radius: 12px;
  margin-bottom: 24px;
  text-align: left;
}
.suggestion-section h3 {
  color: #303133;
  margin-bottom: 10px;
  font-size: 15px;
}
.suggestion-section p {
  color: #606266;
  line-height: 1.7;
  font-size: 14px;
}
.actions {
  display: flex;
  justify-content: center;
  gap: 12px;
  margin-bottom: 24px;
}
.disclaimer {
  padding: 14px;
  background: #fef0f0;
  border-radius: 8px;
}
.disclaimer p {
  color: #f56c6c;
  font-size: 12px;
  margin: 0;
  line-height: 1.5;
}

@media (max-width: 768px) {
  .result-card {
    padding: 28px 16px;
  }
  .result-icon {
    width: 60px;
    height: 60px;
    font-size: 30px;
  }
  .result-header h2 {
    font-size: 18px;
  }
  .score-value {
    font-size: 40px;
  }
  .suggestion-section {
    padding: 16px 14px;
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
