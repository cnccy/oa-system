<template>
  <el-container style="height: 100vh; border: 0;">
    <!-- 左侧侧边栏 -->
    <el-aside width="220px" style="background-color: #304156;">
      <!-- 侧边栏菜单 -->
      <el-menu
        router
        default-active="$route.path"
        class="el-menu-vertical-demo"
        background-color="#304156"
        text-color="#fff"
        active-text-color="#ffd04b"
        style="border-right: none;"
      >
        <el-menu-item index="/dept">
          <el-icon><OfficeBuilding /></el-icon>
          <span>部门管理</span>
        </el-menu-item>

        <el-menu-item index="/user">
          <el-icon><User /></el-icon>
          <span>用户管理</span>
        </el-menu-item>

        <el-menu-item index="/role">
          <el-icon><Setting /></el-icon>
          <span>角色管理</span>
        </el-menu-item>

        <el-menu-item index="/menu">
          <el-icon><Menu /></el-icon>
          <span>菜单管理</span>
        </el-menu-item>

        <el-menu-item index="/attendance">
          <el-icon><Calendar /></el-icon>
          <span>考勤管理</span>
        </el-menu-item>

        <el-menu-item index="/approval">
          <el-icon><Document /></el-icon>
          <span>审批管理</span>
        </el-menu-item>

        <el-menu-item index="/meeting">
          <el-icon><VideoCamera /></el-icon>
          <span>会议管理</span>
        </el-menu-item>

        <el-menu-item index="/meetingRoom">
          <el-icon><Location /></el-icon>
          <span>会议室管理</span>
        </el-menu-item>
      </el-menu>
    </el-aside>

    <!-- 右侧主区域 -->
    <el-container>
      <!-- 顶部导航栏 -->
      <el-header style="background: #fff; border-bottom: 1px solid #e6e6e6; display: flex; align-items: center; padding: 0 20px;">
        <h3 style="margin: 0; font-weight: 500;">OA办公管理系统</h3>
      </el-header>

      <!-- 内容区域：路由出口，所有子页面会在这里渲染 -->
      <el-main style="padding: 20px; background-color: #f0f2f5;">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
// 引入 Element Plus 图标（如果用了图标的话）
import {
  OfficeBuilding,
  User,
  Setting,
  Menu,
  Calendar,
  Document,
  VideoCamera,
  Location
} from '@element-plus/icons-vue'
</script>

<style scoped>
/* 消除默认内边距，让布局占满全屏 */
.el-container {
  margin: 0;
  padding: 0;
}

.el-header {
  line-height: 60px;
}
</style>