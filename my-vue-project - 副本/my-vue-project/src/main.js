import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import axios from 'axios'

// 后端地址固定 8080
axios.defaults.baseURL = 'http://localhost:8080'
window.$axios = axios

const app = createApp(App)
app.use(router)
app.mount('#app')