import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('../views/Home.vue'),
    meta: {
      title: '首页 - AI简历审查助手',
      description: 'AI简历审查助手平台，提供智能简历分析和LanAgent智能体服务'
    }
  },
  {
    path: '/resume-master',
    name: 'ResumeMaster',
    component: () => import('../views/ResumeMaster.vue'),
    meta: {
      title: '简历审查助手 - AI简历审查平台',
      description: '智能简历审查助手，帮你分析简历问题，给出专业修改建议'
    }
  },
  {
    path: '/lan-agent',
    name: 'LanAgent',
    component: () => import('../views/SuperAgent.vue'),
    meta: {
      title: 'LanAgent 智能体 - AI简历审查平台',
      description: 'LanAgent 是基于 ReAct 模式的 AI 简历审查智能体'
    }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  if (to.meta.title) {
    document.title = to.meta.title
  }
  next()
})

export default router
