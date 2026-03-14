package com.ldoms.ldomsSystem.service;

import java.util.List;
import com.ldoms.ldomsSystem.domain.Ordergoodsdetail;

/**
 * 订单货物详情Service接口
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
public interface IOrdergoodsdetailService 
{
    /**
     * 查询订单货物详情
     * 
     * @param ordergoodsId 订单货物详情主键
     * @return 订单货物详情
     */
    public Ordergoodsdetail selectOrdergoodsdetailByOrdergoodsId(Long ordergoodsId);

    /**
     * 查询订单货物详情列表
     * 
     * @param ordergoodsdetail 订单货物详情
     * @return 订单货物详情集合
     */
    public List<Ordergoodsdetail> selectOrdergoodsdetailList(Ordergoodsdetail ordergoodsdetail);

    /**
     * 新增订单货物详情
     * 
     * @param ordergoodsdetail 订单货物详情
     * @return 结果
     */
    public int insertOrdergoodsdetail(Ordergoodsdetail ordergoodsdetail);

    /**
     * 修改订单货物详情
     * 
     * @param ordergoodsdetail 订单货物详情
     * @return 结果
     */
    public int updateOrdergoodsdetail(Ordergoodsdetail ordergoodsdetail);

    /**
     * 批量删除订单货物详情
     * 
     * @param ordergoodsIds 需要删除的订单货物详情主键集合
     * @return 结果
     */
    public int deleteOrdergoodsdetailByOrdergoodsIds(Long[] ordergoodsIds);

    /**
     * 删除订单货物详情信息
     * 
     * @param ordergoodsId 订单货物详情主键
     * @return 结果
     */
    public int deleteOrdergoodsdetailByOrdergoodsId(Long ordergoodsId);
}
