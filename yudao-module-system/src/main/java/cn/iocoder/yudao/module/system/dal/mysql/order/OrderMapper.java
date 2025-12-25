package cn.iocoder.yudao.module.system.dal.mysql.order;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.dal.dataobject.order.OrderDO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;
@Mapper
public interface OrderMapper extends BaseMapperX<OrderDO> {

    /**
     * 查询用户的订单列表（按创建时间倒序）
     */
    default List<OrderDO> selectListByUserId(Long userId) {
        return selectList(new LambdaQueryWrapperX<OrderDO>()
                .eq(OrderDO::getUser_id, userId)
                .orderByDesc(OrderDO::getCreateTime));
    }

    /**
     * 查询用户的某个订单
     */
    default OrderDO selectByIdAndUserId(Long id, Long userId) {
        return selectOne(new LambdaQueryWrapperX<OrderDO>()
                .eq(OrderDO::getId, id)
                .eq(OrderDO::getUser_id, userId));
    }

    /**
     * 更新订单状态
     */
    default int updateStatus(Long id, Integer status) {
        return update(null, new LambdaUpdateWrapper<OrderDO>()
                .eq(OrderDO::getId, id)
                .set(OrderDO::getStatus, status));
    }

    /**
     * 更新支付信息（模拟支付成功）
     */
    default int updatePayInfo(Long id, Integer status, Integer payType) {
        return update(null, new LambdaUpdateWrapper<OrderDO>()
                .eq(OrderDO::getId, id)
                .set(OrderDO::getStatus, status)
                .set(OrderDO::getPayType, payType)
                .set(OrderDO::getPayTime, LocalDateTime.now()));
    }

}
