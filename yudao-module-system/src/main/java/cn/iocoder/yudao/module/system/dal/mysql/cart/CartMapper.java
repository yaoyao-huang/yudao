package cn.iocoder.yudao.module.system.dal.mysql.cart;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.dal.dataobject.cart.CartDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface CartMapper extends BaseMapperX<CartDO> {

    /**
     * 查询某个用户的购物车列表
     *
     * @param userId 用户编号
     * @return 购物车列表
     */
    default List<CartDO> selectListByUserId(Long userId) {
        return selectList(new LambdaQueryWrapperX<CartDO>()
                .eq(CartDO::getUser_id, userId)
                .orderByAsc(CartDO::getCreateTime));
    }

    /**
     * 根据 用户 + 菜品 + 口味 查询购物车项
     * （用于：已存在则数量 +1）
     */
    default CartDO selectByUserIdAndDishIdAndTaste(Long userId, Long dishId, Integer taste) {
        return selectOne(new LambdaQueryWrapperX<CartDO>()
                .eq(CartDO::getUser_id, userId)
                .eq(CartDO::getDish_id, dishId)
                .eq(CartDO::getTaste, taste));
    }

    /**
     * 删除某个用户的全部购物车
     */
    default void deleteByUserId(Long userId) {
        delete(new LambdaQueryWrapperX<CartDO>()
                .eq(CartDO::getUser_id, userId));
    }

    /**
     * 批量删除购物车项
     */
    default void deleteByIdsAndUserId(Collection<Long> ids, Long userId) {
        delete(new LambdaQueryWrapperX<CartDO>()
                .in(CartDO::getId, ids)
                .eq(CartDO::getUser_id, userId));
    }

    /**
     * 删除指定菜品（某个口味）
     */
    default void deleteByUserIdAndDishIdAndTaste(Long userId, Long dishId, Integer taste) {
        delete(new LambdaQueryWrapperX<CartDO>()
                .eq(CartDO::getUser_id, userId)
                .eq(CartDO::getDish_id, dishId)
                .eq(CartDO::getTaste, taste));
    }
}
