<template>
  <div class="profile">
    <div class="page-header">
      <h2>个人中心</h2>
      <p>管理您的个人信息</p>
    </div>

    <el-card class="profile-card" shadow="hover">
      <el-form :model="form" label-width="100px" v-loading="loading">
        <el-form-item label="用户名">
          <el-input v-model="form.username" disabled />
        </el-form-item>
        <el-form-item label="真实姓名">
          <el-input v-model="form.realName" placeholder="请输入真实姓名" />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="form.phone" placeholder="请输入手机号" />
        </el-form-item>
        <el-form-item label="性别">
          <el-radio-group v-model="form.gender">
            <el-radio value="男">男</el-radio>
            <el-radio value="女">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="年龄">
          <el-input-number v-model="form.age" :min="1" :max="120" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSave" :loading="saving">保存修改</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card class="password-card" shadow="hover">
      <template #header>
        <span>修改密码</span>
      </template>
      <el-form :model="passwordForm" label-width="100px">
        <el-form-item label="新密码">
          <el-input v-model="passwordForm.password" type="password" placeholder="请输入新密码" show-password />
        </el-form-item>
        <el-form-item label="确认密码">
          <el-input v-model="passwordForm.confirmPassword" type="password" placeholder="请再次输入新密码" show-password />
        </el-form-item>
        <el-form-item>
          <el-button type="warning" @click="handleChangePassword" :loading="changingPassword">修改密码</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import api from '../api'

const loading = ref(false)
const saving = ref(false)
const changingPassword = ref(false)
const form = ref({})
const passwordForm = reactive({
  password: '',
  confirmPassword: ''
})

const loadData = async () => {
  loading.value = true
  try {
    const res = await api.get('/user/info')
    form.value = res.data
  } finally {
    loading.value = false
  }
}

const handleSave = async () => {
  saving.value = true
  try {
    const res = await api.put('/user/update', form.value)
    // 保留 token
    const oldUser = JSON.parse(localStorage.getItem('user'))
    localStorage.setItem('user', JSON.stringify({ ...res.data, token: oldUser.token }))
    ElMessage.success('保存成功')
  } finally {
    saving.value = false
  }
}

const handleChangePassword = async () => {
  ElMessage.info('密码修改功能暂未开放')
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
.profile-card {
  max-width: 600px;
  margin: 0 auto 20px;
}
.password-card {
  max-width: 600px;
  margin: 0 auto;
}

@media (max-width: 768px) {
  .profile-card,
  .password-card {
    margin-left: 0;
    margin-right: 0;
  }
  .profile-card :deep(.el-form-item__label),
  .password-card :deep(.el-form-item__label) {
    width: 80px !important;
  }
}
</style>
