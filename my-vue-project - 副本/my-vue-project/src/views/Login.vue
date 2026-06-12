<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'

const router = useRouter()
const username = ref('')
const password = ref('')

const login = async () => {
  if(!username.value || !password.value){
    ElMessage.warning('账号和密码不能为空')
    return
  }
  const params = {
    username: username.value,
    password: password.value
  }
  try {
    const res = await window.$axios.post('/user/login', params)
    if (res.data.code === 200) {
      localStorage.setItem('token', 'logged')
      ElMessage.success('登录成功')
      // 直接跳转到带 Layout 的完整系统页面
      router.push('/layout/home')
    } else {
      ElMessage.error(res.data.msg)
    }
  } catch (error) {
    ElMessage.error('后端连接失败，请检查 8080 端口服务是否启动')
  }
}
</script>