<template>
  <ContentWrap>
    <h2 style="margin-bottom: 16px">购物车</h2>

    <!-- 空状态 -->
    <el-empty
      v-if="cart.items.length === 0"
      description="购物车为空"
    />

    <!-- 卡片化购物车列表 -->
    <div v-else class="cart-list">
      <div
        v-for="(row, index) in cart.items"
        :key="index"
        class="cart-item large"
      >
        <el-checkbox
          class="check-circle"
          :model-value="row.checked"
          @change="val => cart.toggleItem(index, !!val)"
        />

        <div class="card-content">
          <el-image :src="row.image" class="dish-image" fit="cover" />

          <div class="card-main">
            <div class="item-title">{{ row.name }}</div>

            <div class="price-row">
              <div class="price">￥{{ Number(row.price).toFixed(2) }}</div>
            </div>

            <div class="item-sub">
              <div class="item-taste">{{ tasteText(row.taste) }}</div>
            </div>
          </div>

          <div class="card-actions">
            <el-input-number
              v-model="row.quantity"
              :min="1"
              :controls-position="'right'"
              @change="val => changeQuantity(index, val ?? 1)"
              class="qty-large"
            />
            <el-button type="text" class="del-btn" @click="remove(index)">删除</el-button>
          </div>
        </div>
      </div>
    </div>

    <!-- 底部固定汇总栏 -->
    <div v-if="cart.items.length" class="cart-bottom">
      <div class="left">
        <el-checkbox :model-value="cart.isAllChecked" @change="toggleAll">全选</el-checkbox>
      </div>

      <div class="middle">
        <div class="sum">合计：<span class="sum-price">￥{{ (cart.totalPrice + packagingFee).toFixed(2) }}</span></div>
        <div class="fee">含包装费 ￥{{ packagingFee }}</div>
      </div>

      <div class="right">
        <el-button
          type="primary"
          class="checkout-btn"
          :disabled="selectedCount === 0"
          @click="goConfirm"
        >
          结算({{ selectedCount }})
        </el-button>
      </div>
    </div>
  </ContentWrap>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useCartStore } from '@/store/modules/cart'
import { useRouter } from 'vue-router'

defineOptions({ name: 'CartIndex' })

const cart = useCartStore()
const router = useRouter()


const goConfirm = () => {
  router.push('/order/confirm')
}

const packagingFee = 1
const selectedCount = computed(() => cart.checkedList.length)

/** 全选 / 取消全选 */
const toggleAll = (val: boolean) => {
  cart.toggleAll(val)
}

/** 删除 */
const remove = (index: number) => {
  cart.removeItem(index)
}

/** 修改数量 */
const changeQuantity = (index: number, quantity: number) => {
  cart.changeQuantity(index, quantity)
}

/** 口味文本 */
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
</script>

<style scoped>
.cart-list { display:flex; flex-direction:column; gap:20px; padding-bottom: 120px; }
.cart-item { background:#fff; border-radius:14px; padding:18px; box-shadow:0 4px 12px rgba(0,0,0,0.04); display:flex; align-items:center; }
.cart-item.large { padding: 20px 22px; }
.check-circle { margin-right:18px; }
.check-circle ::v-deep .el-checkbox__inner { width:26px; height:26px; border-radius:50%; }
.check-circle ::v-deep .el-checkbox.is-checked .el-checkbox__inner { background:#ff6b35; border-color:#ff6b35; }
.card-content { display:flex; align-items:center; width:100%; gap:18px; }
.dish-image { width:120px; height:120px; border-radius:8px; flex-shrink:0; }
.card-main { flex:1; display:flex; flex-direction:column; }
.item-title { font-size:20px; font-weight:800; color:#111; margin-bottom:8px; }
.price-row { display:flex; align-items:center; gap:12px; }
.price-row .price { color:#ff5a1f; font-size:22px; font-weight:900; }
.price-row .origin { text-decoration: line-through; color:#bbb; font-size:14px; }
.item-sub { color:#999; font-size:12px; margin-top:8px; }
.card-actions { display:flex; flex-direction:column; align-items:flex-end; gap:10px; }
.qty-large ::v-deep .el-input-number { border-radius:6px; min-width:120px; padding:8px; text-align:center; }
.del-btn { color:#f56c6c; }
.cart-bottom { position:fixed; left:12px; right:12px; bottom:12px; display:flex; align-items:center; justify-content:space-between; padding:14px 18px; background:#fff; box-shadow:0 8px 24px rgba(0,0,0,0.08); border-radius:12px; }
.cart-bottom .left { display:flex; align-items:center; gap:8px; }
.cart-bottom .middle { text-align:center; }
.sum-price { color:#ff5a1f; font-size:26px; font-weight:900; margin-left:6px; }
.fee { color:#999; font-size:12px; margin-top:4px; }
.checkout-btn { background:#ff5a1f; border-color:#ff5a1f; color:#fff; padding:14px 28px; border-radius:34px; font-size:16px; box-shadow: 0 6px 18px rgba(255,90,31,0.18); }
.checkout-btn:disabled { opacity:0.5; }
</style>
