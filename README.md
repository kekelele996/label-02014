# 抑郁症诊疗系统

基于 Spring Boot + Vue 技术栈开发的抑郁症诊疗系统，包含后端服务、管理后台和用户端三个子项目。

## 1 How to Run

```bash
# 一键构建并启动所有服务
docker-compose up --build -d

# 查看服务状态
docker-compose ps

# 查看日志
docker-compose logs -f

# 停止服务
docker-compose down
```

## 2 Services

| 服务 | 端口 | 说明 |
|------|------|------|
| frontend-admin | 8081 | 管理后台前端 |
| frontend-user | 8082 | 用户端前端 |
| backend | 内网 | 后端API服务 |
| mysql | 内网 | MySQL数据库 |

## 3 测试

### 管理后台
- 访问地址: http://localhost:8081
- 默认账号: admin
- 默认密码: admin123

### 用户端
- 访问地址: http://localhost:8082
- 可注册新用户或使用测试账号
- 测试账号: user / user123

### 功能测试
1. 管理后台：用户管理、问卷管理、诊疗记录管理、数据统计
2. 用户端：用户注册登录、抑郁自测问卷、查看诊疗记录、个人中心
