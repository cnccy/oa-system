<template>
  <el-card>
    <div style="margin-bottom: 15px;">
      <el-button type="primary" @click="openAdd">新增会议</el-button>
    </div>

    <el-table :data="meetingList" border style="width: 100%">
      <el-table-column prop="id" label="ID" align="center" />
      <el-table-column prop="meetingName" label="会议名称" align="center" />
      <el-table-column prop="roomId" label="会议室ID" align="center" />
      <el-table-column prop="startTime" label="开始时间" align="center" />
      <el-table-column prop="endTime" label="结束时间" align="center" />
      <el-table-column prop="hostUserId" label="主持人ID" align="center" />
      <el-table-column prop="status" label="状态" align="center" />
      <el-table-column label="操作" align="center">
        <template #default="scope">
          <el-button size="small" @click="openEdit(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" title="会议信息" width="500px">
      <el-form :model="meetingForm" label-width="90px">
        <el-form-item label="会议名称">
          <el-input v-model="meetingForm.meetingName"></el-input>
        </el-form-item>
        <el-form-item label="会议室ID">
          <el-input v-model.number="meetingForm.roomId"></el-input>
        </el-form-item>
        <el-form-item label="开始时间">
          <el-input v-model="meetingForm.startTime"></el-input>
        </el-form-item>
        <el-form-item label="结束时间">
          <el-input v-model="meetingForm.endTime"></el-input>
        </el-form-item>
        <el-form-item label="主持人ID">
          <el-input v-model.number="meetingForm.hostUserId"></el-input>
        </el-form-item>
        <el-form-item label="状态">
          <el-input v-model.number="meetingForm.status"></el-input>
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

const meetingList = ref([])
const dialogVisible = ref(false)
const meetingForm = ref({
  id: null,
  meetingName: '',
  roomId: 0,
  startTime: '',
  endTime: '',
  hostUserId: 0,
  status: 1
})

onMounted(() => getList())

const getList = async () => {
  const res = await $axios.get('/meeting/list')
  if (res.data.code === 200) meetingList.value = res.data.data
}

const openAdd = () => {
  dialogVisible.value = true
  meetingForm.value = { id: null, meetingName: '', roomId: 0, startTime: '', endTime: '', hostUserId: 0, status: 1 }
}

const openEdit = (row) => {
  dialogVisible.value = true
  meetingForm.value = { ...row }
}

const submitData = async () => {
  if (meetingForm.value.id) {
    await $axios.put('/meeting/update', meetingForm.value)
    ElMessage.success('编辑成功')
  } else {
    await $axios.post('/meeting/save', meetingForm.value)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  getList()
}

const handleDelete = async (id) => {
  await ElMessageBox.confirm('确定删除该会议？', '提示', { type: 'warning' })
  await $axios.delete(`/meeting/${id}`)
  ElMessage.success('删除成功')
  getList()
}
</script>