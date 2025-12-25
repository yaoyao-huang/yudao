<template>
  <div class="home-container">
    <!-- 顶部导航栏 -->
    <div class="header">
      <div class="header-content">
        <h1 class="logo">网上订餐系统</h1>
        <nav class="nav">
          <a href="#" class="nav-link active">首页</a>
          <a href="#" class="nav-link">美食交流</a>
          <a href="#" class="nav-link">公告栏</a>
          <a href="#" class="nav-link">美食资讯</a>
        </nav>
        <div class="header-right">
          <el-input
            v-model="searchText"
            placeholder="输入关键词"
            style="width: 150px"
          />
          <el-button type="primary" size="small" @click="handleSearch">搜索</el-button>
          
          <el-divider direction="vertical" />
          
        </div>
      </div>
    </div>

    <!-- 横幅图片 -->
    <div class="banner" style="background-image: url('../../.image/美食.jpg')">
    </div>

    <!-- 公告栏 -->
    <div class="notice-section">
      <div class="section-header">
        <h2>公告栏</h2>
        <el-button type="primary" link>更多</el-button>
      </div>
      <el-card class="notice-card">
        <div class="notice-title">欢迎来到网上订餐系统</div>
        <div class="notice-content">
          尊敬的用户，欢迎使用我们的在线订餐服务平台！为了给您提供最优质的用餐体验，我们推出了便捷的菜品浏览、在线订餐、支付等功能。平台所有菜品均采用新鲜食材，由专业厨师精心烹饪而成。我们承诺为您提供安全、卫生、美味的餐饮服务，秉承品质优先、服务至上的理念，让每一位顾客都能享受到最地道的美食体验。如有任何问题或建议，欢迎随时与我们联系，感谢您的支持与信任！
        </div>
      </el-card>
    </div>

    <!-- 菜品中心 -->
    <div class="dish-section">
      <div class="section-header">
        <h2>菜品中心</h2>
        <el-button type="primary" link>更多</el-button>
      </div>
      <el-row :gutter="20">
        <el-col v-for="dish in dishes" :key="dish.id" :xl="6" :lg="8" :md="12" :sm="24" :xs="24">
          <el-card shadow="hover" class="dish-card" @click="handleDishClick(dish.id)">
            <template #header>
              <div class="card-header">
                <span>{{ dish.name }}</span>
              </div>
            </template>
            <img :src="dish.image" class="dish-image" alt="菜品图片" />
            <div class="dish-info">
              <p class="price">･{{ Number(dish.price).toFixed(2) }}</p>
              <p class="quantity">库存：{{ dish.quantity }}</p>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import * as DishApi from '@/api/system/dish'

defineOptions({ name: 'Index' })

const router = useRouter()
const searchText = ref('')
const dishes = ref<any[]>([])

// 获取菜品列表
const getDishes = async () => {
  try {
    const { list } = await DishApi.getDishPage({
      pageNo: 1,
      pageSize: 12,
      status: 1
    })
    dishes.value = list
  } catch (error) {
    console.error('获取菜品列表失败:', error)
  }
}

const handleSearch = () => {
  console.log('搜索:', searchText.value)
}

const handleLogin = () => {
  router.push('/login')
}

const handleRegister = () => {
  // 跳转到注册页面
  console.log('跳转到注册页面')
}

const handleDishClick = (id: number) => {
  router.push({
    path: '/dish/detail',
    query: { id }
  })
}

onMounted(() => {
  getDishes()
})
</script>

<style scoped lang="scss">
.home-container {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.header {
  background-color: #5a5a5a;
  color: white;
  padding: 16px 0;
  position: sticky;
  top: 0;
  z-index: 100;

  .header-content {
    max-width: 1200px;
    margin: 0 auto;
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 0 20px;
  }

  .logo {
    font-size: 20px;
    font-weight: bold;
    margin: 0;
    white-space: nowrap;
  }

  .nav {
    flex: 1;
    display: flex;
    justify-content: center;
    gap: 30px;
    margin: 0 30px;

    .nav-link {
      color: white;
      text-decoration: none;
      font-size: 14px;
      transition: color 0.3s;

      &:hover,
      &.active {
        color: #ff6b6b;
      }
    }
  }

  .header-right {
    display: flex;
    align-items: center;
    gap: 8px;
    white-space: nowrap;
  }
}

.banner {
  width: 100%;
  height: 300px;
  background-size: cover;
  background-position: center;
  margin-bottom: 40px;
}

.notice-section,
.dish-section {
  max-width: 1200px;
  margin: 0 auto 40px;
  padding: 0 20px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;

  h2 {
    font-size: 24px;
    margin: 0;
    color: #333;
  }
}

.notice-card {
  border: 2px solid #ff6b6b;
  border-radius: 8px;

  .notice-title {
    font-size: 18px;
    font-weight: bold;
    margin-bottom: 16px;
    color: #333;
  }

  .notice-content {
    font-size: 14px;
    line-height: 1.8;
    color: #666;
  }
}

.dish-card {
  cursor: pointer;
  transition: transform 0.3s;

  &:hover {
    transform: translateY(-5px);
  }

  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }

  .dish-image {
    width: 100%;
    height: 200px;
    object-fit: cover;
    margin-bottom: 12px;
    border-radius: 4px;
  }

  .dish-info {
    p {
      margin: 8px 0;
      font-size: 14px;

      &.price {
        font-size: 18px;
        font-weight: bold;
        color: #ff6b6b;
      }

      &.quantity {
        color: #999;
      }
    }
  }
}

@media (max-width: 768px) {
  .header {
    .header-content {
      flex-direction: column;
      gap: 12px;
    }

    .nav {
      flex-direction: column;
      gap: 12px;
      margin: 12px 0;
    }

    .header-right {
      flex-direction: column;
      width: 100%;

      :deep(.el-input) {
        width: 100% !important;
      }
    }
  }
}
</style>

