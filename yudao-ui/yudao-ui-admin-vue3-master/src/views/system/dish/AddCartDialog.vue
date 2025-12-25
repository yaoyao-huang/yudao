<template>
  <el-dialog v-model="visible" title="加入购物车" width="700px">
    <el-row :gutter="20">
      <!-- 左侧图片 -->
      <el-col :span="10">
        <el-image
          :src="dish.image"
          fit="cover"
          style="width: 100%; height: 260px; border-radius: 6px"
        />
      </el-col>

      <!-- 右侧信息 -->
      <el-col :span="14">
        <h3 style="margin-bottom: 10px">{{ dish.name }}</h3>

        <div style="margin-bottom: 12px">
          <el-tag type="danger">･{{ Number(dish.price).toFixed(2) }}</el-tag>
        </div>

        <el-form label-width="70px">
          <!-- 口味 -->
          <el-form-item label="口味">
            <el-radio-group v-model="form.taste">
              <el-radio :label="0">不辣</el-radio>
              <el-radio :label="1">微辣</el-radio>
              <el-radio :label="2">辣</el-radio>
            </el-radio-group>
          </el-form-item>

          <!-- 数量 -->
          <el-form-item label="数量">
            <el-input-number
              v-model="form.quantity"
              :min="1"
              :max="dish.quantity"
            />
            <span style="margin-left: 8px; color: #999">
              库存 {{ dish.quantity }}
            </span>
          </el-form-item>
        </el-form>
      </el-col>
    </el-row>

    <template #footer>
      <el-button @click="visible = false">取消</el-button>
      <el-button type="primary" @click="handleConfirm">
        加入购物车
      </el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import type { DishRespVO } from '@/api/system/dish'
import { useCartStore } from '@/store/modules/cart'

defineOptions({ name: 'AddCartDialog' })

const visible = ref(false)
const cartStore = useCartStore()

/** 当前菜品 */
const dish = ref<DishRespVO>({
  id: 0,
  name: '',
  image: '',
  quantity: 0,
  price: 0,
  status: 1,
  createTime: ''
})

/** 表单 */
const form = ref({
  taste: 0,
  quantity: 1
})

/** 对外暴露：打开弹窗 */
const open = (row: DishRespVO) => {
  dish.value = row
  form.value = {
    taste: 0,
    quantity: 1
  }
  visible.value = true
}

defineExpose({ open })

/** 确认 */
const handleConfirm = async () => {
  await cartStore.addToCart(
    dish.value,
    form.value.taste,
    form.value.quantity
  )

  ElMessage.success('已加入购物车')
  visible.value = false
}
</script>
