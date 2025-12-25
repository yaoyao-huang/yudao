package cn.iocoder.yudao.module.system.controller.admin.order;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.system.controller.admin.order.vo.*;
import cn.iocoder.yudao.module.system.service.order.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 订单")
@RestController
@RequestMapping("/system/order")
@Validated
public class OrderController {

    @Resource
    private OrderService orderService;

    // ================== 创建订单 ==================

    @PostMapping("/create")
    @Operation(summary = "创建订单（从购物车生成）")
    public CommonResult<Long> createOrder(@RequestParam("userId") Long userId,
                                          @Valid @RequestBody OrderCreateReqVO reqVO) {
        return success(orderService.createOrder(userId, reqVO));
    }

    // ================== 查询订单 ==================

    @GetMapping("/get")
    @Operation(summary = "获取订单详情")
    public CommonResult<OrderDetailRespVO> getOrderDetail(
            @RequestParam("userId") Long userId,
            @RequestParam("orderId") Long orderId) {
        return success(orderService.getOrderDetail(userId, orderId));
    }

    @GetMapping("/list")
    @Operation(summary = "查询我的订单列表")
    public CommonResult<List<OrderRespVO>> getMyOrderList(
            @RequestParam("userId") Long userId) {
        return success(orderService.getOrderList(userId));
    }

    // ================== 支付 / 取消 ==================

    @PostMapping("/pay")
    @Operation(summary = "模拟支付订单")
    public CommonResult<Boolean> payOrder(@RequestParam("userId") Long userId,
                                          @Valid @RequestBody OrderPayReqVO reqVO) {
        orderService.payOrder(userId, reqVO);
        return success(true);
    }

    @PostMapping("/cancel")
    @Operation(summary = "取消订单")
    public CommonResult<Boolean> cancelOrder(@RequestParam("userId") Long userId,
                                             @RequestParam("orderId") Long orderId) {
        orderService.cancelOrder(userId, orderId);
        return success(true);
    }
}
