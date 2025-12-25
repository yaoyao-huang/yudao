package cn.iocoder.yudao.framework.common.enums;

import cn.hutool.core.util.ObjUtil;
import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 通用状态枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum OrderStatusEnum implements ArrayValuable<Integer> {

    UNPAID(0, "未支付"),
    PAID(1, "已支付"),
    CANCELLED(2, "已取消"),
    FINISHED(3, "已完成");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(OrderStatusEnum::getStatus).toArray(Integer[]::new);

    /**
     * 状态值
     */
    private final Integer status;
    /**
     * 状态名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static boolean isUnpaid(Integer status) {
        return ObjUtil.equal(UNPAID.status, status);
    }

    public static boolean isPaid(Integer status) {
        return ObjUtil.equal(PAID.status, status);
    }

    public static boolean isCancelled(Integer status) {
        return ObjUtil.equal(CANCELLED.status, status);
    }
    public static boolean isFinished(Integer status) {
        return ObjUtil.equal(FINISHED.status, status);
    }


}