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
import com.ldoms.ldomsSystem.domain.Goods;
import com.ldoms.ldomsSystem.service.IGoodsService;
import com.ldoms.common.utils.poi.ExcelUtil;
import com.ldoms.common.core.page.TableDataInfo;

/**
 * 货物基本信息Controller
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
@RestController
@RequestMapping("/ldomsSystem/goods")
public class GoodsController extends BaseController
{
    @Autowired
    private IGoodsService goodsService;

    /**
     * 查询货物基本信息列表
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:goods:list')")
    @GetMapping("/list")
    public TableDataInfo list(Goods goods)
    {
        startPage();
        List<Goods> list = goodsService.selectGoodsList(goods);
        return getDataTable(list);
    }

    /**
     * 导出货物基本信息列表
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:goods:export')")
    @Log(title = "货物基本信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Goods goods)
    {
        List<Goods> list = goodsService.selectGoodsList(goods);
        ExcelUtil<Goods> util = new ExcelUtil<Goods>(Goods.class);
        util.exportExcel(response, list, "货物基本信息数据");
    }

    /**
     * 获取货物基本信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:goods:query')")
    @GetMapping(value = "/{goodsId}")
    public AjaxResult getInfo(@PathVariable("goodsId") Long goodsId)
    {
        return success(goodsService.selectGoodsByGoodsId(goodsId));
    }

    /**
     * 新增货物基本信息
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:goods:add')")
    @Log(title = "货物基本信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Goods goods)
    {
        return toAjax(goodsService.insertGoods(goods));
    }

    /**
     * 修改货物基本信息
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:goods:edit')")
    @Log(title = "货物基本信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Goods goods)
    {
        return toAjax(goodsService.updateGoods(goods));
    }

    /**
     * 删除货物基本信息
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:goods:remove')")
    @Log(title = "货物基本信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{goodsIds}")
    public AjaxResult remove(@PathVariable Long[] goodsIds)
    {
        return toAjax(goodsService.deleteGoodsByGoodsIds(goodsIds));
    }
}
