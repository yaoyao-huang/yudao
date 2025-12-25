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
public enum DishStatusEnum implements ArrayValuable<Integer> {

    PUT(0, "上架"),
    TAKEDOWN(1, "下架");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(DishStatusEnum::getStatus).toArray(Integer[]::new);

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

    public static boolean isPut(Integer status) {
        return ObjUtil.equal(PUT.status, status);
    }

    public static boolean isTakeDown(Integer status) {
        return ObjUtil.equal(TAKEDOWN.status, status);
    }

}
