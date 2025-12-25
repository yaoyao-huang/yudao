package cn.iocoder.yudao.module.system.controller.admin.order.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OrderRespVO {

    private Long id;

    @Schema(description = "订单状态")
    private Integer status;

    @Schema(description = "订单总金额")
    private BigDecimal totalPrice;

    @Schema(description = "支付方式")
    private Integer payType;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
