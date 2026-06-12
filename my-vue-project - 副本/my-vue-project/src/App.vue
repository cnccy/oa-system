<template>
  <!-- 路由统一出口，所有页面都会在这里渲染 -->
  <router-view></router-view>
</template>

<script setup>
</script>

<style>
/* 全局样式重置，消除默认边距 */
* {
  margin: 0;
  padding: 0;
}

html, body, #app {
  height: 100%;
}
</style>