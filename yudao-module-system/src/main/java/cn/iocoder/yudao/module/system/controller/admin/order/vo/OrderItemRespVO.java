package cn.iocoder.yudao.module.system.controller.admin.order.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItemRespVO {

    private Long dishId;

    private String dishName;

    private BigDecimal dishPrice;

    private Integer taste;

    private Integer quantity;

    private BigDecimal subtotal;
}
