package cn.iocoder.yudao.module.system.controller.admin.dish;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.dish.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.dish.DishDO;
import cn.iocoder.yudao.module.system.service.dish.DishService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

        import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 菜品管理")
@RestController
@RequestMapping("/system/dish")
@Validated
public class DishController {

    @Resource
    private DishService dishService;

    // ==================== 后台管理接口 ====================

    @PostMapping("/create")
    @Operation(summary = "创建菜品")
    @PreAuthorize("@ss.hasPermission('system:dish:create')")
    public CommonResult<Long> createDish(@Valid @RequestBody DishSaveReqVO createReqVO) {
        Long dishId = dishService.createDish(createReqVO);
        return success(dishId);
    }

    @PutMapping("/update")
    @Operation(summary = "更新菜品")
    @PreAuthorize("@ss.hasPermission('system:dish:update')")
    public CommonResult<Boolean> updateDish(@Valid @RequestBody DishSaveReqVO updateReqVO) {
        dishService.updateDish(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除菜品")
    @Parameter(name = "id", description = "菜品编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:dish:delete')")
    public CommonResult<Boolean> deleteDish(@RequestParam("id") Long id) {
        dishService.deleteDish(id);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询菜品")
    @PreAuthorize("@ss.hasPermission('system:dish:query')")
    public CommonResult<PageResult<DishRespVO>> getDishPage(@Valid DishPageReqVO pageReqVO) {
        PageResult<DishDO> pageResult = dishService.getDishPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DishRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获取菜品详情（后台）")
    @Parameter(name = "id", description = "菜品编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:dish:query')")
    public CommonResult<DishRespVO> getDish(@RequestParam("id") Long id) {
        DishDO dish = dishService.getDish(id);
        return success(BeanUtils.toBean(dish, DishRespVO.class));
    }

    // ==================== 前台用户接口 ====================

    @GetMapping("/app/get")
    @Operation(summary = "查看菜品详情（前台）")
    public CommonResult<DishDetailRespVO> getDishDetail(@RequestParam("id") Long id) {
        DishDO dish = dishService.getDish(id);
        DishDetailRespVO respVO = BeanUtils.toBean(dish, DishDetailRespVO.class);
        respVO.setQuantity(1); // 默认购买数量
        return success(respVO);
    }

    @PostMapping("/app/add-cart")
    @Operation(summary = "加入购物车")
    public CommonResult<Boolean> addDishToCart(@Valid @RequestBody DishAddCartReqVO reqVO) {
        dishService.addDishToCart(reqVO);
        return success(true);
    }
}
