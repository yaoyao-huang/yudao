package cn.iocoder.yudao.module.system.service.order;

import cn.iocoder.yudao.module.system.controller.admin.order.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.order.OrderDO;

import javax.validation.Valid;
import java.util.List;

public interface OrderService {

    /**
     * 创建订单（从购物车生成）
     */
    Long createOrder(Long userId, @Valid OrderCreateReqVO reqVO);

    /**
     * 查询订单详情
     */
    OrderDetailRespVO getOrderDetail(Long userId, Long orderId);

    /**
     * 查询我的订单列表
     */
    List<OrderRespVO> getOrderList(Long userId);


    /**
     * 取消订单
     */
    void cancelOrder(Long userId, Long orderId);

    /**
     * 模拟支付成功
     */
    void payOrder(Long userId, @Valid OrderPayReqVO reqVO);
}