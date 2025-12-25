package cn.iocoder.yudao.module.system.controller.admin.dish.vo;


import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "菜品展示 - 菜品分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class DishPageReqVO extends PageParam {

    @Schema(description = "菜品名称")
    private String name;

    @Schema(description = "菜品状态（1 上架 0 下架）")
    private Integer status;

    @Schema(description = "最低价格")
    private Integer minPrice;

    @Schema(description = "最高价格")
    private Integer maxPrice;
}

