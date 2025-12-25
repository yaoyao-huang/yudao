<template>
  <ContentWrap>
    <h2 style="margin-bottom:20px">确认订单</h2>

    <!-- 菜品列表卡片 -->
    <el-card class="items-card">
      <div class="items-list">
        <div
          v-for="(item, idx) in checkedList"
          :key="idx"
          class="item-row"
        >
          <el-image
            :src="item.image"
            class="item-image"
            fit="cover"
          />

          <div class="item-content">
            <div class="item-name">{{ item.name }}</div>
            <div class="item-taste">{{ tasteText(item.taste) }}</div>
          </div>

          <div class="item-price">¥{{ Number(item.price).toFixed(2) }}</div>

          <div class="item-qty">× {{ item.quantity }}</div>

          <div class="item-subtotal">¥{{ Number(item.price * item.quantity).toFixed(2) }}</div>
        </div>
      </div>

      <!-- 总价与按鑢 -->
      <div class="confirm-footer">
        <div class="total-section">
          <div style="font-size:12px; color:#999; margin-bottom:6px">含包装費 ¥1</div>
          <strong style="font-size:18px">
            订单合计：<span class="total-price">¥{{ Number(totalPrice + 1).toFixed(2) }}</span>
          </strong>
        </div>

        <div class="button-group">
          <el-button @click="cancel">取消</el-button>
          <el-button type="primary" @click="openPay">支付</el-button>
        </div>
      </div>
    </el-card>

    <PayDialog ref="payDialogRef" />
  </ContentWrap>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import { useRouter } from 'vue-router'
import { useCartStore } from '@/store/modules/cart'
import PayDialog from './PayDialog.vue'

const payDialogRef = ref<InstanceType<typeof PayDialog>>()

const openPay = () => {
  payDialogRef.value?.open()
}
const router = useRouter()
const cart = useCartStore()

const checkedList = computed(() => cart.checkedList)
const totalPrice = computed(() => cart.totalPrice)


const tasteText = (taste: number) => {
  switch (taste) {
    case 1:
      return '微辣'
    case 2:
      return '辣'
    default:
      return '不辣'
  }
}

const cancel = () => {
  router.back()
}

</script>

<style scoped>
.items-card {
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.04);
}

.items-list {
  display: flex;
  flex-direction: column;
  gap: 14px;
  margin-bottom: 20px;
}

.item-row {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 14px;
  background: #fafafa;
  border-radius: 8px;
  transition: all 0.3s ease;
}

.item-row:hover {
  background: #f5f5f5;
}

.item-image {
  width: 100px;
  height: 100px;
  border-radius: 6px;
  flex-shrink: 0;
}

.item-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.item-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.item-taste {
  font-size: 12px;
  color: #999;
}

.item-price {
  min-width: 90px;
  text-align: center;
  color: #ff5a1f;
  font-size: 16px;
  font-weight: 700;
}

.item-qty {
  min-width: 60px;
  text-align: center;
  color: #666;
  font-size: 14px;
}

.item-subtotal {
  min-width: 100px;
  text-align: right;
  color: #ff5a1f;
  font-size: 16px;
  font-weight: 700;
}

.confirm-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 0 0 0;
  border-top: 1px solid #f0f0f0;
}

.total-section {
  flex: 1;
}

.total-price {
  color: #ff5a1f;
  font-size: 22px;
  font-weight: 900;
  margin-left: 12px;
}

.button-group {
  display: flex;
  gap: 12px;
}

.button-group :deep(.el-button) {
  min-width: 100px;
}
</style>
