package cn.iocoder.yudao.module.system.controller.admin.dish.vo;


import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class DishSimpleRespVO {
    @Schema(description = "菜品编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    @Schema(description = "菜品名称", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @Schema(description = "菜品价格", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer price;
}

