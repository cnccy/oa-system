import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import path from 'path'

export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      // 让 @ 等价于 src 目录
      '@': path.resolve(__dirname, './src')
    }
  }
})