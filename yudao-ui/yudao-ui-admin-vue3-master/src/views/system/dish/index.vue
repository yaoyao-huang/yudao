<template>
  <!-- 搜索栏 -->
  <ContentWrap>
    <el-form
      :model="queryParams"
      ref="queryFormRef"
      :inline="true"
      label-width="80px"
      class="-mb-15px"
    >
      <el-form-item label="菜品名称">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入菜品名称"
          clearable
          class="!w-200px"
        />
      </el-form-item>

      <el-form-item label="状态">
        <el-select v-model="queryParams.status" clearable class="!w-140px">
          <el-option label="上架" :value="1" />
          <el-option label="下架" :value="0" />
        </el-select>
      </el-form-item>

      <!-- 价格区间 -->
      <el-form-item label="价格">
        <el-input-number
          v-model="queryParams.minPrice"
          :min="0"
          placeholder="最低价"
        />
        <span style="margin: 0 6px">-</span>
        <el-input-number
          v-model="queryParams.maxPrice"
          :min="0"
          placeholder="最高价"
        />
      </el-form-item>


      <el-form-item>
        <el-button @click="handleQuery">
          <Icon icon="ep:search" /> 搜索
        </el-button>
        <el-button @click="resetQuery">
          <Icon icon="ep:refresh" /> 重置
        </el-button>
        <el-button
          type="primary"
          plain
          @click="openForm('create')"
          v-hasPermi="['system:dish:create']"
        >
          <Icon icon="ep:plus" /> 新增
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 菜品网格 -->
  <ContentWrap>
    <el-empty v-if="loading === false && list.length === 0" description="暂无数据" />
    
    <div v-else v-loading="loading" class="dish-grid">
      <DishCard
        v-for="item in list.map(dish => dishStore.getDish(dish.id) || dish)"
        :key="item.id"
        :dish="item"
        @detail="handleDetail(item.id)"
        @update="openForm('update', item.id)"
        @delete="handleDelete(item.id)"
        @add-cart="addCartRef.open(item)"
      />
    </div>

    <Pagination
      v-model:page="queryParams.pageNo"
      v-model:limit="queryParams.pageSize"
      :total="total"
      @pagination="getList"
    />
  </ContentWrap>

  <DishForm ref="formRef" @success="getList" />
  <AddCartDialog ref="addCartRef"/>
</template>
<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import * as DishApi from '@/api/system/dish'
import type { DishRespVO } from '@/api/system/dish'
import DishForm from './DishForm.vue'
import DishCard from './components/DishCard.vue'
import { ElMessageBox, ElMessage } from 'element-plus'
import AddCartDialog from './AddCartDialog.vue'
import { useDishStore } from '@/store/modules/dish'

defineOptions({ name: 'SystemDish' })

const router = useRouter()
const loading = ref(false)
const list = ref<DishRespVO[]>([])
const total = ref(0)
const addCartRef = ref()
const dishStore = useDishStore()

const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  name: undefined as string | undefined,
  status: undefined as number | undefined,
  minPrice: undefined as number | undefined,
  maxPrice: undefined as number | undefined,
})

const queryFormRef = ref()
const formRef = ref()

const getList = async () => {
  loading.value = true
  try {
    const { list: data, total: count } =
      await DishApi.getDishPage(queryParams)
    list.value = data
    // 将菜品添加到dishStore，用于库存管理
    dishStore.addDishes(data)
    total.value = count
  } finally {
    loading.value = false
  }
}

const handleQuery = () => {
  queryParams.pageNo = 1
  getList()
}

const resetQuery = () => {
  queryFormRef.value?.resetFields()
  handleQuery()
}

const openForm = (type: 'create' | 'update', id?: number) => {
  formRef.value.open(type, id)
}

const handleDelete = async (id: number) => {
  await ElMessageBox.confirm('确认删除该菜品？', '提示')
  await DishApi.deleteDish(id)
  ElMessage.success('删除成功')
  getList()
}

const handleDetail = (id: number) => {
  router.push({ path: '/dish/detail', query: { id } })
}

onMounted(getList)
</script>

<style scoped lang="scss">
.dish-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
  padding: 20px 0;
}
</style>
