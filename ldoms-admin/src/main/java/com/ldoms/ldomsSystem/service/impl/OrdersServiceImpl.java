package com.ldoms.ldomsSystem.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ldoms.ldomsSystem.mapper.OrdersMapper;
import com.ldoms.ldomsSystem.domain.Orders;
import com.ldoms.ldomsSystem.service.IOrdersService;

/**
 * 订单信息Service业务层处理
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
@Service
public class OrdersServiceImpl implements IOrdersService 
{
    @Autowired
    private OrdersMapper ordersMapper;

    /**
     * 查询订单信息
     * 
     * @param ordersId 订单信息主键
     * @return 订单信息
     */
    @Override
    public Orders selectOrdersByOrdersId(Long ordersId)
    {
        return ordersMapper.selectOrdersByOrdersId(ordersId);
    }

    /**
     * 查询订单信息列表
     * 
     * @param orders 订单信息
     * @return 订单信息
     */
    @Override
    public List<Orders> selectOrdersList(Orders orders)
    {
        return ordersMapper.selectOrdersList(orders);
    }

    /**
     * 新增订单信息
     * 
     * @param orders 订单信息
     * @return 结果
     */
    @Override
    public int insertOrders(Orders orders)
    {
        return ordersMapper.insertOrders(orders);
    }

    /**
     * 修改订单信息
     * 
     * @param orders 订单信息
     * @return 结果
     */
    @Override
    public int updateOrders(Orders orders)
    {
        return ordersMapper.updateOrders(orders);
    }

    /**
     * 批量删除订单信息
     * 
     * @param ordersIds 需要删除的订单信息主键
     * @return 结果
     */
    @Override
    public int deleteOrdersByOrdersIds(Long[] ordersIds)
    {
        return ordersMapper.deleteOrdersByOrdersIds(ordersIds);
    }

    /**
     * 删除订单信息信息
     * 
     * @param ordersId 订单信息主键
     * @return 结果
     */
    @Override
    public int deleteOrdersByOrdersId(Long ordersId)
    {
        return ordersMapper.deleteOrdersByOrdersId(ordersId);
    }
}
