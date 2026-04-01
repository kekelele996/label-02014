<template>
  <div class="questionnaires">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <span>问卷管理</span>
          <el-button type="primary" @click="handleAdd">新增问卷</el-button>
        </div>
      </template>
      <el-table :data="questionnaires" stripe v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="title" label="问卷标题" min-width="200" />
        <el-table-column prop="description" label="描述" min-width="300" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'info'">
              {{ row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" fixed="right" width="160">
          <template #default="{ row }">
            <el-button type="primary" text size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button type="danger" text size="small" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑问卷' : '新增问卷'" width="700px">
      <el-form :model="editForm" label-width="80px">
        <el-form-item label="标题">
          <el-input v-model="editForm.title" placeholder="请输入问卷标题" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="editForm.description" type="textarea" :rows="3" placeholder="请输入问卷描述" />
        </el-form-item>
        <el-form-item label="问题">
          <el-input v-model="editForm.questions" type="textarea" :rows="10" placeholder="请输入JSON格式的问题数据" />
        </el-form-item>
        <el-form-item label="状态">
          <el-switch v-model="editForm.status" :active-value="1" :inactive-value="0" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import api from '../api'

const questionnaires = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const editForm = ref({})

const loadData = async () => {
  loading.value = true
  try {
    const res = await api.get('/admin/questionnaires')
    questionnaires.value = res.data
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  isEdit.value = false
  editForm.value = { title: '', description: '', questions: '[]', status: 1 }
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  editForm.value = { ...row }
  dialogVisible.value = true
}

const handleSave = async () => {
  try {
    JSON.parse(editForm.value.questions)
  } catch {
    ElMessage.error('问题格式不正确，请输入有效的JSON')
    return
  }
  
  if (isEdit.value) {
    await api.put('/admin/questionnaire', editForm.value)
  } else {
    await api.post('/admin/questionnaire', editForm.value)
  }
  ElMessage.success('保存成功')
  dialogVisible.value = false
  loadData()
}

const handleDelete = async (row) => {
  await ElMessageBox.confirm('确定删除该问卷吗？', '提示', { type: 'warning' })
  await api.delete(`/admin/questionnaire/${row.id}`)
  ElMessage.success('删除成功')
  loadData()
}

onMounted(loadData)
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
