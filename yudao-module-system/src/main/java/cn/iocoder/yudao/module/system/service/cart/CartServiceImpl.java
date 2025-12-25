package cn.iocoder.yudao.module.system.service.cart;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.cart.vo.CartAddReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.cart.CartDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dish.DishDO;
import cn.iocoder.yudao.module.system.dal.mysql.cart.CartMapper;
import cn.iocoder.yudao.module.system.dal.mysql.dish.DishMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import cn.iocoder.yudao.module.system.controller.admin.cart.vo.*;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;
@Service
@Validated
@Slf4j
public class CartServiceImpl implements CartService {

    @Resource
    private CartMapper cartMapper;

    @Resource
    private DishMapper dishMapper;

    // ==================== 添加 ====================

    @Override
    public void addCart(Long userId, CartAddReqVO reqVO) {
        // 1. 校验菜品是否存在
        DishDO dish = dishMapper.selectById(reqVO.getDish_id());
        if (dish == null) {
            throw exception(DISH_NOT_FOUND);
        }

        // 2. 查询是否已存在（同用户 + 同菜品 + 同口味）
        CartDO cart = cartMapper.selectByUserIdAndDishIdAndTaste(
                userId, reqVO.getDish_id(), reqVO.getTaste());

        if (cart != null) {
            // 已存在：数量累加
            int newQuantity = cart.getQuantity() + reqVO.getQuantity();
            cart.setQuantity(newQuantity);
            cart.setSubtotal(calcSubtotal(cart.getDishPrice(), newQuantity));
            cartMapper.updateById(cart);

            log.info("购物车数量累加 userId={}, cartId={}, quantity={}",
                    userId, cart.getId(), newQuantity);
            return;
        }

        // 3. 不存在：新增
        CartDO newCart = new CartDO();
        newCart.setUser_id(userId);
        newCart.setDish_id(dish.getId());
        newCart.setDishName(dish.getName());
        newCart.setDishPrice(dish.getPrice());
        newCart.setTaste(reqVO.getTaste());
        newCart.setQuantity(reqVO.getQuantity());
        newCart.setSubtotal(calcSubtotal(dish.getPrice(), reqVO.getQuantity()));

        cartMapper.insert(newCart);

        log.info("加入购物车成功 userId={}, dishId={}, quantity={}",
                userId, dish.getId(), reqVO.getQuantity());
    }

    // ==================== 修改数量 ====================

    @Override
    public void updateQuantity(Long userId, CartUpdateQuantityReqVO reqVO) {
        CartDO cart = cartMapper.selectById(reqVO.getId());
        if (cart == null || !cart.getUser_id().equals(userId)) {
            throw exception(CART_ITEM_NOT_FOUND);
        }

        cart.setQuantity(reqVO.getQuantity());
        cart.setSubtotal(calcSubtotal(cart.getDishPrice(), reqVO.getQuantity()));
        cartMapper.updateById(cart);
    }

    // ==================== 删除 ====================

    @Override
    public void deleteItem(Long userId, Long id) {
        CartDO cart = cartMapper.selectById(id);
        if (cart == null || !cart.getUser_id().equals(userId)) {
            throw exception(CART_ITEM_NOT_FOUND);
        }
        cartMapper.deleteById(id);
    }

    @Override
    public void clearCart(Long userId) {
        cartMapper.deleteByUserId(userId);
    }

    // ==================== 查询 ====================

    @Override
    public CartRespVO getCart(Long userId) {
        List<CartDO> list = cartMapper.selectListByUserId(userId);

        CartRespVO respVO = new CartRespVO();
        respVO.setItems(BeanUtils.toBean(list, CartItemRespVO.class));

        BigDecimal totalPrice = BigDecimal.ZERO;
        int totalQuantity = 0;

        for (CartDO cart : list) {
            totalPrice = totalPrice.add(cart.getSubtotal());
            totalQuantity += cart.getQuantity();
        }

        respVO.setTotalPrice(totalPrice);
        respVO.setTotalQuantity(totalQuantity);

        return respVO;
    }

    @Override
    public List<CartDO> getCartList(Long userId) {
        return cartMapper.selectListByUserId(userId);
    }

    // ==================== 工具方法 ====================

    private BigDecimal calcSubtotal(BigDecimal price, Integer quantity) {
        return price.multiply(BigDecimal.valueOf(quantity));
    }
}
