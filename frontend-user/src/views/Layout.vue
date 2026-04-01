<template>
  <div class="layout">
    <header class="header">
      <div class="header-content">
        <div class="logo">
          <h1>抑郁症诊疗系统</h1>
        </div>
        <nav class="nav">
          <router-link to="/home" class="nav-item">首页</router-link>
          <router-link to="/records" class="nav-item">诊断记录</router-link>
          <router-link to="/profile" class="nav-item">个人中心</router-link>
          <el-button type="danger" text @click="handleLogout">退出</el-button>
        </nav>
      </div>
    </header>
    <main class="main">
      <router-view />
    </main>
    <footer class="footer">
      <p>温馨提示：本系统仅供初步筛查参考，如有需要请及时就医</p>
    </footer>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'

const router = useRouter()

const handleLogout = () => {
  localStorage.removeItem('user')
  router.push('/login')
}
</script>

<style scoped>
.layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}
.header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 0 20px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}
.header-content {
  max-width: 1200px;
  margin: 0 auto;
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.logo h1 {
  color: white;
  font-size: 18px;
  font-weight: 600;
  white-space: nowrap;
}
.nav {
  display: flex;
  align-items: center;
  gap: 4px;
  flex-shrink: 0;
}
.nav-item {
  color: rgba(255,255,255,0.9);
  text-decoration: none;
  padding: 6px 10px;
  border-radius: 6px;
  transition: all 0.3s;
  white-space: nowrap;
  font-size: 14px;
}
.nav-item:hover, .nav-item.router-link-active {
  background: rgba(255,255,255,0.2);
  color: white;
}
.main {
  flex: 1;
  max-width: 1200px;
  width: 100%;
  margin: 0 auto;
  padding: 20px 16px;
  box-sizing: border-box;
}
.footer {
  background: #f5f7fa;
  padding: 16px;
  text-align: center;
  color: #909399;
  font-size: 12px;
}

@media (max-width: 768px) {
  .header {
    padding: 0 12px;
  }
  .header-content {
    height: 56px;
  }
  .logo h1 {
    font-size: 16px;
  }
  .nav {
    gap: 2px;
  }
  .nav-item {
    padding: 6px 8px;
    font-size: 13px;
  }
  .main {
    padding: 16px 12px;
  }
}

@media (max-width: 480px) {
  .logo h1 {
    font-size: 14px;
  }
  .nav-item {
    padding: 5px 6px;
    font-size: 12px;
  }
}
</style>
