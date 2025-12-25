package cn.iocoder.yudao.module.system.service.cart;

import cn.iocoder.yudao.module.system.controller.admin.cart.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.cart.CartDO;

import java.util.*;
public interface CartService {
    /**
     * 添加菜品到购物车
     *
     * @param userId 用户编号
     * @param reqVO  添加请求
     */
    void addCart(Long userId, CartAddReqVO reqVO);

    /**
     * 修改购物车菜品数量
     *
     * @param userId 用户编号
     * @param reqVO  修改请求
     */
    void updateQuantity(Long userId, CartUpdateQuantityReqVO reqVO);

    /**
     * 删除购物车中的某一项
     *
     * @param userId 用户编号
     * @param id     购物车项 ID
     */
    void deleteItem(Long userId, Long id);

    /**
     * 清空购物车
     *
     * @param userId 用户编号
     */
    void clearCart(Long userId);

    /**
     * 查看购物车（包含明细 + 总价）
     *
     * @param userId 用户编号
     * @return 购物车响应
     */
    CartRespVO getCart(Long userId);

    /**
     * 查询用户购物车列表（内部使用）
     *
     * @param userId 用户编号
     * @return 购物车项列表
     */
    List<CartDO> getCartList(Long userId);
}
