package cn.iocoder.yudao.module.system.service.order;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.enums.OrderStatusEnum;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.order.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.cart.CartDO;
import cn.iocoder.yudao.module.system.dal.dataobject.order.OrderDO;
import cn.iocoder.yudao.module.system.dal.dataobject.order.OrderItemDO;
import cn.iocoder.yudao.module.system.dal.mysql.cart.CartMapper;
import cn.iocoder.yudao.module.system.dal.mysql.order.OrderItemMapper;
import cn.iocoder.yudao.module.system.dal.mysql.order.OrderMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

@Service
@Validated
@Slf4j
public class OrderServiceImpl implements OrderService {

    @Resource
    private OrderMapper orderMapper;
    @Resource
    private OrderItemMapper orderItemMapper;
    @Resource
    private CartMapper cartMapper;

    // ==================== 创建订单 ====================

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createOrder(Long userId, OrderCreateReqVO reqVO) {
        // 1. 查询购物车
        List<CartDO> cartList = cartMapper.selectListByUserId(userId);
        if (CollUtil.isEmpty(cartList)) {
            throw ServiceExceptionUtil.exception(CART_EMPTY);
        }

        // 2. 计算总价
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (CartDO cart : cartList) {
            totalPrice = totalPrice.add(cart.getSubtotal());
        }

        // 3. 创建订单
        OrderDO order = new OrderDO();
        order.setUser_id(userId); // 映射到 user_id
        order.setStatus(OrderStatusEnum.UNPAID.getStatus());
        order.setTotalPrice(totalPrice);
        order.setRemark(reqVO.getRemark());
        order.setCreateTime(LocalDateTime.now());

        orderMapper.insert(order);

        // 4. 创建订单明细
        List<OrderItemDO> itemList = new ArrayList<>();
        for (CartDO cart : cartList) {
            OrderItemDO item = new OrderItemDO();
            item.setOrderId(order.getId());
            item.setDishId(cart.getDish_id());
            item.setDishName(cart.getDishName());
            item.setDishPrice(cart.getDishPrice());
            item.setQuantity(cart.getQuantity());
            item.setTaste(cart.getTaste());
            item.setSubtotal(cart.getSubtotal());
            itemList.add(item);
        }

        // ✅ 用 BaseMapperX 自带的 insertBatch（不会再冲突）
        orderItemMapper.insertBatch(itemList);

        // 5. 清空购物车
        cartMapper.deleteByUserId(userId);

        log.info("创建订单成功 userId={}, orderId={}", userId, order.getId());
        return order.getId();
    }

    // ==================== 查询订单详情 ====================

    @Override
    public OrderDetailRespVO getOrderDetail(Long userId, Long orderId) {
        OrderDO order = orderMapper.selectById(orderId);
        if (order == null || !order.getUser_id().equals(userId)) {
            throw ServiceExceptionUtil.exception(ORDER_NOT_FOUND);
        }

        List<OrderItemDO> items = orderItemMapper.selectListByOrderId(orderId);

        OrderDetailRespVO respVO = BeanUtils.toBean(order, OrderDetailRespVO.class);
        respVO.setItems(BeanUtils.toBean(items, OrderItemRespVO.class));
        return respVO;
    }

    // ==================== 查询订单列表 ====================

    @Override
    public List<OrderRespVO> getOrderList(Long userId) {
        List<OrderDO> list = orderMapper.selectListByUserId(userId);
        return BeanUtils.toBean(list, OrderRespVO.class);
    }

    // ==================== 取消订单 ====================

    @Override
    public void cancelOrder(Long userId, Long orderId) {
        OrderDO order = orderMapper.selectById(orderId);
        if (order == null || !order.getUser_id().equals(userId)) {
            throw ServiceExceptionUtil.exception(ORDER_NOT_FOUND);
        }
        if (!OrderStatusEnum.UNPAID.getStatus().equals(order.getStatus())) {
            throw ServiceExceptionUtil.exception(ORDER_STATUS_CANNOT_CANCEL);
        }

        orderMapper.updateStatus(orderId, OrderStatusEnum.CANCELLED.getStatus());
    }

    // ==================== 模拟支付 ====================

    @Override
    public void payOrder(Long userId, OrderPayReqVO reqVO) {
        OrderDO order = orderMapper.selectById(reqVO.getOrderId());
        if (order == null || !order.getUser_id().equals(userId)) {
            throw ServiceExceptionUtil.exception(ORDER_NOT_FOUND);
        }
        if (!OrderStatusEnum.UNPAID.getStatus().equals(order.getStatus())) {
            throw ServiceExceptionUtil.exception(ORDER_STATUS_CANNOT_PAY);
        }

        orderMapper.updatePayInfo(
                reqVO.getOrderId(),
                OrderStatusEnum.PAID.getStatus(),
                reqVO.getPayType()
        );
    }
}