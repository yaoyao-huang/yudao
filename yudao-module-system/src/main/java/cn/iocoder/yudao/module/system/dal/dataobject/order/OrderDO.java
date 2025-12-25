package cn.iocoder.yudao.module.system.dal.dataobject.order;

import cn.iocoder.yudao.framework.common.enums.OrderStatusEnum;
import cn.iocoder.yudao.framework.common.enums.PayTypeEnum;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.system.dal.dataobject.user.AdminUserDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("system_order")
@KeySequence("system_order_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class OrderDO extends TenantBaseDO {

    /**
     * 订单编号
     */
    @TableId
    private Long id;

    /**
     * 用户编号
     */
    private Long user_id;

    /**
     * 订单总金额
     */
    private BigDecimal totalPrice;

    /**
     * 订单状态
     * {@link OrderStatusEnum}
     */
    private Integer status;

    /**
     * 支付方式
     * {@link PayTypeEnum}
     */
    private Integer payType;

    /**
     * 支付时间
     */
    private LocalDateTime payTime;
    /** 备注（用户下单备注） */
    private String remark;
}
