<template>
  <!-- 路由出口，所有子路由都会在这里渲染 -->
  <router-view />
</template>

<script setup>
// 不需要额外代码，只要有 <router-view /> 即可
</script>

<style>
/* 可以清空默认样式，避免影响布局 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
</style>