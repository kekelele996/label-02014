抑郁症诊疗系统代码理解分析

一、后端用户认证流程
1. 注册流程：用户通过UserController的/register接口提交注册信息，UserService调用passwordEncoder加密密码后保存到数据库，设置角色为普通用户，状态为启用。
2. 登录流程：用户提交登录请求到UserController的/login接口，UserService验证用户名和密码，密码通过BCryptPasswordEncoder验证，检查账号状态，成功后JwtUtil生成包含用户ID、用户名、角色的JWT token，有效期24小时。
3. 认证配置：SecurityConfig配置Spring Security，禁用CSRF，启用CORS，设置会话策略为无状态，配置公开接口（登录、注册、问卷列表），需要认证的接口，管理员接口需要ADMIN角色。
4. 验证流程：JwtAuthFilter拦截请求，从Authorization header提取Bearer token，JwtUtil验证token有效性，提取用户信息，构建Authentication对象存入SecurityContextHolder，后续接口可通过Authentication获取用户ID。

二、抑郁测评业务流程
1. 前端交互：Questionnaire.vue使用Vue 3 Composition API，通过ref和computed管理响应式数据。加载问卷数据后解析问题列表，用户逐个选择答案，selectOption记录答案，nextQuestion验证必填性，submitTest提交答案到后端。
2. 后端接收：DiagnosisController的/submit接口接收请求，从Authentication获取当前用户ID，调用DiagnosisService处理。
3. 算分逻辑：DiagnosisService的calculateScore方法解析问卷JSON，遍历问题验证选项有效性，累加选中选项值计算总分。
4. 诊断建议：calculateResult方法根据总分分为四个等级，0-4分为无抑郁，5-9分为轻度抑郁，10-14分为中度抑郁，15分及以上为重度抑郁，每个等级对应不同的建议内容。
5. 存储记录：生成DiagnosisRecord对象，包含用户ID、问卷ID、答案、分数、等级、建议，保存到数据库。

三、模块协作与关联
1. 认证关联：测评业务的/submit、/records、/record/{id}接口在SecurityConfig中配置为需要认证，JwtAuthFilter验证用户身份后，DiagnosisController从Authentication获取用户ID，确保数据安全隔离。
2. 数据关联：诊断记录通过userId与用户关联，通过questionnaireId与问卷关联，用户只能查询自己的记录。
