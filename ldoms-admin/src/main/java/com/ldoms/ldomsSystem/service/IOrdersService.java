package com.ldoms.ldomsSystem.service;

import java.util.List;
import com.ldoms.ldomsSystem.domain.Orders;

/**
 * 订单信息Service接口
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
public interface IOrdersService 
{
    /**
     * 查询订单信息
     * 
     * @param ordersId 订单信息主键
     * @return 订单信息
     */
    public Orders selectOrdersByOrdersId(Long ordersId);

    /**
     * 查询订单信息列表
     * 
     * @param orders 订单信息
     * @return 订单信息集合
     */
    public List<Orders> selectOrdersList(Orders orders);

    /**
     * 新增订单信息
     * 
     * @param orders 订单信息
     * @return 结果
     */
    public int insertOrders(Orders orders);

    /**
     * 修改订单信息
     * 
     * @param orders 订单信息
     * @return 结果
     */
    public int updateOrders(Orders orders);

    /**
     * 批量删除订单信息
     * 
     * @param ordersIds 需要删除的订单信息主键集合
     * @return 结果
     */
    public int deleteOrdersByOrdersIds(Long[] ordersIds);

    /**
     * 删除订单信息信息
     * 
     * @param ordersId 订单信息主键
     * @return 结果
     */
    public int deleteOrdersByOrdersId(Long ordersId);
}
