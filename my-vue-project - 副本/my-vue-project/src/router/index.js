import { createRouter, createWebHistory } from 'vue-router'
import Layout from '@/views/Layout.vue'

const routes = [
  {
    path: '/',
    component: Layout,
    redirect: '/dept', // 访问根路径时，自动跳转到 /dept
    children: [
      {
        path: 'dept',
        name: 'Dept',
        component: () => import('@/views/dept/DeptList.vue')
      },
      // 其他子路由...
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router