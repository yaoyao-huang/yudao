<template>
  <el-dialog v-model="visible" title="支付" width="400px" :close-on-click-modal="false" @close="pay">
    <div v-if="!showQRCode" style="margin-bottom: 16px">请选择支付方式</div>

    <div v-if="!showQRCode" style="display: flex; justify-content: space-between">
      <el-button type="primary" @click="showQR('wechat')">微信</el-button>
      <el-button type="success" @click="showQR('alipay')">支付宝</el-button>
      <el-button @click="cancel">取消</el-button>
    </div>

    <div v-else style="text-align: center">
      <img :src="qrCodeImage" alt="支付二维码" style="width: 200px; height: 200px; margin-bottom: 16px" />
      <div>请使用手机扫描二维码完成支付</div>
    </div>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import { useCartStore } from '@/store/modules/cart'
import { useOrderStore } from '@/store/modules/order'
import { useDishStore } from '@/store/modules/dish'

const visible = ref(false)
const showQRCode = ref(false)
const qrCodeImage = ref('../../.image/二维码.jpg') // Corrected image path
const cartStore = useCartStore()
const orderStore = useOrderStore()
const dishStore = useDishStore()

const open = () => {
  visible.value = true
  showQRCode.value = false
}
defineExpose({ open })

const showQR = (type: 'wechat' | 'alipay') => {
  qrCodeImage.value = '../../.image/二维码.jpg' // Use the same image for both payment types
  showQRCode.value = true
}

const pay = () => {
  // Simulate payment success
  orderStore.createOrder(cartStore.checkedList, 'wechat')
  
  // 减少菜品库存
  const items = cartStore.checkedList.map(item => ({
    dishId: item.dishId,
    quantity: item.quantity
  }))
  dishStore.decreaseStocks(items)
  
  cartStore.removeChecked()
  ElMessage.success('支付成功')
  visible.value = false
}

const cancel = () => {
  ElMessage.error('支付失败')
  visible.value = false
}
</script>
