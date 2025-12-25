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
public enum TasteStatusEnum implements ArrayValuable<Integer> {

    NOTSPICY(0, "不辣"),
    MILDLYSPICE(1, "微辣"),
    SPICE(2, "辣");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(TasteStatusEnum::getStatus).toArray(Integer[]::new);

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

    public static boolean isNotspicy(Integer status) {
        return ObjUtil.equal(NOTSPICY.status, status);
    }

    public static boolean isMildlyspicy(Integer status) {
        return ObjUtil.equal(MILDLYSPICE.status, status);
    }

    public static boolean isSpice(Integer status) {
        return ObjUtil.equal(SPICE.status, status);
    }

}