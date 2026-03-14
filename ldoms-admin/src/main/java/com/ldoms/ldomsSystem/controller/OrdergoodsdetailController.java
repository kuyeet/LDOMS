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
import com.ldoms.ldomsSystem.domain.Ordergoodsdetail;
import com.ldoms.ldomsSystem.service.IOrdergoodsdetailService;
import com.ldoms.common.utils.poi.ExcelUtil;
import com.ldoms.common.core.page.TableDataInfo;

/**
 * 订单货物详情Controller
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
@RestController
@RequestMapping("/ldomsSystem/ordergoodsdetail")
public class OrdergoodsdetailController extends BaseController
{
    @Autowired
    private IOrdergoodsdetailService ordergoodsdetailService;

    /**
     * 查询订单货物详情列表
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:ordergoodsdetail:list')")
    @GetMapping("/list")
    public TableDataInfo list(Ordergoodsdetail ordergoodsdetail)
    {
        startPage();
        List<Ordergoodsdetail> list = ordergoodsdetailService.selectOrdergoodsdetailList(ordergoodsdetail);
        return getDataTable(list);
    }

    /**
     * 导出订单货物详情列表
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:ordergoodsdetail:export')")
    @Log(title = "订单货物详情", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Ordergoodsdetail ordergoodsdetail)
    {
        List<Ordergoodsdetail> list = ordergoodsdetailService.selectOrdergoodsdetailList(ordergoodsdetail);
        ExcelUtil<Ordergoodsdetail> util = new ExcelUtil<Ordergoodsdetail>(Ordergoodsdetail.class);
        util.exportExcel(response, list, "订单货物详情数据");
    }

    /**
     * 获取订单货物详情详细信息
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:ordergoodsdetail:query')")
    @GetMapping(value = "/{ordergoodsId}")
    public AjaxResult getInfo(@PathVariable("ordergoodsId") Long ordergoodsId)
    {
        return success(ordergoodsdetailService.selectOrdergoodsdetailByOrdergoodsId(ordergoodsId));
    }

    /**
     * 新增订单货物详情
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:ordergoodsdetail:add')")
    @Log(title = "订单货物详情", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Ordergoodsdetail ordergoodsdetail)
    {
        return toAjax(ordergoodsdetailService.insertOrdergoodsdetail(ordergoodsdetail));
    }

    /**
     * 修改订单货物详情
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:ordergoodsdetail:edit')")
    @Log(title = "订单货物详情", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Ordergoodsdetail ordergoodsdetail)
    {
        return toAjax(ordergoodsdetailService.updateOrdergoodsdetail(ordergoodsdetail));
    }

    /**
     * 删除订单货物详情
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:ordergoodsdetail:remove')")
    @Log(title = "订单货物详情", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ordergoodsIds}")
    public AjaxResult remove(@PathVariable Long[] ordergoodsIds)
    {
        return toAjax(ordergoodsdetailService.deleteOrdergoodsdetailByOrdergoodsIds(ordergoodsIds));
    }
}
