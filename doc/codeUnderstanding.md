一、后端用户认证流程

1. 用户注册：UserController接收注册请求，调用UserService进行用户名查重，使用BCrypt加密密码后保存用户信息，默认设置为普通用户角色。

2. 用户登录：UserController接收登录请求，UserService验证用户名密码和账号状态，验证通过后由JwtUtil生成包含用户ID、用户名、角色的JWT令牌，有效期24小时。

3. 认证配置：SecurityConfig采用无状态会话管理，配置公开接口和需要认证的接口，在用户名密码认证前插入JwtAuthFilter。

4. Token验证：JwtAuthFilter从请求头提取Bearer令牌，JwtUtil验证令牌有效性，解析用户信息后注入Spring Security上下文，设置相应权限。

二、抑郁测评业务流程

1. 前端问卷填写：Questionnaire.vue使用Vue 3 Composition API，通过ref和computed管理答题状态，支持上一题、下一题导航，提交前验证所有问题已回答。

2. 后端接收提交：DiagnosisController通过Authentication获取当前用户ID，调用DiagnosisService处理提交数据。

3. 分数计算：DiagnosisService验证问卷存在性，遍历所有问题累加选项分值，自动校验选项值有效性，最终计算总分。

4. 诊断建议生成：根据总分划分为四个等级，0-4分为无抑郁，5-9分为轻度抑郁，10-14分为中度抑郁，15分及以上为重度抑郁，对应生成不同的诊断建议。

三、模块协作与认证关联

1. 认证模块为测评模块提供身份保障：所有测评提交和记录查询接口都需要认证，通过SecurityConfig的权限配置强制拦截。

2. 用户身份传递：JwtAuthFilter验证通过后将用户ID存入Security上下文，DiagnosisController直接从Authentication对象获取用户ID，无需前端单独传参。

3. 数据隔离：DiagnosisService通过用户ID查询和创建测评记录，确保用户只能访问自己的测评数据，实现数据权限隔离。

4. 技术特性：采用Spring Security 6的新API配置安全规则，Vue 3使用Composition API实现响应式答题交互，前后端完全分离通过HTTP接口通信。
