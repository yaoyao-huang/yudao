package cn.iocoder.yudao.module.system.controller.admin.dish.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class DishDetailRespVO {
    @Schema(description = "菜品编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    @Schema(description = "菜品名称", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @Schema(description = "菜品价格", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer price;

    @Schema(description = "菜品口味", requiredMode = Schema.RequiredMode.REQUIRED)
    private String taste;

    @Schema(description = "菜品描述", requiredMode = Schema.RequiredMode.REQUIRED)
    private String description;

    @Schema(description = "菜品图片地址", requiredMode = Schema.RequiredMode.REQUIRED)
    private String image;

    @Schema(description = "菜品数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer quantity;
}
