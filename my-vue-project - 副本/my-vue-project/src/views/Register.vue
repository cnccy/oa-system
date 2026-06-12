<template>
  <div class="register-box">
    <h2>用户注册</h2>
    <div class="item">
      <input v-model="username" placeholder="请设置账号" />
    </div>
    <div class="item">
      <input v-model="password" type="password" placeholder="请设置密码" />
    </div>
    <button @click="register">注册</button>
    <div class="tip">
      已有账号？<router-link to="/login">去登录</router-link>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const username = ref('')
const password = ref('')

const register = async () => {
  if(!username.value || !password.value){
    alert('账号和密码不能为空')
    return
  }
  const params = {
    username: username.value,
    password: password.value
  }
  try {
    const res = await window.$axios.post('/user/register', params)
    if (res.data.code === 200) {
      alert('注册成功，请前往登录')
      router.push('/login')
    } else {
      alert(res.data.msg)
    }
  } catch (error) {
    alert('后端连接失败，请检查 8080 端口服务是否启动')
  }
}
</script>

<style scoped>
.register-box {
  width: 350px;
  margin: 100px auto;
  padding: 30px;
  border: 1px solid #ccc;
  border-radius: 8px;
}
h2 {
  text-align: center;
  margin-bottom: 30px;
}
.item {
  margin-bottom: 20px;
}
input {
  width: 100%;
  box-sizing: border-box;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
}
button {
  width: 100%;
  padding: 10px;
  background: #67c23a;
  color: #fff;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}
.tip {
  margin-top: 15px;
  text-align: center;
}
</style>