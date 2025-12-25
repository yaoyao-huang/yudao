<template>
  <ContentWrap>
    <h2 style="margin-bottom:16px">我的订单</h2>

    <el-empty
      v-if="orders.length === 0"
      description="暂无订单"
    />

    <el-card
      v-for="order in orders"
      :key="order.id"
      style="margin-bottom:20px"
      class="order-card"
    >
      <!-- 订单头 -->
      <div class="order-header">
        <div class="order-info">
          <div class="order-id">订单号：{{ order.id }}</div>
          <span class="order-time">
            支付时间：{{ formatTime(order.createTime) }}
          </span>
        </div>

        <div class="order-actions">
          <el-tag type="success">支付成功</el-tag>
          <el-button
            link
            type="danger"
            style="margin-left:12px"
            @click="remove(order.id)"
          >
            删除
          </el-button>
        </div>
      </div>

      <el-divider style="margin:12px 0" />

      <!-- 菜品列表（卡片式） -->
      <div class="items-container">
        <div
          v-for="(item, idx) in order.items"
          :key="idx"
          class="item-card"
        >
          <el-image
            :src="item.image"
            class="item-image"
            fit="cover"
          />

          <div class="item-details">
            <div class="item-name">{{ item.name }}</div>
            <div class="item-taste">{{ tasteText(item.taste) }}</div>
            <div class="item-price">¥{{ Number(item.price).toFixed(2) }}</div>
          </div>

          <div class="item-qty">× {{ item.quantity }}</div>

          <div class="item-subtotal">¥{{ Number(item.price * item.quantity).toFixed(2) }}</div>
        </div>
      </div>

      <!-- 总价 -->
      <div class="order-footer">
        <div style="flex:1;">
          <div style="font-size:12px; color:#999; margin-bottom:4px">含包装費 ¥1</div>
          <span>订单合计：</span>
        </div>
        <strong class="total-price">¥{{ Number(order.totalPrice + 1).toFixed(2) }}</strong>
      </div>
    </el-card>
  </ContentWrap>
</template>

<script setup lang="ts">
import { storeToRefs } from 'pinia'
import { useOrderStore } from '@/store/modules/order'

const orderStore = useOrderStore()
const { orders } = storeToRefs(orderStore)

const remove = (id: number) => {
  orderStore.removeOrder(id)
}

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

const formatTime = (time: number) => {
  const d = new Date(time)
  return `${d.getFullYear()}-${d.getMonth() + 1}-${d.getDate()}
    ${d.getHours().toString().padStart(2, '0')}:${d
    .getMinutes()
    .toString()
    .padStart(2, '0')}`
}
</script>

<style scoped>
.order-card {
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.04);
}

.order-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 0 12px 0;
}

.order-info {
  flex: 1;
}

.order-id {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 6px;
}

.order-time {
  color: #909399;
  font-size: 13px;
}

.order-actions {
  display: flex;
  align-items: center;
  gap: 12px;
}

.items-container {
  display: flex;
  flex-direction: column;
  gap: 14px;
  margin: 16px 0;
}

.item-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 14px;
  background: #fafafa;
  border-radius: 8px;
  transition: all 0.3s ease;
}

.item-card:hover {
  background: #f5f5f5;
}

.item-image {
  width: 100px;
  height: 100px;
  border-radius: 6px;
  flex-shrink: 0;
}

.item-details {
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
  font-size: 16px;
  color: #ff5a1f;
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

.order-footer {
  display: flex;
  justify-content: flex-end;
  align-items: center;
  padding: 12px 0 0 0;
  border-top: 1px solid #f0f0f0;
  gap: 12px;
  font-size: 16px;
  color: #333;
}

.total-price {
  color: #ff5a1f;
  font-size: 22px;
  font-weight: 900;
}
</style>
