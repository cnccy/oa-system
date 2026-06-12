<template>
  <el-card>
    <div style="margin-bottom: 15px;">
      <el-button type="primary" @click="openAdd">新增用户</el-button>
    </div>

    <el-table :data="userList" border style="width: 100%">
      <el-table-column prop="id" label="ID" align="center" />
      <el-table-column prop="username" label="账号" align="center" />
      <el-table-column prop="nickname" label="昵称" align="center" />
      <el-table-column prop="deptId" label="部门ID" align="center" />
      <el-table-column prop="phone" label="手机号" align="center" />
      <el-table-column prop="status" label="状态" align="center">
        <template #default="scope">
          <span :class="scope.row.status === 1 ? 'text-green' : 'text-red'">
            {{ scope.row.status === 1 ? '正常' : '禁用' }}
          </span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center">
        <template #default="scope">
          <el-button size="small" @click="openEdit(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" title="用户信息" width="450px">
      <el-form :model="userForm" label-width="90px">
        <el-form-item label="账号">
          <el-input v-model="userForm.username"></el-input>
        </el-form-item>
        <el-form-item label="昵称">
          <el-input v-model="userForm.nickname"></el-input>
        </el-form-item>
        <el-form-item label="部门ID">
          <el-input v-model.number="userForm.deptId"></el-input>
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="userForm.phone"></el-input>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model.number="userForm.status" style="width:100%">
            <el-option label="正常" :value="1" />
            <el-option label="禁用" :value="0" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitData">确定</el-button>
      </template>
    </el-dialog>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

const userList = ref([])
const dialogVisible = ref(false)
const userForm = ref({
  id: null,
  username: '',
  nickname: '',
  deptId: 0,
  phone: '',
  status: 1
})

onMounted(() => getUserList())

const getUserList = async () => {
  const res = await $axios.get('/user/list')
  if (res.data.code === 200) userList.value = res.data.data
}

const openAdd = () => {
  dialogVisible.value = true
  userForm.value = { id: null, username: '', nickname: '', deptId: 0, phone: '', status: 1 }
}

const openEdit = (row) => {
  dialogVisible.value = true
  userForm.value = { ...row }
}

const submitData = async () => {
  if (userForm.value.id) {
    await $axios.put('/user/update', userForm.value)
    ElMessage.success('编辑成功')
  } else {
    await $axios.post('/user/save', userForm.value)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  getUserList()
}

const handleDelete = async (id) => {
  await ElMessageBox.confirm('确定删除该用户？', '提示', { type: 'warning' })
  await $axios.delete(`/user/${id}`)
  ElMessage.success('删除成功')
  getUserList()
}
</script>

<style scoped>
.text-green { color: #67c23a; }
.text-red { color: #f56c6c; }
</style>