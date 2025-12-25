<template>
  <ContentWrap>
    <el-form
      :model="queryParams"
      ref="queryFormRef"
      :inline="true"
      label-width="80px"
      class="-mb-15px"
    >
      <el-form-item label="菜品名称">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入菜品名称"
          clearable
          class="!w-200px"
        />
      </el-form-item>

      <el-form-item label="状态">
        <el-select v-model="queryParams.status" clearable class="!w-140px">
          <el-option label="上架" :value="1" />
          <el-option label="下架" :value="0" />
        </el-select>
      </el-form-item>

      <!-- 价格区间 -->
      <el-form-item label="价格">
        <el-input-number
          v-model="queryParams.minPrice"
          :min="0"
          placeholder="最低价"
        />
        <span style="margin: 0 6px">-</span>
        <el-input-number
          v-model="queryParams.maxPrice"
          :min="0"
          placeholder="最高价"
        />
      </el-form-item>

      <el-form-item>
        <el-button @click="handleQuery">
          <Icon icon="ep:search" /> 搜索
        </el-button>
        <el-button @click="resetQuery">
          <Icon icon="ep:refresh" /> 重置
        </el-button>
        <el-button
          type="primary"
          plain
          @click="handleCreate"
          v-hasPermi="['system:dish:create']"
        >
          <Icon icon="ep:plus" /> 新增
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'

export interface QueryParams {
  pageNo: number
  pageSize: number
  name?: string
  status?: number
  minPrice?: number
  maxPrice?: number
}

interface Props {
  queryParams: QueryParams
}

interface Emits {
  (e: 'query'): void
  (e: 'reset'): void
  (e: 'create'): void
}

defineProps<Props>()
const emit = defineEmits<Emits>()

defineOptions({ name: 'DishSearch' })

const queryFormRef = ref()

const handleQuery = () => {
  emit('query')
}

const resetQuery = () => {
  queryFormRef.value?.resetFields()
  emit('reset')
}

const handleCreate = () => {
  emit('create')
}
</script>
