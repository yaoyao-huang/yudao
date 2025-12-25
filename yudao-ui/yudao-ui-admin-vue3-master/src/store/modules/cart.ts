import { defineStore } from 'pinia'
import * as DishApi from '@/api/system/dish'

export interface CartItem {
  dishId: number
  name: string
  image?: string
  price: number
  taste: number
  quantity: number
  checked: boolean
}

const STORAGE_KEY = 'cart-items'

export const useCartStore = defineStore('cart', {
  state: () => ({
    items: JSON.parse(localStorage.getItem(STORAGE_KEY) || '[]') as CartItem[]
  }),

  getters: {
    /** 已选商品 */
    checkedList(state) {
      return state.items.filter(item => item.checked)
    },

    /** 是否全选 */
    isAllChecked(state) {
      return state.items.length > 0 && state.items.every(i => i.checked)
    },

    /** 总价 */
    totalPrice(state) {
      return state.items
    .filter(item => item.checked)
    .reduce((sum, item) => sum + item.price * item.quantity, 0)
    }
  },

  actions: {
    /** 同步 localStorage */
    persist() {
      localStorage.setItem(STORAGE_KEY, JSON.stringify(this.items))
    },

    /** 加入购物车 */
    async addToCart(dish, taste: number, quantity: number) {
      // 后端
      await DishApi.addDishToCart({
        dishId: dish.id,
        taste,
        quantity
      })

      // 前端
      const exist = this.items.find(
        i => i.dishId === dish.id && i.taste === taste
      )

      if (exist) {
        exist.quantity += quantity
      } else {
        this.items.push({
          dishId: dish.id,
          name: dish.name,
          image: dish.image,
          price: dish.price,
          taste,
          quantity,
          checked: true
        })
      }

      this.persist()
    },

    /** 删除 */
    removeItem(index: number) {
      this.items.splice(index, 1)
      this.persist()
    },
    removeChecked() {
  this.items = this.items.filter(item => !item.checked)
},


    /** 修改数量 */
    changeQuantity(index: number, quantity: number) {
      this.items[index].quantity = quantity
      this.persist()
    },

    /** 单选 */
    toggleItem(index: number, checked: boolean) {
      this.items[index].checked = checked
      this.persist()
    },

    /** 全选 / 取消全选 */
    toggleAll(checked: boolean) {
      this.items.forEach(item => (item.checked = checked))
      this.persist()
    },

    clear() {
      this.items = []
      this.persist()
    }
  }
})
