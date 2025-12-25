package cn.iocoder.yudao.module.system.controller.admin.dish.vo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@Data
public class DishAddCartReqVO {

    @NotNull(message = "菜品 ID 不能为空")
    private Long dishId;

    @NotNull(message = "购买数量不能为空")
    @Min(value = 1, message = "购买数量不能小于 1")
    private Integer quantity;
}
