# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 项目概述

Plutus 是一个基于 Spring Boot 3.5.6 的 Java 应用程序，使用 Maven 进行构建管理。项目名称来源于罗马神话中的财富之神 Pluto，暗示这可能是一个金融或财务管理相关的应用程序。

## 构建和运行命令

### Maven 命令
- `./mvnw clean compile` - 清理并编译项目
- `./mvnw spring-boot:run` - 启动 Spring Boot 应用程序
- `./mvnw test` - 运行测试
- `./mvnw clean package` - 打包应用程序

### 开发工具
- 项目使用 Spring Boot DevTools，支持热重载
- 支持开发时自动重启和实时重载

## 技术栈和依赖

### 核心框架
- Spring Boot 3.5.6
- Java 24
- MyBatis 3.0.5 用于数据持久化
- Lombok 用于减少样板代码

### 数据存储
- MySQL 和 MariaDB 连接器
- Spring Data Redis 用于缓存和会话管理
- Spring Session Data Redis 用于分布式会话

### Web 层
- Spring Web 用于构建 RESTful API

## 项目架构

### 应用结构
项目目前处于初始阶段，具有基础结构：
- 主应用程序类: `src/main/java/com/glc/plutus/PlutusApplication.java`
- 应用程序属性配置: `src/main/resources/application.properties`
- 基础测试类: `src/test/java/com/glc/plutus/PlutusApplicationTests.java`

### 特殊配置
- 应用程序排除了 `DataSourceAutoConfiguration`，表明可能需要自定义数据源配置
- 使用了多个数据库连接器（MySQL 和 MariaDB），可能需要根据环境选择合适的数据库

## 开发注意事项

### 数据库配置
由于排除了数据源自动配置，需要手动配置数据源。建议在 `application.properties` 中添加：
- 数据库 URL、用户名和密码
- Redis 连接配置
- MyBatis 映射文件位置

### 项目包结构
当前项目结构简单，建议按照 Spring Boot 最佳实践扩展：
- `controller/` - REST 控制器
- `service/` - 业务逻辑层
- `repository/` - 数据访问层
- `entity/` - 实体类
- `config/` - 配置类

### 测试
项目已配置 Spring Boot Test 和 MyBatis Spring Boot Starter Test，应为主要组件编写单元测试和集成测试。
- 所有时间相关列默认以年/月/日 时:分:秒的格式输出
- 使用测试模式在后台启动Springboot应用，修改代码后应该热加载修改逻辑，避免反复编译jar包和启动