import axios from 'axios'
const service = axios.create({
  baseURL: '/api', // 后端接口地址前缀
  timeout: 5000
})
// 请求拦截器
service.interceptors.request.use(
  config => {
    // 可以在这里添加请求头，如token
    return config
  },
  error => {
    return Promise.reject(error)
  }
)
// 响应拦截器
service.interceptors.response.use(
  response => {
    return response.data
  },
  error => {
    console.log('请求错误：', error)
    return Promise.reject(error)
  }
)
export default service