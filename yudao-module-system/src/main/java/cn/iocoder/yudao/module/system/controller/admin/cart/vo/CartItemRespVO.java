package cn.iocoder.yudao.module.system.controller.admin.cart.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItemRespVO {

    @Schema(description = "购物车id", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    @Schema(description = "菜品id", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long dish_id;

    @Schema(description = "菜品名", requiredMode = Schema.RequiredMode.REQUIRED)
    private String dishName;

    @Schema(description = "菜品单价", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal dishPrice;

    @Schema(description = "口味", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer taste;

    @Schema(description = "数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer quantity;

    @Schema(description = "小计金额", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal subtotal;
}
