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
public enum PayTypeEnum implements ArrayValuable<Integer> {

    WECHAT(0, "微信支付"),
    ALIPAY(1, "支付宝支付");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(PayTypeEnum::getStatus).toArray(Integer[]::new);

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

    public static boolean isWechat(Integer status) {
        return ObjUtil.equal(WECHAT.status, status);
    }

    public static boolean isAlipay(Integer status) {
        return ObjUtil.equal(ALIPAY.status, status);
    }

}