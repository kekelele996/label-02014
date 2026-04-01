<template>
  <div class="records">
    <div class="page-header">
      <h2>诊断记录</h2>
      <p>查看您的历史测评记录</p>
    </div>

    <div class="records-list" v-loading="loading">
      <div v-for="record in records" :key="record.id" class="record-card" @click="viewDetail(record.id)">
        <div class="record-info">
          <div class="record-date">{{ formatDate(record.createTime) }}</div>
          <div class="record-score">得分：{{ record.score }}</div>
        </div>
        <div class="record-level">
          <el-tag :type="getLevelType(record.level)" size="large">{{ record.level }}</el-tag>
        </div>
        <el-icon class="arrow-icon"><ArrowRight /></el-icon>
      </div>

      <div v-if="!loading && records.length === 0" class="no-data">
        <div class="no-data-icon">📋</div>
        <p>暂无诊断记录</p>
        <el-button type="primary" @click="goHome">去做测评</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ArrowRight } from '@element-plus/icons-vue'
import api from '../api'

const router = useRouter()
const loading = ref(false)
const records = ref([])

const getLevelType = (level) => {
  const types = {
    '无抑郁': 'success',
    '轻度抑郁': 'warning',
    '中度抑郁': 'danger',
    '重度抑郁': 'info'
  }
  return types[level] || 'primary'
}

const formatDate = (dateStr) => {
  if (!dateStr) return ''
  const date = new Date(dateStr)
  return date.toLocaleString('zh-CN')
}

const loadData = async () => {
  loading.value = true
  try {
    const res = await api.get('/diagnosis/records')
    records.value = res.data
  } finally {
    loading.value = false
  }
}

const viewDetail = (id) => {
  router.push(`/result/${id}`)
}

const goHome = () => {
  router.push('/home')
}

onMounted(loadData)
</script>

<style scoped>
.page-header {
  text-align: center;
  margin-bottom: 20px;
}
.page-header h2 {
  color: #303133;
  font-size: 20px;
  margin-bottom: 6px;
}
.page-header p {
  color: #909399;
  font-size: 13px;
}
.records-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}
.record-card {
  display: flex;
  align-items: center;
  padding: 16px;
  background: white;
  border-radius: 12px;
  box-shadow: 0 4px 20px rgba(0,0,0,0.05);
  cursor: pointer;
  transition: all 0.3s;
}
.record-card:hover {
  transform: translateX(4px);
  box-shadow: 0 8px 30px rgba(0,0,0,0.1);
}
.record-info {
  flex: 1;
  min-width: 0;
}
.record-date {
  color: #303133;
  font-size: 14px;
  font-weight: 500;
  margin-bottom: 4px;
}
.record-score {
  color: #909399;
  font-size: 13px;
}
.record-level {
  margin-right: 12px;
  flex-shrink: 0;
}
.arrow-icon {
  color: #c0c4cc;
  font-size: 18px;
  flex-shrink: 0;
}
.no-data {
  text-align: center;
  padding: 60px 20px;
  background: white;
  border-radius: 12px;
}
.no-data-icon {
  font-size: 50px;
  margin-bottom: 16px;
}
.no-data p {
  color: #909399;
  margin-bottom: 16px;
  font-size: 14px;
}

@media (max-width: 768px) {
  .record-card {
    padding: 14px 12px;
  }
  .record-date {
    font-size: 13px;
  }
  .record-score {
    font-size: 12px;
  }
  .record-level :deep(.el-tag) {
    font-size: 12px;
    padding: 0 8px;
  }
}
</style>
