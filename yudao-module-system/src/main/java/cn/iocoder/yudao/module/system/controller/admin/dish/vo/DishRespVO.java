package cn.iocoder.yudao.module.system.controller.admin.dish.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;


@Data
public class DishRespVO {

    @Schema(description = "菜品编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    @Schema(description = "菜品名称", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @Schema(description = "菜品名称", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer price;

    @Schema(description = "菜品口味", requiredMode = Schema.RequiredMode.REQUIRED)
    private String taste;

    @Schema(description = "菜品描述", requiredMode = Schema.RequiredMode.REQUIRED)
    private String description;

    @Schema(description = "菜品图片地址", requiredMode = Schema.RequiredMode.REQUIRED)
    private String image;

    @Schema(description = "菜品状态", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer status;

    @Schema(description = "菜品分类", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer sort;

    @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "菜品库存", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer quantity;
}
