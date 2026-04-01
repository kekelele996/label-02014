<template>
  <div class="records">
    <el-card shadow="hover">
      <template #header>
        <span>诊断记录</span>
      </template>
      <el-table :data="records" stripe v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="userId" label="用户ID" width="100" />
        <el-table-column prop="questionnaireId" label="问卷ID" width="100" />
        <el-table-column prop="score" label="得分" width="80" />
        <el-table-column prop="level" label="抑郁程度" width="120">
          <template #default="{ row }">
            <el-tag :type="getLevelType(row.level)">{{ row.level }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="suggestion" label="建议" min-width="300" show-overflow-tooltip />
        <el-table-column prop="createTime" label="诊断时间" width="180" />
        <el-table-column label="操作" fixed="right" width="120">
          <template #default="{ row }">
            <el-button type="primary" text size="small" @click="handleView(row)">详情</el-button>
            <el-button type="danger" text size="small" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" title="诊断详情" width="600px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="记录ID">{{ currentRecord.id }}</el-descriptions-item>
        <el-descriptions-item label="用户ID">{{ currentRecord.userId }}</el-descriptions-item>
        <el-descriptions-item label="问卷ID">{{ currentRecord.questionnaireId }}</el-descriptions-item>
        <el-descriptions-item label="得分">{{ currentRecord.score }}</el-descriptions-item>
        <el-descriptions-item label="抑郁程度">
          <el-tag :type="getLevelType(currentRecord.level)">{{ currentRecord.level }}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="诊断时间">{{ currentRecord.createTime }}</el-descriptions-item>
        <el-descriptions-item label="建议" :span="2">{{ currentRecord.suggestion }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import api from '../api'

const records = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const currentRecord = ref({})

const getLevelType = (level) => {
  const types = {
    '无抑郁': 'success',
    '轻度抑郁': 'warning',
    '中度抑郁': 'danger',
    '重度抑郁': 'info'
  }
  return types[level] || 'primary'
}

const loadData = async () => {
  loading.value = true
  try {
    const res = await api.get('/admin/records')
    records.value = res.data
  } finally {
    loading.value = false
  }
}

const handleView = (row) => {
  currentRecord.value = row
  dialogVisible.value = true
}

const handleDelete = async (row) => {
  await ElMessageBox.confirm('确定删除该记录吗？', '提示', { type: 'warning' })
  await api.delete(`/admin/record/${row.id}`)
  ElMessage.success('删除成功')
  loadData()
}

onMounted(loadData)
</script>
