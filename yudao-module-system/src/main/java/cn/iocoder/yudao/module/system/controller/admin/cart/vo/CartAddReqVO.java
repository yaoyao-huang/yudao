package cn.iocoder.yudao.module.system.controller.admin.cart.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 购物车添加菜品 Request VO")
@Data
public class CartAddReqVO {

    @Schema(description = "菜品id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "菜品 ID 不能为空")
    private Long dish_id;

    @Schema(description = "口味", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "口味不能为空")
    private Integer taste;

    @Schema(description = "数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "数量不能为空")
    @Min(value = 1, message = "数量必须大于 0")
    private Integer quantity;
}