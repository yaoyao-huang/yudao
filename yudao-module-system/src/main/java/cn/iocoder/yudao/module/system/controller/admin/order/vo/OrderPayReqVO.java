package cn.iocoder.yudao.module.system.controller.admin.order.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class OrderPayReqVO {

    @Schema(description = "订单编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    private Long orderId;

    @Schema(description = "支付方式（1-微信 2-支付宝）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    private Integer payType;
}
