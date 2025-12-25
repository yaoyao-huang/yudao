package cn.iocoder.yudao.module.system.controller.admin.cart.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 购物车删除菜品 Request VO")
@Data
public class CartDeleteReqVO {

    @Schema(description = "购物车id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "购物车项 ID 不能为空")
    private Long id;
}