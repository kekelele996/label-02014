<template>
  <el-container class="layout-container">
    <el-aside width="220px" class="aside">
      <div class="logo">
        <h3>抑郁症诊疗系统</h3>
      </div>
      <el-menu :default-active="route.path" router background-color="#304156" text-color="#bfcbd9" active-text-color="#409EFF">
        <el-menu-item index="/dashboard">
          <el-icon><DataAnalysis /></el-icon>
          <template #title>数据统计</template>
        </el-menu-item>
        <el-menu-item index="/users">
          <el-icon><User /></el-icon>
          <template #title>用户管理</template>
        </el-menu-item>
        <el-menu-item index="/questionnaires">
          <el-icon><Document /></el-icon>
          <template #title>问卷管理</template>
        </el-menu-item>
        <el-menu-item index="/records">
          <el-icon><List /></el-icon>
          <template #title>诊断记录</template>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="header">
        <span>欢迎，{{ admin?.realName || admin?.username }}</span>
        <el-button type="danger" text @click="handleLogout">退出登录</el-button>
      </el-header>
      <el-main class="main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { DataAnalysis, User, Document, List } from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()

const admin = computed(() => {
  const data = localStorage.getItem('admin')
  return data ? JSON.parse(data) : null
})

const handleLogout = () => {
  localStorage.removeItem('admin')
  router.push('/login')
}
</script>

<style scoped>
.layout-container {
  min-height: 100vh;
}
.aside {
  background-color: #304156;
}
.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #263445;
}
.logo h3 {
  color: #fff;
  font-size: 16px;
}
.header {
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  box-shadow: 0 1px 4px rgba(0,0,0,0.1);
}
.main {
  background-color: #f5f7fa;
  padding: 20px;
}
</style>
