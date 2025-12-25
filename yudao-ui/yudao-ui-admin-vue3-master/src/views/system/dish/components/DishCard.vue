<template>
  <div class="dish-card">
    <!-- 菜品图片容器 -->
    <div class="dish-image-wrapper">
      <el-image
        v-if="dish.image"
        :src="dish.image"
        fit="cover"
        class="dish-image"
      />
      <div v-else class="dish-image-placeholder">
        <span>暂无图片</span>
      </div>
      
      <!-- 状态标签 -->
      <el-tag
        :type="dish.status === 1 ? 'success' : 'info'"
        class="status-tag"
      >
        {{ dish.status === 1 ? '上架' : '下架' }}
      </el-tag>
    </div>

    <!-- 菜品内容区 -->
    <div class="dish-content">
      <!-- 菜品名称 + 辣度 -->
      <div class="dish-header">
        <h3 class="dish-name">{{ dish.name }}</h3>
        <!-- 辣度火焰 -->
        <div v-if="dish.spicy && dish.spicy > 0" class="spicy-level">
          <Icon
            v-for="i in dish.spicy"
            :key="i"
            icon="ep:management"
            class="spicy-icon"
          />
        </div>
      </div>
      
      <!-- 价格和库存行 -->
      <div class="dish-price-stock">
        <div class="price-section">
          <span class="price-label">价格：</span>
          <span class="price-value">¥{{ Number(dish.price).toFixed(2) }}</span>
        </div>
        <div class="stock-section">
          <span class="stock-label">库存：</span>
          <span class="stock-value">{{ dish.quantity }}</span>
        </div>
      </div>

      <!-- 操作按钮行 -->
      <div class="dish-actions">
        <el-button
          link
          type="primary"
          @click="handleDetail"
        >
          <Icon icon="ep:view" /> 详情
        </el-button>
        <el-button
          link
          type="primary"
          @click="handleUpdate"
        >
          <Icon icon="ep:edit" /> 修改
        </el-button>
        <el-button
          link
          type="danger"
          @click="handleDelete"
        >
          <Icon icon="ep:delete" /> 删除
        </el-button>
        <el-button
          link
          type="success"
          @click="handleAddCart"
        >
          <Icon icon="ep:plus" /> 加购
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import type { DishRespVO } from '@/api/system/dish'

interface Props {
  dish: DishRespVO
}

interface Emits {
  (e: 'detail'): void
  (e: 'update'): void
  (e: 'delete'): void
  (e: 'add-cart'): void
}

defineProps<Props>()
const emit = defineEmits<Emits>()

defineOptions({ name: 'DishCard' })

const handleDetail = () => {
  emit('detail')
}

const handleUpdate = () => {
  emit('update')
}

const handleDelete = () => {
  emit('delete')
}

const handleAddCart = () => {
  emit('add-cart')
}
</script>

<style scoped lang="scss">
.dish-card {
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
  transition: all 0.3s ease;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  display: flex;
  flex-direction: column;
  height: 100%;

  &:hover {
    box-shadow: 0 6px 20px rgba(0, 0, 0, 0.15);
    transform: translateY(-2px);
  }

  .dish-image-wrapper {
    position: relative;
    width: 100%;
    height: 220px;
    overflow: hidden;
    background: #f5f5f5;

    .dish-image {
      width: 100%;
      height: 100%;
      display: block;
    }

    .dish-image-placeholder {
      width: 100%;
      height: 100%;
      display: flex;
      align-items: center;
      justify-content: center;
      color: #999;
      font-size: 14px;
    }

    .status-tag {
      position: absolute;
      top: 12px;
      right: 12px;
      z-index: 10;
      font-size: 12px;
    }
  }

  .dish-content {
    padding: 16px;
    flex: 1;
    display: flex;
    flex-direction: column;

    .dish-header {
      display: flex;
      align-items: center;
      gap: 8px;
      margin-bottom: 12px;

      .dish-name {
        margin: 0;
        font-size: 16px;
        font-weight: 500;
        color: #333;
        line-height: 1.3;
        overflow: hidden;
        text-overflow: ellipsis;
        display: -webkit-box;
        -webkit-line-clamp: 2;
        -webkit-box-orient: vertical;
        flex: 1;
      }

      .spicy-level {
        display: flex;
        gap: 2px;
        white-space: nowrap;

        .spicy-icon {
          font-size: 16px;
          color: #e74c3c;
        }
      }
    }

    .dish-price-stock {
      display: grid;
      grid-template-columns: 1fr 1fr;
      gap: 12px;
      margin-bottom: 12px;
      padding-bottom: 12px;
      border-bottom: 1px solid #f0f0f0;

      .price-section,
      .stock-section {
        display: flex;
        flex-direction: column;
        gap: 4px;

        .price-label,
        .stock-label {
          font-size: 12px;
          color: #999;
        }

        .price-value {
          font-size: 16px;
          color: #e74c3c;
          font-weight: 600;
        }

        .stock-value {
          font-size: 14px;
          color: #333;
          font-weight: 500;
        }
      }
    }

    .dish-actions {
      display: grid;
      grid-template-columns: 1fr 1fr;
      gap: 8px;
      margin-top: auto;

      :deep(.el-button) {
        padding: 6px 12px;
        height: 32px;
        font-size: 13px;
        border-radius: 4px;

        &.is-link {
          padding: 0;
          height: auto;
          
          &:hover {
            opacity: 0.8;
          }
        }
      }
    }
  }
}
</style>
