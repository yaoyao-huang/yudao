import request from '@/config/axios'

/** 分页结果（与后端 PageResult 对齐） */
export interface PageResult<T> {
  list: T[]
  total: number
}

/** 分页查询参数 */
export interface DishPageReqVO {
  pageNo: number
  pageSize: number
  name?: string
  status?: number
  minPrice?: number
  maxPrice?: number
}


/** 菜品返回 VO（列表 / 详情） */
export interface DishRespVO {
  id: number
  name: string
  image?: string
  quantity: number
  price: number
  status: number
  createTime: string
  description?: string
  spicy?: number // 辣度等级（0-3：0=不辣，1=轻微，2=中等，3=很辣）
}

/** 新增 / 修改菜品 VO */
export interface DishSaveReqVO {
  id?: number
  name: string
  image?: string
  quantity: number
  price: number
  status: number
  description?: string
  spicy?: number // 辣度等级（0-3）
}

/** 分页查询菜品 */
export const getDishPage = (
  params: DishPageReqVO
): Promise<PageResult<DishRespVO>> => {
  return request.get({
    url: '/system/dish/page',
    params
  })
}

/** 查询菜品详情 */
export const getDish = (id: number): Promise<DishRespVO> => {
  return request.get({
    url: '/system/dish/get',
    params: { id }
  })
}

/** 新增菜品 */
export const createDish = (data: DishSaveReqVO): Promise<number> => {
  return request.post({
    url: '/system/dish/create',
    data
  })
}

/** 修改菜品 */
export const updateDish = (data: DishSaveReqVO): Promise<boolean> => {
  return request.put({
    url: '/system/dish/update',
    data
  })
}

/** 删除菜品 */
export const deleteDish = (id: number): Promise<boolean> => {
  return request.delete({
    url: '/system/dish/delete',
    params: { id }
  })
}

/** 加入购物车 */
export const addDishToCart = (data: {
  dishId: number
  taste: number
  quantity: number
}): Promise<boolean> => {
  return request.post({
    url: '/system/dish/app/add-cart',
    data
  })
}
