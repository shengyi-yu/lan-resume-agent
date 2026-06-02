# LanAgent - AI 简历审查智能体平台

基于 Spring AI 的全栈 AI 智能体应用平台，包含简历审查助手和基于 ReAct 模式的 LanAgent 自主规划智能体。

## 项目简介

本平台提供两个核心应用：

1. **简历审查助手**：基于 RAG 知识库的智能简历分析应用，支持多轮对话、知识库检索、简历审查建议
2. **LanAgent 智能体**：基于 ReAct 模式的自主规划智能体，能够自主推理、分解任务、调用多种工具完成复杂目标（如联网搜索、生成 PDF 审查报告等）

## 技术栈

**后端：**
- Java 21 + Spring Boot 3.4.4
- Spring AI 1.0.0 + Spring AI Alibaba（DashScope 通义千问）
- RAG 知识库（PgVector 向量数据库，HNSW 索引）
- MCP（Model Context Protocol）服务开发
- Tool Calling 工具调用机制
- ReAct Agent 智能体模式
- SSE 流式推送

**前端：**
- Vue 3 + Vite
- SSE 实时流式消息展示
- 响应式设计

**部署：**
- Docker 容器化
- Nginx 反向代理

## 项目结构

```
lan-resume-agent/
├── src/                          # 后端主项目（Spring Boot + Spring AI）
│   └── main/java/cn/com/laning/
│       ├── agent/                # ReAct 智能体架构
│       │   ├── BaseAgent             # 抽象基类，状态机和执行循环
│       │   ├── ReActAgent            # ReAct 模式抽象类
│       │   ├── ToolCallAgent         # 工具调用实现（核心）
│       │   └── LanAgent              # 最终智能体产品
│       ├── app/                  # 简历审查助手应用
│       ├── rag/                  # RAG 知识库相关
│       ├── tools/                # AI 可调用工具
│       ├── advisor/              # 自定义 Spring AI Advisor
│       └── controller/           # API 接口
├── yu-ai-agent-frontend/         # 前端（Vue 3 + Vite）
├── yu-image-search-mcp-server/   # MCP 图片搜索服务（独立子项目）
└── Dockerfile                    # Docker 部署配置
```

## 核心功能

### LanAgent 智能体
- 基于 ReAct（Reasoning and Acting）模式的自主规划
- Think-Act 循环：先思考决定调用哪些工具，再执行工具
- 自主维护消息上下文，禁用框架内置工具执行以实现更精细的控制
- 支持 SSE 流式输出每步执行结果
- 最大 20 步执行限制，支持自主终止

### RAG 知识库
- Markdown 文档加载 + AI 关键词元信息增强
- 向量存储（SimpleVectorStore / PgVector）
- 查询重写提升检索质量
- 自定义 RAG Advisor 支持文档过滤

### 工具系统
- 联网搜索（SearchAPI）
- 网页内容抓取（Jsoup）
- 文件读写操作
- PDF 审查报告生成（iTextPDF）
- 资源下载
- 终止工具

## 快速开始

### 环境要求
- JDK 21+
- Node.js 18+
- DashScope API Key

### 后端启动
```bash
# 设置环境变量
export DASHSCOPE_API_KEY=your-api-key

# 启动
mvn spring-boot:run
```

### 前端启动
```bash
cd yu-ai-agent-frontend
npm install
npm run dev
```

访问 http://localhost:5173

## API 接口

| 接口 | 方法 | 说明 |
|------|------|------|
| `/api/ai/resume_app/chat/sync` | GET | 同步调用简历审查助手 |
| `/api/ai/resume_app/chat/sse` | GET | SSE 流式调用简历审查助手 |
| `/api/ai/lan_agent/chat` | GET | SSE 流式调用 LanAgent 智能体 |
