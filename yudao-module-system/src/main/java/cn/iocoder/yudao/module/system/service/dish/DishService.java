package cn.iocoder.yudao.module.system.service.dish;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.module.system.controller.admin.dish.vo.DishAddCartReqVO;
import cn.iocoder.yudao.module.system.controller.admin.dish.vo.DishPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.dish.vo.DishSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.dish.DishDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 菜品 Service 接口
 *
 * @author 芋道源码
 */
public interface DishService {

    /**
     * 创建菜品
     *
     * @param createReqVO 菜品信息
     * @return 菜品编号
     */
    Long createDish(DishSaveReqVO createReqVO);

    /**
     * 更新菜品
     *
     * @param updateReqVO 菜品信息
     */
    void updateDish(DishSaveReqVO updateReqVO);

    /**
     * 删除菜品
     *
     * @param id 菜品编号
     */
    void deleteDish(Long id);

    /**
     * 获得菜品信息
     *
     * @param id 菜品编号
     * @return 菜品信息
     */
    DishDO getDish(Long id);

    /**
     * 获得菜品信息数组
     *
     * @param ids 菜品编号数组
     * @return 菜品信息数组
     */
    List<DishDO> getDishList(Collection<Long> ids);

    /**
     * 分页查询菜品
     *
     * @param pageReqVO 分页查询条件
     * @return 菜品分页结果
     */
    PageResult<DishDO> getDishPage(DishPageReqVO pageReqVO);

    /**
     * 获得指定编号的菜品 Map
     *
     * @param ids 菜品编号数组
     * @return 菜品 Map
     */
    default Map<Long, DishDO> getDishMap(Collection<Long> ids) {
        List<DishDO> list = getDishList(ids);
        return CollectionUtils.convertMap(list, DishDO::getId);
    }

    /**
     * 加入购物车
     *
     * @param reqVO 加入购物车请求
     */
    void addDishToCart(DishAddCartReqVO reqVO);

}
