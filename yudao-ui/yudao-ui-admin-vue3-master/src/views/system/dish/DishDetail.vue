<template>
  <ContentWrap>
    <el-card v-loading="loading">
      <el-row :gutter="24">
        <!-- 左侧：图片 -->
        <el-col :span="10">
          <el-image
            v-if="dish.image"
            :src="dish.image"
            style="width: 100%; max-height: 360px"
            fit="cover"
          />
          <div v-else class="no-image">暂无图片</div>
        </el-col>

        <!-- 右侧：信息 -->
        <el-col :span="14">
          <el-descriptions
            title="菜品信息"
            :column="1"
            border
          >
            <el-descriptions-item label="菜品名称">
              {{ dish.name }}
            </el-descriptions-item>

            <el-descriptions-item label="价格">
¥ {{ Number(dish.price).toFixed(2) }}
            </el-descriptions-item>

            <el-descriptions-item label="库存">
              {{ dish.quantity }}
            </el-descriptions-item>

            <el-descriptions-item label="状态">
              <el-tag :type="dish.status === 1 ? 'success' : 'info'">
                {{ dish.status === 1 ? '上架' : '下架' }}
              </el-tag>
            </el-descriptions-item>

            <el-descriptions-item label="菜品描述">
              {{ dish.description || '暂无描述' }}
            </el-descriptions-item>
          </el-descriptions>
        </el-col>
      </el-row>
    </el-card>
  </ContentWrap>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import * as DishApi from '@/api/system/dish'
import type { DishRespVO } from '@/api/system/dish'

defineOptions({ name: 'DishDetail' })

const route = useRoute()
const loading = ref(false)

const dish = ref<Partial<DishRespVO>>({})

const getDetail = async () => {
  const id = Number(route.query.id)
  if (!id) return

  loading.value = true
  try {
    dish.value = await DishApi.getDish(id)
  } finally {
    loading.value = false
  }
}

onMounted(getDetail)
</script>

<style scoped>
.no-image {
  height: 360px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #999;
  background: #f5f5f5;
}
</style>
