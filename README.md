# Plutus 工作量管理系统

<div align="center">

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen)
![Java](https://img.shields.io/badge/Java-24-orange)
![Maven](https://img.shields.io/badge/Maven-3.9.11-blue)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![License](https://img.shields.io/badge/License-MIT-green)

**Plutus** - 现代化的工作量管理系统，专为教育机构设计

[项目背景](#项目背景) • [快速开始](#快速开始) • [技术栈](#技术栈) • [功能特性](#功能特性) • [API文档](#api文档)

</div>

## 项目背景

Plutus（普路托斯）源自罗马神话中的财富之神，象征着对教学资源的合理分配和管理。本系统旨在解决教育机构中教师工作量的统计、管理和分析问题。

### 🎯 核心价值

- **精准统计**：自动计算教师的教学、科研工作量
- **分类管理**：支持不同岗位类型（教学为主型、科研为主型、教学科研并重型）
- **动态调整**：根据职称和在职状态动态调整工作量标准
- **数据可视化**：提供直观的数据分析和展示功能

### 📊 系统特点

- 支持多种岗位类型和工作量计算方式
- 灵活的职称体系（未定级、助教、讲师、副教授、教授）
- 区分在职状态（在职、新入职半年）
- 完整的数据版本控制和迁移机制

## 快速开始

### 📋 环境要求

- **JDK**: 24+
- **Maven**: 3.6+
- **MySQL**: 8.0+
- **Redis**: 6.0+ (可选，用于会话管理)

### 🔧 安装步骤

#### 1. 克隆项目

```bash
git clone https://github.com/Huangzikun/Plutus.git
cd Plutus
```

#### 2. 数据库配置

确保MySQL服务正在运行，然后创建数据库：

```sql
CREATE DATABASE plutus CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

#### 3. 配置应用

编辑 `src/main/resources/application.properties` 文件：

```properties
# 数据库配置
spring.datasource.url=jdbc:mysql://localhost:3306/plutus?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Flyway配置（数据库迁移）
spring.flyway.enabled=true
spring.flyway.locations=classpath:db/migration
spring.flyway.baseline-on-migrate=true
```

#### 4. 构建和启动

```bash
# 编译项目
./mvnw clean compile

# 运行数据库迁移
./mvnw flyway:migrate

# 启动应用
./mvnw spring-boot:run
```

或者使用传统方式：

```bash
# 打包
./mvnw clean package

# 运行
java -jar target/Plutus-0.0.1-SNAPSHOT.jar
```

#### 5. 验证启动

应用启动后，访问以下端点验证：

```bash
# 检查应用状态
curl http://localhost:8080/workload/list

# 预期响应
{
  "code": "0000",
  "msg": "",
  "data": {
    "list": [...],
    "pagination": {...}
  }
}
```

### 🐳 Docker部署（可选）

```bash
# 构建镜像
docker build -t plutus .

# 运行容器
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/plutus \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=password \
  plutus
```

## 技术栈

### 🏗️ 核心框架

| 技术 | 版本 | 描述 |
|------|------|------|
| Spring Boot | 3.5.6 | 主框架，提供自动配置 |
| Spring Web | - | 构建RESTful API |
| Spring Data JDBC | - | 数据访问层 |
| MyBatis | 3.0.5 | ORM框架 |

### 🗄️ 数据存储

| 技术 | 版本 | 描述 |
|------|------|------|
| MySQL | 8.0+ | 主数据库 |
| Flyway | 11.7.2 | 数据库版本控制 |
| Redis | - | 缓存和会话管理 |
| Spring Session | - | 分布式会话 |

### 🛠️ 开发工具

| 工具 | 描述 |
|------|------|
| Maven | 项目构建管理 |
| Lombok | 减少样板代码 |
| Jackson | JSON处理 |
| Spring Boot DevTools | 开发时热重载 |

## 功能特性

### 🔥 核心功能

- **工作量管理**
  - 支持按学期统计工作量
  - 分页查询和搜索功能
  - 软删除机制

- **用户角色管理**
  - 岗位类型分类（教学为主型、科研为主型、教学科研并重型）
  - 职称体系（未定级、助教、讲师、副教授、教授）
  - 在职状态管理（在职、新入职半年）

- **数据迁移**
  - 自动化数据库版本控制
  - 支持团队协作开发
  - 可重复执行的迁移脚本

### 🎨 系统特性

- **RESTful API**：标准化的API设计
- **统一响应格式**：统一的API响应结构
- **异常处理**：全局异常处理机制
- **数据验证**：参数校验和数据完整性
- **性能优化**：数据库索引优化和查询优化

## API文档

### 📚 接口说明

#### 工作量查询

```http
GET /workload/list?page=1&pageSize=10
```

**参数说明：**
- `page`: 页码（默认1）
- `pageSize`: 每页条数（默认10）

**响应格式：**
```json
{
  "code": "0000",
  "msg": "",
  "data": {
    "list": [
      {
        "id": 1,
        "semester": "2024-2025-1",
        "workloadName": "2024年秋季学期工作量",
        "createTime": "2024-09-28T10:30:00",
        "updateTime": "2024-09-28T10:30:00",
        "jobType": {
          "code": 1,
          "description": "教学为主型"
        },
        "employmentStatus": {
          "code": 1,
          "description": "在职"
        },
        "professionalTitle": {
          "code": 3,
          "description": "讲师"
        },
        "status": 1,
        "userId": 1,
        "isDeleted": 0
      }
    ],
    "pagination": {
      "page": 1,
      "pageSize": 10,
      "total": 3
    }
  }
}
```

### 🔍 状态码说明

| 状态码 | 描述 |
|--------|------|
| 0000 | 成功 |
| 9999 | 系统错误 |
| 1001 | 参数错误 |
| 1002 | 数据不存在 |

## 🤝 贡献指南

我们欢迎任何形式的贡献，包括但不限于：

- 🐛 报告Bug
- ✨ 提出新功能
- 📝 改进文档
- 💻 提交代码

### 开发流程

1. Fork本仓库
2. 创建特性分支：`git checkout -b feature/AmazingFeature`
3. 提交更改：`git commit -m 'Add some AmazingFeature'`
4. 推送到分支：`git push origin feature/AmazingFeature`
5. 提交Pull Request

### 代码规范

- 遵循阿里巴巴Java开发规范
- 编写清晰的注释和文档
- 确保所有测试通过
- 提交前进行代码审查

## 📄 许可证

本项目采用MIT许可证 - 查看 [LICENSE](LICENSE) 文件了解详情。

## 🙏 致谢

感谢所有为这个项目做出贡献的开发者和用户。

## 📞 联系我们

- **项目维护者**: [@Huangzikun](https://github.com/Huangzikun)
- **问题反馈**: [Issues](https://github.com/Huangzikun/Plutus/issues)
- **邮箱**: [your-email@example.com](mailto:your-email@example.com)

---

<div align="center">

**⭐ 如果这个项目对你有帮助，请考虑给我们一个Star！**

![Star History](https://img.shields.io/github/stars/Huangzikun/Plutus?style=social)

</div>