package cn.iocoder.yudao.module.system.service.dish;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.dish.vo.DishAddCartReqVO;
import cn.iocoder.yudao.module.system.controller.admin.dish.vo.DishPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.dish.vo.DishSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.dish.DishDO;
import cn.iocoder.yudao.module.system.dal.mysql.dish.DishMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

/**
 * 菜品 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class DishServiceImpl implements DishService {

    @Resource
    private DishMapper dishMapper;

    // ==================== CRUD ====================

    @Override
    public Long createDish(DishSaveReqVO createReqVO) {
        // 转换 DO
        DishDO dish = BeanUtils.toBean(createReqVO, DishDO.class);
        dishMapper.insert(dish);
        return dish.getId();
    }

    @Override
    public void updateDish(DishSaveReqVO updateReqVO) {
        // 校验存在
        validateDishExists(updateReqVO.getId());

        DishDO updateObj = BeanUtils.toBean(updateReqVO, DishDO.class);
        dishMapper.updateById(updateObj);
    }

    @Override
    public void deleteDish(Long id) {
        // 校验存在
        validateDishExists(id);

        dishMapper.deleteById(id);
    }

    // ==================== 查询 ====================

    @Override
    public DishDO getDish(Long id) {
        return dishMapper.selectById(id);
    }

    @Override
    public List<DishDO> getDishList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return dishMapper.selectByIds(ids);
    }

    @Override
    public PageResult<DishDO> getDishPage(DishPageReqVO pageReqVO) {
        return dishMapper.selectPage(pageReqVO);
    }

    // ==================== 业务：加入购物车 ====================

    @Override
    public void addDishToCart(DishAddCartReqVO reqVO) {
        // 1. 校验菜品是否存在
        DishDO dish = dishMapper.selectById(reqVO.getDishId());
        if (dish == null) {
            throw exception(DISH_NOT_FOUND);
        }

        // 2. 校验数量
        if (reqVO.getQuantity() == null || reqVO.getQuantity() <= 0) {
            throw exception(DISH_QUANTITY_ERROR);
        }

        // 3. 模拟加入购物车
        // 作业版本：这里只打印日志，不真的落库
        log.info("加入购物车成功：dishId={}, quantity={}",
                reqVO.getDishId(), reqVO.getQuantity());
    }

    // ==================== 校验方法 ====================

    private void validateDishExists(Long id) {
        if (id == null) {
            return;
        }
        DishDO dish = dishMapper.selectById(id);
        if (dish == null) {
            throw exception(DISH_NOT_FOUND);
        }
    }

}

