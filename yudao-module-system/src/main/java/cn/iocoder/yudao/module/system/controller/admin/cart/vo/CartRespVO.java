package cn.iocoder.yudao.module.system.controller.admin.cart.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class CartRespVO {

    @Schema(description = "购物车明细列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<CartItemRespVO> items;

    @Schema(description = "商品总数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer totalQuantity;

    @Schema(description = "总金额", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal totalPrice;
}
