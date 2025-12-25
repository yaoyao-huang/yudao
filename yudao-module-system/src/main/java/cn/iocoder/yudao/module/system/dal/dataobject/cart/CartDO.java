package cn.iocoder.yudao.module.system.dal.dataobject.cart;

import cn.iocoder.yudao.framework.common.enums.TasteStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.system.dal.dataobject.user.AdminUserDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;

@TableName("system_cart")
@KeySequence("system_cart_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class CartDO extends TenantBaseDO {

    /**
     * 购物车 ID
     */
    @TableId
    private Long id;

    /**
     * 用户
     *
     * 关联 {@link AdminUserDO#getId()}
     */
    private Long user_id;

    /**
     * 菜品 ID
     */
    private Long dish_id;

    /**
     * 菜品名称（冗余字段，方便展示）
     */
    private String dishName;

    /**
     * 菜品单价（加入购物车时的价格）
     */
    private BigDecimal dishPrice;

    /**
     * 口味
     * 枚举 {@link TasteStatusEnum}
     */
    private Integer taste;


    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 小计金额 = dishPrice * quantity
     */
    private BigDecimal subtotal;
}
