package cn.iocoder.yudao.module.system.controller.admin.cart;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.system.controller.admin.cart.vo.CartAddReqVO;
import cn.iocoder.yudao.module.system.controller.admin.cart.vo.CartRespVO;
import cn.iocoder.yudao.module.system.controller.admin.cart.vo.CartUpdateQuantityReqVO;
import cn.iocoder.yudao.module.system.service.cart.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 购物车")
@RestController
@RequestMapping("/system/cart")
@Validated
public class CartController {

    @Resource
    private CartService cartService;

    // ==================== 添加 ====================

    @PostMapping("/add")
    @Operation(summary = "添加菜品到购物车")
    @PreAuthorize("@ss.hasPermission('system:cart:add')")
    public CommonResult<Boolean> addCart(@Valid @RequestBody CartAddReqVO reqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        cartService.addCart(userId, reqVO);
        return success(true);
    }

    // ==================== 修改 ====================

    @PutMapping("/update-quantity")
    @Operation(summary = "修改购物车菜品数量")
    @PreAuthorize("@ss.hasPermission('system:cart:update')")
    public CommonResult<Boolean> updateQuantity(@Valid @RequestBody CartUpdateQuantityReqVO reqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        cartService.updateQuantity(userId, reqVO);
        return success(true);
    }

    // ==================== 删除 ====================

    @DeleteMapping("/delete")
    @Operation(summary = "删除购物车中的菜品")
    @Parameter(name = "id", description = "购物车项 ID", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:cart:delete')")
    public CommonResult<Boolean> deleteCartItem(@RequestParam("id") Long id) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        cartService.deleteItem(userId, id);
        return success(true);
    }

    @DeleteMapping("/clear")
    @Operation(summary = "清空购物车")
    @PreAuthorize("@ss.hasPermission('system:cart:clear')")
    public CommonResult<Boolean> clearCart() {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        cartService.clearCart(userId);
        return success(true);
    }

    // ==================== 查询 ====================

    @GetMapping("/get")
    @Operation(summary = "查看购物车")
    @PreAuthorize("@ss.hasPermission('system:cart:query')")
    public CommonResult<CartRespVO> getCart() {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        return success(cartService.getCart(userId));
    }

}
