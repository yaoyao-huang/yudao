package cn.iocoder.yudao.module.system.dal.dataobject.dish;

import cn.iocoder.yudao.framework.common.enums.DishStatusEnum;
import cn.iocoder.yudao.framework.common.enums.TasteStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@TableName("system_dish")
@KeySequence("system_dish_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class DishDO extends TenantBaseDO {

    /**
     * 菜品 ID
     */
    @TableId
    private Long id;

    /**
     * 菜品名称
     */
    private String name;

    /**
     * 菜品价格（单位：分）
     */
    private BigDecimal price;

    /**
     * 菜品描述
     */
    private String description;

    /**
     * 菜品图片地址
     */
    private String image;

    /**
     * 菜品状态
     *
     * 枚举 {@link DishStatusEnum}
     */
    private Integer status;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 数量
     */
    private Integer quantity;

}
