package cn.iocoder.yudao.module.system.controller.admin.dish.vo;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import javax.validation.constraints.NotNull;

@Schema(description ="增删改查 Request VO")

@Data
public class DishSaveReqVO {

    @Schema(description = "菜品ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

     @Schema(description = "菜品名称", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

     @Schema(description = "菜品价格", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer price;

     @Schema(description = "菜品描述", requiredMode = Schema.RequiredMode.REQUIRED)
     private String description;


     @Schema(description = "菜品图片地址", requiredMode = Schema.RequiredMode.REQUIRED)
     private String image;


    @Schema(description = "菜品状态", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer status;

     @Schema(description = "排序", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer sort;

     @Schema(description = "数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer quantity;

}

