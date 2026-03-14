package com.ldoms.ldomsSystem.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ldoms.common.annotation.Log;
import com.ldoms.common.core.controller.BaseController;
import com.ldoms.common.core.domain.AjaxResult;
import com.ldoms.common.enums.BusinessType;
import com.ldoms.ldomsSystem.domain.Orders;
import com.ldoms.ldomsSystem.service.IOrdersService;
import com.ldoms.common.utils.poi.ExcelUtil;
import com.ldoms.common.core.page.TableDataInfo;

/**
 * 订单信息Controller
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
@RestController
@RequestMapping("/ldomsSystem/orders")
public class OrdersController extends BaseController
{
    @Autowired
    private IOrdersService ordersService;

    /**
     * 查询订单信息列表
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:orders:list')")
    @GetMapping("/list")
    public TableDataInfo list(Orders orders)
    {
        startPage();
        List<Orders> list = ordersService.selectOrdersList(orders);
        return getDataTable(list);
    }

    /**
     * 导出订单信息列表
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:orders:export')")
    @Log(title = "订单信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Orders orders)
    {
        List<Orders> list = ordersService.selectOrdersList(orders);
        ExcelUtil<Orders> util = new ExcelUtil<Orders>(Orders.class);
        util.exportExcel(response, list, "订单信息数据");
    }

    /**
     * 获取订单信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:orders:query')")
    @GetMapping(value = "/{ordersId}")
    public AjaxResult getInfo(@PathVariable("ordersId") Long ordersId)
    {
        return success(ordersService.selectOrdersByOrdersId(ordersId));
    }

    /**
     * 新增订单信息
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:orders:add')")
    @Log(title = "订单信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Orders orders)
    {
        return toAjax(ordersService.insertOrders(orders));
    }

    /**
     * 修改订单信息
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:orders:edit')")
    @Log(title = "订单信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Orders orders)
    {
        return toAjax(ordersService.updateOrders(orders));
    }

    /**
     * 删除订单信息
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:orders:remove')")
    @Log(title = "订单信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ordersIds}")
    public AjaxResult remove(@PathVariable Long[] ordersIds)
    {
        return toAjax(ordersService.deleteOrdersByOrdersIds(ordersIds));
    }
}
