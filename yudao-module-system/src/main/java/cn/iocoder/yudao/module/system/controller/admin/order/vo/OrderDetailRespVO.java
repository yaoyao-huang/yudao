package cn.iocoder.yudao.module.system.controller.admin.order.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderDetailRespVO {

    private Long id;

    private Integer status;

    private BigDecimal totalPrice;

    private Integer payType;

    private String remark;

    /** 订单明细 */
    private List<OrderItemRespVO> items;
}