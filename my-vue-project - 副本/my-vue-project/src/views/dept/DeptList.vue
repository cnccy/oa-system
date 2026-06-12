<template>
  <el-card>
    <div style="margin-bottom: 15px;">
      <el-button type="primary" @click="openAdd">新增部门</el-button>
    </div>

    <el-table :data="deptList" border style="width: 100%">
      <el-table-column prop="id" label="ID" align="center" />
      <el-table-column prop="deptName" label="部门名称" align="center" />
      <el-table-column prop="parentId" label="父部门ID" align="center" />
      <el-table-column prop="sort" label="排序" align="center" />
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

    <el-dialog v-model="dialogVisible" title="部门信息" width="450px">
      <el-form :model="deptForm" label-width="90px">
        <el-form-item label="部门名称">
          <el-input v-model="deptForm.deptName"></el-input>
        </el-form-item>
        <el-form-item label="父部门ID">
          <el-input v-model.number="deptForm.parentId"></el-input>
        </el-form-item>
        <el-form-item label="排序">
          <el-input v-model.number="deptForm.sort"></el-input>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model.number="deptForm.status" style="width:100%">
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

const deptList = ref([])
const dialogVisible = ref(false)
const deptForm = ref({
  id: null,
  deptName: '',
  parentId: 0,
  sort: 0,
  status: 1
})

onMounted(() => getDeptList())

const getDeptList = async () => {
  const res = await $axios.get('/dept/list')
  if (res.data.code === 200) deptList.value = res.data.data
}

const openAdd = () => {
  dialogVisible.value = true
  deptForm.value = { id: null, deptName: '', parentId: 0, sort: 0, status: 1 }
}

const openEdit = (row) => {
  dialogVisible.value = true
  deptForm.value = { ...row }
}

const submitData = async () => {
  if (deptForm.value.id) {
    await $axios.put('/dept/update', deptForm.value)
    ElMessage.success('编辑成功')
  } else {
    await $axios.post('/dept/save', deptForm.value)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  getDeptList()
}

const handleDelete = async (id) => {
  await ElMessageBox.confirm('确定删除该部门？', '提示', { type: 'warning' })
  await $axios.delete(`/dept/${id}`)
  ElMessage.success('删除成功')
  getDeptList()
}
</script>

<style scoped>
.text-green { color: #67c23a; }
.text-red { color: #f56c6c; }
</style>