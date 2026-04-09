# CyberStock Backend

CyberStock 股票预测应用的后端服务，基于 Spring Boot + Kotlin + H2/MySQL。

## 技术栈

- **Spring Boot 3.2** - Web 框架
- **Kotlin** - 编程语言
- **Spring Data JPA** - ORM
- **H2 Database** - 开发数据库（内存模式）
- **MySQL** - 生产数据库
- **Swagger/OpenAPI** - API 文档

## 快速开始

### 1. 运行后端

```bash
./gradlew bootRun
```

后端将运行在 `http://0.0.0.0:8080`

### 2. API 文档

启动后访问：
- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:cyberstockdb`
  - User: `sa`
  - Password: (空)

### 3. 测试 API

```bash
# 获取股票列表
curl http://localhost:8080/api/stocks

# 获取模型列表
curl http://localhost:8080/api/models

# 注册/登录用户
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{"deviceId": "test-device-123", "nickname": "TestUser"}'

# 创建预测
curl -X POST http://localhost:8080/api/predictions \
  -H "Content-Type: application/json" \
  -d '{
    "deviceId": "test-device-123",
    "modelId": "lstm-v3",
    "stockCode": "600519"
  }'

# 获取用户预测历史
curl "http://localhost:8080/api/predictions?deviceId=test-device-123&page=1&size=10"
```

## API 列表

### 股票管理
- `GET /api/stocks` - 获取股票列表
- `GET /api/stocks/{stockCode}` - 获取单只股票
- `GET /api/stocks/search?query=xxx` - 搜索股票
- `POST /api/stocks` - 创建股票
- `POST /api/stocks/batch` - 批量创建
- `DELETE /api/stocks/{stockCode}` - 删除股票

### 模型管理
- `GET /api/models` - 获取所有模型
- `GET /api/models/active` - 获取可用模型
- `GET /api/models/hot` - 获取热门模型
- `GET /api/models/{modelId}` - 获取模型详情
- `POST /api/models` - 创建模型
- `PATCH /api/models/{modelId}/active?active=true` - 启用/禁用模型
- `DELETE /api/models/{modelId}` - 删除模型

### 用户管理
- `POST /api/users/register` - 注册/登录用户
- `GET /api/users/{userId}` - 获取用户信息
- `GET /api/users/device/{deviceId}` - 通过设备ID获取用户
- `PATCH /api/users/device/{deviceId}/nickname` - 修改昵称
- `PATCH /api/users/device/{deviceId}/points` - 修改积分

### 预测管理
- `POST /api/predictions` - 创建预测
- `GET /api/predictions?deviceId=xxx&page=1&size=10` - 获取预测历史
- `GET /api/predictions/{recordId}` - 获取预测详情
- `DELETE /api/predictions/{recordId}` - 删除预测记录

## 数据模型

### 股票 (Stock)
- stockCode: 股票代码
- stockName: 股票名称
- market: 市场 (SH/SZ/BJ)
- industry: 行业

### 预测模型 (PredictionModel)
- modelId: 模型ID
- name: 模型名称
- version: 版本
- features: 特征列表
- cost: 使用成本（积分）
- backtestReturn: 回测收益率
- winRate: 胜率

### 用户 (User)
- userId: 用户ID
- deviceId: 设备ID（匿名用户标识）
- nickname: 昵称
- points: 积分
- totalPredictions: 预测次数

### 预测记录 (PredictionRecord)
- recordId: 记录ID
- user: 关联用户
- model: 使用的模型
- stock: 预测的股票
- direction: 预测方向 (UP/DOWN)
- confidence: 置信度
- cost: 消耗积分

## Android 连接配置

手机需与电脑在同一 WiFi 网络。

### 1. 查看电脑 IP
```bash
# macOS/Linux
ifconfig | grep "inet "

# Windows
ipconfig
```

### 2. Android 配置
修改 `NetworkModule.kt` 中的 BASE_URL：
```kotlin
private const val BASE_URL = "http://192.168.x.x:8080"
```

### 3. 网络权限
确保 AndroidManifest.xml 添加了网络权限：
```xml
<uses-permission android:name="android.permission.INTERNET" />
```

## 生产环境

使用 MySQL：

```bash
./gradlew bootRun --spring.profiles.active=prod \
  -DMYSQL_USER=your_user \
  -DMYSQL_PASSWORD=your_password
```

或在 `application-prod.yml` 中配置数据库连接。

## 部署到云端

### Render / Railway / Fly.io

这些平台都支持 Gradle 构建。只需：
1. 推送代码到 GitHub
2. 连接仓库到平台
3. 设置环境变量（如需要 MySQL）

### Docker 部署

创建 `Dockerfile`：
```dockerfile
FROM openjdk:17-jdk-slim
COPY build/libs/*.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

构建并运行：
```bash
./gradlew bootJar
docker build -t cyberstock-backend .
docker run -p 8080:8080 cyberstock-backend
```

## 目录结构

```
cyber-stock-backend/
├── src/main/kotlin/com/cyberstock/
│   ├── entity/          # 实体类
│   ├── repository/      # 数据访问层
│   ├── service/         # 业务逻辑层
│   ├── controller/      # API 控制器
│   ├── dto/             # 数据传输对象
│   ├── config/          # 配置类
│   └── CyberStockApplication.kt
├── src/main/resources/
│   └── application.yml  # 配置文件
└── build.gradle.kts     # Gradle 配置
```
