<template>
  <div class="home">
    <div class="welcome-section">
      <h2>欢迎使用抑郁症诊疗系统</h2>
      <p>通过专业的心理测评问卷，帮助您了解自己的心理健康状况</p>
    </div>

    <div class="questionnaire-section">
      <h3>可用问卷</h3>
      <div class="questionnaire-list" v-loading="loading">
        <div v-for="item in questionnaires" :key="item.id" class="questionnaire-card" @click="startTest(item.id)">
          <div class="card-icon">📋</div>
          <div class="card-content">
            <h4>{{ item.title }}</h4>
            <p>{{ item.description }}</p>
          </div>
          <el-button type="primary" round>开始测评</el-button>
        </div>
        <div v-if="!loading && questionnaires.length === 0" class="no-data">
          <p>暂无可用问卷</p>
        </div>
      </div>
    </div>

    <div class="info-section">
      <el-row :gutter="20">
        <el-col :span="8">
          <div class="info-card">
            <div class="info-icon">🔒</div>
            <h4>隐私保护</h4>
            <p>您的测评数据将被严格保密，仅供个人查看</p>
          </div>
        </el-col>
        <el-col :span="8">
          <div class="info-card">
            <div class="info-icon">📊</div>
            <h4>专业评估</h4>
            <p>采用国际通用的PHQ-9量表进行科学评估</p>
          </div>
        </el-col>
        <el-col :span="8">
          <div class="info-card">
            <div class="info-icon">💡</div>
            <h4>专业建议</h4>
            <p>根据测评结果提供针对性的健康建议</p>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import api from '../api'

const router = useRouter()
const questionnaires = ref([])
const loading = ref(false)

const loadData = async () => {
  loading.value = true
  try {
    const res = await api.get('/diagnosis/questionnaires')
    questionnaires.value = res.data
  } finally {
    loading.value = false
  }
}

const startTest = (id) => {
  router.push(`/questionnaire/${id}`)
}

onMounted(loadData)
</script>

<style scoped>
.home {
  padding: 10px 0;
}
.welcome-section {
  text-align: center;
  padding: 30px 16px;
  background: white;
  border-radius: 16px;
  margin-bottom: 20px;
  box-shadow: 0 4px 20px rgba(0,0,0,0.05);
}
.welcome-section h2 {
  color: #303133;
  font-size: 22px;
  margin-bottom: 10px;
}
.welcome-section p {
  color: #909399;
  font-size: 14px;
}
.questionnaire-section {
  margin-bottom: 20px;
}
.questionnaire-section h3 {
  color: #303133;
  margin-bottom: 16px;
  font-size: 18px;
}
.questionnaire-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}
.questionnaire-card {
  display: flex;
  align-items: center;
  padding: 16px;
  background: white;
  border-radius: 12px;
  box-shadow: 0 4px 20px rgba(0,0,0,0.05);
  cursor: pointer;
  transition: all 0.3s;
}
.questionnaire-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 30px rgba(0,0,0,0.1);
}
.card-icon {
  font-size: 32px;
  margin-right: 12px;
  flex-shrink: 0;
}
.card-content {
  flex: 1;
  min-width: 0;
}
.card-content h4 {
  color: #303133;
  font-size: 16px;
  margin-bottom: 6px;
}
.card-content p {
  color: #909399;
  font-size: 13px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}
.no-data {
  text-align: center;
  padding: 40px 20px;
  background: white;
  border-radius: 12px;
  color: #909399;
}
.info-section {
  margin-top: 16px;
}
.info-card {
  background: white;
  padding: 20px 16px;
  border-radius: 12px;
  text-align: center;
  box-shadow: 0 4px 20px rgba(0,0,0,0.05);
  margin-bottom: 12px;
}
.info-icon {
  font-size: 32px;
  margin-bottom: 12px;
}
.info-card h4 {
  color: #303133;
  margin-bottom: 8px;
  font-size: 15px;
}
.info-card p {
  color: #909399;
  font-size: 13px;
  line-height: 1.6;
}

@media (max-width: 768px) {
  .welcome-section {
    padding: 24px 16px;
  }
  .welcome-section h2 {
    font-size: 20px;
  }
  .questionnaire-card {
    flex-direction: column;
    text-align: center;
    padding: 20px 16px;
  }
  .card-icon {
    margin-right: 0;
    margin-bottom: 12px;
  }
  .card-content {
    width: 100%;
  }
  .card-content p {
    -webkit-line-clamp: 3;
  }
  .questionnaire-card .el-button {
    margin-top: 12px;
    width: 100%;
  }
  .info-section :deep(.el-col) {
    margin-bottom: 0;
  }
}
</style>
