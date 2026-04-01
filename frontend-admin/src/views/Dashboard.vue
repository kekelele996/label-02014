<template>
  <div class="dashboard">
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon user-icon"><el-icon><User /></el-icon></div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.userCount || 0 }}</div>
            <div class="stat-label">用户总数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon questionnaire-icon"><el-icon><Document /></el-icon></div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.questionnaireCount || 0 }}</div>
            <div class="stat-label">问卷数量</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon record-icon"><el-icon><List /></el-icon></div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.recordCount || 0 }}</div>
            <div class="stat-label">诊断记录</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon today-icon"><el-icon><Calendar /></el-icon></div>
          <div class="stat-info">
            <div class="stat-value">{{ todayCount }}</div>
            <div class="stat-label">今日诊断</div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card shadow="hover">
          <template #header>
            <span>抑郁程度分布</span>
          </template>
          <div class="level-stats">
            <div v-for="(count, level) in stats.levelStats" :key="level" class="level-item">
              <span class="level-name">{{ level }}</span>
              <el-progress :percentage="getPercentage(count)" :color="getLevelColor(level)" />
              <span class="level-count">{{ count }}人</span>
            </div>
            <div v-if="!stats.levelStats || Object.keys(stats.levelStats).length === 0" class="no-data">
              暂无数据
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="hover">
          <template #header>
            <span>系统说明</span>
          </template>
          <div class="system-info">
            <p>本系统用于抑郁症的初步筛查和诊疗管理，主要功能包括：</p>
            <ul>
              <li>用户管理：管理系统用户信息</li>
              <li>问卷管理：管理抑郁症筛查问卷</li>
              <li>诊断记录：查看用户的诊断历史</li>
              <li>数据统计：统计分析诊断数据</li>
            </ul>
            <p class="warning">注意：本系统仅供初步筛查参考，不能替代专业医疗诊断。</p>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { User, Document, List, Calendar } from '@element-plus/icons-vue'
import api from '../api'

const stats = ref({})
const todayCount = ref(0)

const getPercentage = (count) => {
  const total = stats.value.recordCount || 1
  return Math.round((count / total) * 100)
}

const getLevelColor = (level) => {
  const colors = {
    '无抑郁': '#67c23a',
    '轻度抑郁': '#e6a23c',
    '中度抑郁': '#f56c6c',
    '重度抑郁': '#909399'
  }
  return colors[level] || '#409eff'
}

onMounted(async () => {
  const res = await api.get('/admin/statistics')
  stats.value = res.data
})
</script>

<style scoped>
.stat-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 24px 20px;
  text-align: center;
}
.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 28px;
  color: white;
  margin-bottom: 16px;
}
.user-icon { background: linear-gradient(135deg, #667eea, #764ba2); }
.questionnaire-icon { background: linear-gradient(135deg, #f093fb, #f5576c); }
.record-icon { background: linear-gradient(135deg, #4facfe, #00f2fe); }
.today-icon { background: linear-gradient(135deg, #43e97b, #38f9d7); }
.stat-info {
  text-align: center;
}
.stat-value {
  font-size: 32px;
  font-weight: bold;
  color: #303133;
  line-height: 1.2;
}
.stat-label {
  color: #909399;
  font-size: 14px;
  margin-top: 4px;
}
.level-stats {
  padding: 10px 0;
}
.level-item {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
}
.level-name {
  width: 80px;
  color: #606266;
}
.level-count {
  width: 60px;
  text-align: right;
  color: #909399;
}
.level-item .el-progress {
  flex: 1;
  margin: 0 12px;
}
.no-data {
  text-align: center;
  color: #909399;
  padding: 40px 0;
}
.system-info {
  line-height: 2;
  color: #606266;
}
.system-info ul {
  padding-left: 20px;
}
.system-info .warning {
  color: #e6a23c;
  margin-top: 16px;
}
</style>
