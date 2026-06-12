<template>
  <el-card>
    <div style="margin-bottom: 15px;">
      <el-button type="primary" @click="openAdd">新增会议室</el-button>
    </div>

    <el-table :data="roomList" border style="width: 100%">
      <el-table-column prop="id" label="ID" align="center" />
      <el-table-column prop="roomName" label="会议室名称" align="center" />
      <el-table-column prop="capacity" label="容纳人数" align="center" />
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

    <el-dialog v-model="dialogVisible" title="会议室信息" width="420px">
      <el-form :model="roomForm" label-width="90px">
        <el-form-item label="会议室名称">
          <el-input v-model="roomForm.roomName"></el-input>
        </el-form-item>
        <el-form-item label="容纳人数">
          <el-input v-model.number="roomForm.capacity"></el-input>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model.number="roomForm.status" style="width:100%">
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

const roomList = ref([])
const dialogVisible = ref(false)
const roomForm = ref({
  id: null,
  roomName: '',
  capacity: 0,
  status: 1
})

onMounted(() => getList())

const getList = async () => {
  const res = await $axios.get('/meetingRoom/list')
  if (res.data.code === 200) roomList.value = res.data.data
}

const openAdd = () => {
  dialogVisible.value = true
  roomForm.value = { id: null, roomName: '', capacity: 0, status: 1 }
}

const openEdit = (row) => {
  dialogVisible.value = true
  roomForm.value = { ...row }
}

const submitData = async () => {
  if (roomForm.value.id) {
    await $axios.put('/meetingRoom/update', roomForm.value)
    ElMessage.success('编辑成功')
  } else {
    await $axios.post('/meetingRoom/save', roomForm.value)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  getList()
}

const handleDelete = async (id) => {
  await ElMessageBox.confirm('确定删除该会议室？', '提示', { type: 'warning' })
  await $axios.delete(`/meetingRoom/${id}`)
  ElMessage.success('删除成功')
  getList()
}
</script>

<style scoped>
.text-green { color: #67c23a; }
.text-red { color: #f56c6c; }
</style>