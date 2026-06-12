<template>
  <el-card>
    <div style="margin-bottom: 15px;">
      <el-button type="primary" @click="openAdd">新增申请</el-button>
    </div>

    <el-table :data="approvalList" border style="width: 100%">
      <el-table-column prop="id" label="ID" align="center" />
      <el-table-column prop="userId" label="申请人ID" align="center" />
      <el-table-column prop="type" label="申请类型" align="center" />
      <el-table-column prop="startTime" label="开始时间" align="center" />
      <el-table-column prop="endTime" label="结束时间" align="center" />
      <el-table-column prop="reason" label="申请原因" align="center" />
      <el-table-column prop="auditStatus" label="审批状态" align="center" />
      <el-table-column label="操作" align="center">
        <template #default="scope">
          <el-button size="small" @click="openEdit(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" title="审批申请" width="520px">
      <el-form :model="approvalForm" label-width="90px">
        <el-form-item label="申请人ID">
          <el-input v-model.number="approvalForm.userId"></el-input>
        </el-form-item>
        <el-form-item label="申请类型">
          <el-input v-model.number="approvalForm.type"></el-input>
        </el-form-item>
        <el-form-item label="开始时间">
          <el-input v-model="approvalForm.startTime"></el-input>
        </el-form-item>
        <el-form-item label="结束时间">
          <el-input v-model="approvalForm.endTime"></el-input>
        </el-form-item>
        <el-form-item label="申请原因">
          <el-input v-model="approvalForm.reason"></el-input>
        </el-form-item>
        <el-form-item label="审批状态">
          <el-input v-model.number="approvalForm.auditStatus"></el-input>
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

const approvalList = ref([])
const dialogVisible = ref(false)
const approvalForm = ref({
  id: null,
  userId: 0,
  type: 0,
  startTime: '',
  endTime: '',
  reason: '',
  auditStatus: 0
})

onMounted(() => getList())

const getList = async () => {
  const res = await $axios.get('/approval/list')
  if (res.data.code === 200) approvalList.value = res.data.data
}

const openAdd = () => {
  dialogVisible.value = true
  approvalForm.value = { id: null, userId: 0, type: 0, startTime: '', endTime: '', reason: '', auditStatus: 0 }
}

const openEdit = (row) => {
  dialogVisible.value = true
  approvalForm.value = { ...row }
}

const submitData = async () => {
  if (approvalForm.value.id) {
    await $axios.put('/approval/update', approvalForm.value)
    ElMessage.success('编辑成功')
  } else {
    await $axios.post('/approval/save', approvalForm.value)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  getList()
}

const handleDelete = async (id) => {
  await ElMessageBox.confirm('确定删除该申请？', '提示', { type: 'warning' })
  await $axios.delete(`/approval/${id}`)
  ElMessage.success('删除成功')
  getList()
}
</script>