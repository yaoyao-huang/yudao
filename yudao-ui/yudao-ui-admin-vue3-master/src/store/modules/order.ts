import { defineStore } from 'pinia'

export type OrderStatus = 'PAID' | 'CANCELLED' | 'UNPAID'
export type PayType = 'wechat' | 'alipay'

export interface OrderItem {
  dishId: number
  name: string
  image?: string
  price: number
  taste: number
  quantity: number
}

export interface Order {
  id: number
  items: OrderItem[]
  totalPrice: number
  payType: PayType
  status: OrderStatus
  createTime: number
}

export const useOrderStore = defineStore('order', {
  state: () => ({
    orders: [] as Order[]
  }),

  actions: {
    createOrder(items: OrderItem[], payType: PayType) {
      const now = Date.now()

      const order: Order = {
        id: now,
        items: items.map(item => ({ ...item })), // ✅ 深拷贝
        totalPrice: items.reduce(
          (sum, i) => sum + i.price * i.quantity,
          0
        ),
        payType,
        status: 'PAID',
        createTime: now
      }

      // 最新订单放最前
      this.orders.unshift(order)
    },
    removeOrder(id: number) {
    this.orders = this.orders.filter(o => o.id !== id)
  },

    /** 取消订单（以后用） */
    cancelOrder(id: number) {
      const order = this.orders.find(o => o.id === id)
      if (order) {
        order.status = 'CANCELLED'
      }
    },
    updateOrderStatus(id: number, status: OrderStatus) {
      const order = this.orders.find(o => o.id === id)
      if (order) {
        order.status = status
      }
    }
  },

  persist: {
    key: 'orders',
    storage: localStorage
  }
})
