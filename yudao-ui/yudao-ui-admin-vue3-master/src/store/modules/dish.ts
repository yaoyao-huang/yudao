import { defineStore } from 'pinia'
import type { DishRespVO } from '@/api/system/dish'

export const useDishStore = defineStore('dish', {
  state: () => ({
    dishes: new Map<number, DishRespVO>()
  }),

  actions: {
    /** 添加菜品到缓存 */
    addDish(dish: DishRespVO) {
      this.dishes.set(dish.id, { ...dish })
    },

    /** 批量添加菜品到缓存 */
    addDishes(dishes: DishRespVO[]) {
      dishes.forEach(dish => {
        this.dishes.set(dish.id, { ...dish })
      })
    },

    /** 减少菜品库存 */
    decreaseStock(dishId: number, quantity: number) {
      const dish = this.dishes.get(dishId)
      if (dish) {
        dish.quantity = Math.max(0, dish.quantity - quantity)
      }
    },

    /** 减少多个菜品库存 */
    decreaseStocks(items: Array<{ dishId: number; quantity: number }>) {
      items.forEach(item => {
        this.decreaseStock(item.dishId, item.quantity)
      })
    },

    /** 获取菜品 */
    getDish(dishId: number) {
      return this.dishes.get(dishId)
    },

    /** 清除缓存 */
    clearCache() {
      this.dishes.clear()
    }
  }
})
