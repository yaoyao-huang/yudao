<template>
  <ContentWrap>
    <el-table v-loading="loading" :data="tableData">
      <el-table-column type="index" label="序号" width="60" />
      <el-table-column prop="name" label="菜品名称" />

      <!-- 图片 -->
      <el-table-column label="图片" width="100">
        <template #default="{ row }">
          <el-image
            v-if="row.image"
            :src="row.image"
            style="width: 60px; height: 60px"
            fit="cover"
          />
          <span v-else>无</span>
        </template>
      </el-table-column>

      <el-table-column prop="quantity" label="库存" />
      <el-table-column prop="price" label="价格" />

      <el-table-column prop="status" label="状态">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">
            {{ row.status === 1 ? '上架' : '下架' }}
          </el-tag>
        </template>
      </el-table-column>

      <!-- 操作 -->
      <el-table-column label="操作" width="260">
        <template #default="{ row }">
          <el-button link type="primary" @click="handleDetail(row.id)">
            详情
          </el-button>
          <el-button link type="primary" @click="handleUpdate(row.id)">
            修改
          </el-button>
          <el-button link type="danger" @click="handleDelete(row.id)">
            删除
          </el-button>
          <el-button link type="success" @click="handleAddCart(row)">
            加入购物车
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <Pagination
      v-model:page="currentPage"
      v-model:limit="pageSize"
      :total="total"
      @pagination="handlePagination"
    />
  </ContentWrap>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import type { DishRespVO } from '@/api/system/dish'

interface Props {
  loading: boolean
  list: DishRespVO[]
  total: number
  currentPage: number
  pageSize: number
  tableData: DishRespVO[]
}

interface Emits {
  (e: 'detail', id: number): void
  (e: 'update', id: number): void
  (e: 'delete', id: number): void
  (e: 'addCart', row: DishRespVO): void
  (e: 'pagination', pageNo: number, pageSize: number): void
}

const props = defineProps<Props>()
const emit = defineEmits<Emits>()

defineOptions({ name: 'DishTable' })

const handleDetail = (id: number) => {
  emit('detail', id)
}

const handleUpdate = (id: number) => {
  emit('update', id)
}

const handleDelete = (id: number) => {
  emit('delete', id)
}

const handleAddCart = (row: DishRespVO) => {
  emit('addCart', row)
}

const handlePagination = () => {
  emit('pagination', props.currentPage, props.pageSize)
}
</script>
