<template>
  <el-card>
    <div style="margin-bottom: 15px;">
      <el-button type="primary" @click="openAdd">新增菜单</el-button>
    </div>

    <el-table :data="menuList" border style="width: 100%">
      <el-table-column prop="id" label="ID" align="center" />
      <el-table-column prop="parentId" label="父菜单ID" align="center" />
      <el-table-column prop="menuName" label="菜单名称" align="center" />
      <el-table-column prop="path" label="路由路径" align="center" />
      <el-table-column prop="component" label="组件地址" align="center" />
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

    <el-dialog v-model="dialogVisible" title="菜单信息" width="480px">
      <el-form :model="menuForm" label-width="90px">
        <el-form-item label="菜单名称">
          <el-input v-model="menuForm.menuName"></el-input>
        </el-form-item>
        <el-form-item label="父菜单ID">
          <el-input v-model.number="menuForm.parentId"></el-input>
        </el-form-item>
        <el-form-item label="路由路径">
          <el-input v-model="menuForm.path"></el-input>
        </el-form-item>
        <el-form-item label="组件地址">
          <el-input v-model="menuForm.component"></el-input>
        </el-form-item>
        <el-form-item label="排序">
          <el-input v-model.number="menuForm.sort"></el-input>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model.number="menuForm.status" style="width:100%">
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

const menuList = ref([])
const dialogVisible = ref(false)
const menuForm = ref({
  id: null,
  parentId: 0,
  menuName: '',
  path: '',
  component: '',
  sort: 0,
  status: 1
})

onMounted(() => getMenuList())

const getMenuList = async () => {
  const res = await $axios.get('/menu/list')
  if (res.data.code === 200) menuList.value = res.data.data
}

const openAdd = () => {
  dialogVisible.value = true
  menuForm.value = { id: null, parentId: 0, menuName: '', path: '', component: '', sort: 0, status: 1 }
}

const openEdit = (row) => {
  dialogVisible.value = true
  menuForm.value = { ...row }
}

const submitData = async () => {
  if (menuForm.value.id) {
    await $axios.put('/menu/update', menuForm.value)
    ElMessage.success('编辑成功')
  } else {
    await $axios.post('/menu/save', menuForm.value)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  getMenuList()
}

const handleDelete = async (id) => {
  await ElMessageBox.confirm('确定删除该菜单？', '提示', { type: 'warning' })
  await $axios.delete(`/menu/${id}`)
  ElMessage.success('删除成功')
  getMenuList()
}
</script>

<style scoped>
.text-green { color: #67c23a; }
.text-red { color: #f56c6c; }
</style>