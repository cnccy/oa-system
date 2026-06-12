import { createApp } from 'vue'
import './style.css'
import App from './App.vue'
// 1. 引入路由
import router from './router'
// 2. 引入 Element Plus 及样式
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
// 3. 引入并注册 Element Plus 图标
import * as ElementPlusIconsVue from '@element-plus/icons-vue'

const app = createApp(App)

// 全局注册所有图标
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}

// 安装插件：路由 + ElementPlus
app.use(router)
app.use(ElementPlus)

app.mount('#app')