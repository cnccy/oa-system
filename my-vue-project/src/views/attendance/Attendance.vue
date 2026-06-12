<template>
  <el-card>
    <div style="margin-bottom: 15px;">
      <el-button type="primary" @click="openAdd">新增考勤</el-button>
    </div>

    <el-table :data="attendanceList" border style="width: 100%">
      <el-table-column prop="id" label="ID" align="center" />
      <el-table-column prop="userId" label="用户ID" align="center" />
      <el-table-column prop="attendanceDate" label="考勤日期" align="center" />
      <el-table-column prop="clockInTime" label="签到时间" align="center" />
      <el-table-column prop="clockOutTime" label="签退时间" align="center" />
      <el-table-column prop="status" label="考勤状态" align="center" />
      <el-table-column label="操作" align="center">
        <template #default="scope">
          <el-button size="small" @click="openEdit(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" title="考勤信息" width="480px">
      <el-form :model="attendanceForm" label-width="90px">
        <el-form-item label="用户ID">
          <el-input v-model.number="attendanceForm.userId"></el-input>
        </el-form-item>
        <el-form-item label="考勤日期">
          <el-input v-model="attendanceForm.attendanceDate"></el-input>
        </el-form-item>
        <el-form-item label="签到时间">
          <el-input v-model="attendanceForm.clockInTime"></el-input>
        </el-form-item>
        <el-form-item label="签退时间">
          <el-input v-model="attendanceForm.clockOutTime"></el-input>
        </el-form-item>
        <el-form-item label="考勤状态">
          <el-input v-model.number="attendanceForm.status"></el-input>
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

const attendanceList = ref([])
const dialogVisible = ref(false)
const attendanceForm = ref({
  id: null,
  userId: 0,
  attendanceDate: '',
  clockInTime: '',
  clockOutTime: '',
  status: 1
})

onMounted(() => getList())

const getList = async () => {
  const res = await $axios.get('/attendance/list')
  if (res.data.code === 200) attendanceList.value = res.data.data
}

const openAdd = () => {
  dialogVisible.value = true
  attendanceForm.value = { id: null, userId: 0, attendanceDate: '', clockInTime: '', clockOutTime: '', status: 1 }
}

const openEdit = (row) => {
  dialogVisible.value = true
  attendanceForm.value = { ...row }
}

const submitData = async () => {
  if (attendanceForm.value.id) {
    await $axios.put('/attendance/update', attendanceForm.value)
    ElMessage.success('编辑成功')
  } else {
    await $axios.post('/attendance/save', attendanceForm.value)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  getList()
}

const handleDelete = async (id) => {
  await ElMessageBox.confirm('确定删除该条考勤？', '提示', { type: 'warning' })
  await $axios.delete(`/attendance/${id}`)
  ElMessage.success('删除成功')
  getList()
}
</script>