import { createRouter, createWebHistory } from 'vue-router'
import Login from '../views/Login.vue'
import Layout from '../views/Layout.vue'
import Home from '../views/Home.vue'
import DeptList from '../views/dept/DeptList.vue'
import UserList from '../views/user/UserList.vue'
import RoleList from '../views/role/RoleList.vue'
import MenuList from '../views/menu/MenuList.vue'
import Attendance from '../views/attendance/Attendance.vue'
import ApprovalList from '../views/approval/ApprovalList.vue'
import MeetingList from '../views/meeting/MeetingList.vue'
import MeetingRoomList from '../views/meetingRoom/MeetingRoomList.vue'

const routes = [
  {
    path: '/login',
    component: Login
  },
  {
    path: '/',
    component: Layout,
    redirect: '/home',
    children: [
      { path: 'home', component: Home },
      { path: 'dept', component: DeptList },
      { path: 'user', component: UserList },
      { path: 'role', component: RoleList },
      { path: 'menu', component: MenuList },
      { path: 'attendance', component: Attendance },
      { path: 'approval', component: ApprovalList },
      { path: 'meeting', component: MeetingList },
      { path: 'meetingRoom', component: MeetingRoomList }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes
})

// 登录拦截
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.path === '/login') {
    next()
  } else {
    token ? next() : next('/login')
  }
})

export default router
