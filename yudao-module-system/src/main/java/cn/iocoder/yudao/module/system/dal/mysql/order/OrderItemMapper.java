package cn.iocoder.yudao.module.system.dal.mysql.order;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.dal.dataobject.order.OrderItemDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OrderItemMapper extends BaseMapperX<OrderItemDO> {

    /**
     * 根据订单编号查询订单明细
     */
    default List<OrderItemDO> selectListByOrderId(Long orderId) {
        return selectList(new LambdaQueryWrapperX<OrderItemDO>()
                .eq(OrderItemDO::getOrderId, orderId)
                .orderByAsc(OrderItemDO::getId));
    }


    /**
     * 根据订单编号删除订单明细（极少用，预留）
     */
    default void deleteByOrderId(Long orderId) {
        delete(new LambdaQueryWrapperX<OrderItemDO>()
                .eq(OrderItemDO::getOrderId, orderId));
    }
}
