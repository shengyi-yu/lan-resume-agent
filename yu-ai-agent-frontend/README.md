# AI 简历审查助手前端

基于 Vue 3 开发的 AI 简历审查平台前端，包含简历审查助手和 LanAgent 智能体两个应用。

## 功能特点

- 📄 **简历审查助手**：基于 RAG 知识库的智能简历分析，给出专业修改建议
- 🤖 **LanAgent 智能体**：基于 ReAct 模式的自主规划智能体，支持工具调用

## 技术栈

- Vue 3
- Vue Router
- Axios
- SSE (Server-Sent Events)

## 开发说明

### 环境要求

- Node.js >= 16.0.0
- npm >= 7.0.0

### 安装依赖

```bash
npm install
```

### 启动开发服务器

```bash
npm run dev
```

### 构建项目

```bash
npm run build
```

## 后端接口

项目依赖以下后端接口：

- `/api/ai/resume_app/chat/sse` - 简历审查助手聊天接口
- `/api/ai/lan_agent/chat` - LanAgent 智能体聊天接口

后端服务默认运行在 `http://localhost:8123`
