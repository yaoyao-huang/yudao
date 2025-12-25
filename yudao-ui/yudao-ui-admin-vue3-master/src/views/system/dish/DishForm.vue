<template>
  <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px">
    <el-form
      ref="formRef"
      v-loading="formLoading"
      :model="formData"
      :rules="formRules"
      label-width="80px"
    >
      <el-form-item label="菜品名称" prop="name">
        <el-input v-model="formData.name" placeholder="请输入菜品名称" />
      </el-form-item>

      <el-form-item label="图片地址" prop="image">
        <el-input v-model="formData.image" placeholder="请输入图片 URL" />
      </el-form-item>

      <el-form-item label="库存" prop="quantity">
        <el-input-number v-model="formData.quantity" :min="0" />
      </el-form-item>


      <el-form-item label="价格" prop="price">
        <el-input-number v-model="formData.price" :min="0" :precision="2" />
      </el-form-item>

      <el-form-item label="状态" prop="status">
        <el-select v-model="formData.status">
          <el-option :value="1" label="上架" />
          <el-option :value="0" label="下架" />
        </el-select>
      </el-form-item>
      <el-form-item label="菜品描述" prop="description">
  <el-input
    v-model="formData.description"
    type="textarea"
    :rows="4"
    placeholder="请输入菜品描述"
  />
</el-form-item>

    </el-form>

    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" @click="submitForm">确定</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import * as DishApi from '@/api/system/dish'
import type { DishSaveReqVO } from '@/api/system/dish'
import { ElMessage } from 'element-plus'

defineOptions({ name: 'SystemDishForm' })

const dialogVisible = ref(false)
const dialogTitle = ref('')
const formType = ref<'create' | 'update'>('create')
const formLoading = ref(false)
const formRef = ref()

const formData = ref<DishSaveReqVO>({
  id: undefined,
  name: '',
  image: '',
  quantity: 0,
  price: 0,
  status: 1,
  description: ''
})

const formRules = {
  name: [{ required: true, message: '菜品名称不能为空', trigger: 'blur' }],
  price: [{ required: true, message: '现价不能为空', trigger: 'blur' }]
}

const open = async (type: 'create' | 'update', id?: number) => {
  dialogVisible.value = true
  dialogTitle.value = type === 'create' ? '新增菜品' : '修改菜品'
  formType.value = type
  resetForm()

  if (id) {
    formLoading.value = true
    try {
      const detail = await DishApi.getDish(id)
      formData.value = { ...detail }
    } finally {
      formLoading.value = false
    }
  }
}

defineExpose({ open })

const emit = defineEmits(['success'])

const submitForm = async () => {
  await formRef.value.validate()
  formLoading.value = true
  try {
    if (formType.value === 'create') {
      await DishApi.createDish(formData.value)
    } else {
      await DishApi.updateDish(formData.value)
    }
    dialogVisible.value = false
    ElMessage.success('操作成功')
    emit('success')
  } finally {
    formLoading.value = false
  }
}

const resetForm = () => {
  formData.value = {
    id: undefined,
    name: '',
    image: '',
    quantity: 0,
    price: 0,
    description: '',
    status: 1
  }
  formRef.value?.resetFields()
}
</script>
