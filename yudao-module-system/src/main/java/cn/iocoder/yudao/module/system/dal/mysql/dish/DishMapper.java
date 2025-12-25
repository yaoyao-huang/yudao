package cn.iocoder.yudao.module.system.dal.mysql.dish;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.system.controller.admin.dish.vo.DishPageReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.dish.DishDO;
import org.apache.ibatis.annotations.Mapper;


/**
 * 菜品 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface DishMapper extends BaseMapperX<DishDO> {

    /**
     * 分页查询菜品
     *
     * @param reqVO 分页条件
     * @return 菜品分页结果
     */
    default PageResult<DishDO> selectPage(DishPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DishDO>()
                .likeIfPresent(DishDO::getName, reqVO.getName())
                .eqIfPresent(DishDO::getStatus, reqVO.getStatus())
                .geIfPresent(DishDO::getPrice, reqVO.getMinPrice())
                .leIfPresent(DishDO::getPrice, reqVO.getMaxPrice())
                .orderByDesc(DishDO::getCreateTime)
        );
    }


    /**
     * 根据名称查询菜品（用于校验重复）
     *
     * @param name 菜品名称
     * @return 菜品
     */
    default DishDO selectByName(String name) {
        return selectOne(DishDO::getName, name);
    }

}
