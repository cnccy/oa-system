<template>
  <el-card>
    <div style="margin-bottom: 15px;">
      <el-button type="primary" @click="openAdd">新增角色</el-button>
    </div>

    <el-table :data="roleList" border style="width: 100%">
      <el-table-column prop="id" label="ID" align="center" />
      <el-table-column prop="roleName" label="角色名称" align="center" />
      <el-table-column prop="roleCode" label="角色标识" align="center" />
      <el-table-column prop="status" label="状态" align="center">
        <template #default="scope">
          <span :class="scope.row.status === 1 ? 'text-green' : 'text-red'">
            {{ scope.row.status === 1 ? '正常' : '禁用' }}
          </span>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="创建时间" align="center" />
      <el-table-column label="操作" align="center">
        <template #default="scope">
          <el-button size="small" @click="openEdit(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" title="角色信息" width="450px">
      <el-form :model="roleForm" label-width="90px">
        <el-form-item label="角色名称">
          <el-input v-model="roleForm.roleName"></el-input>
        </el-form-item>
        <el-form-item label="角色标识">
          <el-input v-model="roleForm.roleCode"></el-input>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model.number="roleForm.status" style="width:100%">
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

const roleList = ref([])
const dialogVisible = ref(false)
const roleForm = ref({
  id: null,
  roleName: '',
  roleCode: '',
  status: 1
})

onMounted(() => getRoleList())

const getRoleList = async () => {
  const res = await $axios.get('/role/list')
  if (res.data.code === 200) roleList.value = res.data.data
}

const openAdd = () => {
  dialogVisible.value = true
  roleForm.value = { id: null, roleName: '', roleCode: '', status: 1 }
}

const openEdit = (row) => {
  dialogVisible.value = true
  roleForm.value = { ...row }
}

const submitData = async () => {
  if (roleForm.value.id) {
    await $axios.put('/role/update', roleForm.value)
    ElMessage.success('编辑成功')
  } else {
    await $axios.post('/role/save', roleForm.value)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  getRoleList()
}

const handleDelete = async (id) => {
  await ElMessageBox.confirm('确定删除该角色？', '提示', { type: 'warning' })
  await $axios.delete(`/role/${id}`)
  ElMessage.success('删除成功')
  getRoleList()
}
</script>

<style scoped>
.text-green { color: #67c23a; }
.text-red { color: #f56c6c; }
</style>