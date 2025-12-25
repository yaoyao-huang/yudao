package cn.iocoder.yudao.module.system.dal.dataobject.order;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@TableName("system_order_item")
@KeySequence("system_order_item_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class OrderItemDO extends TenantBaseDO {

    /**
     * 明细编号
     */
    @TableId
    private Long id;

    /**
     * 订单编号
     */
    private Long orderId;

    /**
     * 菜品编号
     */
    private Long dishId;

    /**
     * 菜品名称（下单时快照）
     */
    private String dishName;

    /**
     * 菜品单价（下单时快照）
     */
    private BigDecimal dishPrice;

    /**
     * 口味（与 Cart / Dish 中保持一致）
     */
    private Integer taste;

    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 小计金额
     */
    private BigDecimal subtotal;
}
