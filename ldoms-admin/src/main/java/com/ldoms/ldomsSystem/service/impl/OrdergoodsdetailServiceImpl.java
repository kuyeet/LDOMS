package com.ldoms.ldomsSystem.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ldoms.ldomsSystem.mapper.OrdergoodsdetailMapper;
import com.ldoms.ldomsSystem.domain.Ordergoodsdetail;
import com.ldoms.ldomsSystem.service.IOrdergoodsdetailService;

/**
 * 订单货物详情Service业务层处理
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
@Service
public class OrdergoodsdetailServiceImpl implements IOrdergoodsdetailService 
{
    @Autowired
    private OrdergoodsdetailMapper ordergoodsdetailMapper;

    /**
     * 查询订单货物详情
     * 
     * @param ordergoodsId 订单货物详情主键
     * @return 订单货物详情
     */
    @Override
    public Ordergoodsdetail selectOrdergoodsdetailByOrdergoodsId(Long ordergoodsId)
    {
        return ordergoodsdetailMapper.selectOrdergoodsdetailByOrdergoodsId(ordergoodsId);
    }

    /**
     * 查询订单货物详情列表
     * 
     * @param ordergoodsdetail 订单货物详情
     * @return 订单货物详情
     */
    @Override
    public List<Ordergoodsdetail> selectOrdergoodsdetailList(Ordergoodsdetail ordergoodsdetail)
    {
        return ordergoodsdetailMapper.selectOrdergoodsdetailList(ordergoodsdetail);
    }

    /**
     * 新增订单货物详情
     * 
     * @param ordergoodsdetail 订单货物详情
     * @return 结果
     */
    @Override
    public int insertOrdergoodsdetail(Ordergoodsdetail ordergoodsdetail)
    {
        return ordergoodsdetailMapper.insertOrdergoodsdetail(ordergoodsdetail);
    }

    /**
     * 修改订单货物详情
     * 
     * @param ordergoodsdetail 订单货物详情
     * @return 结果
     */
    @Override
    public int updateOrdergoodsdetail(Ordergoodsdetail ordergoodsdetail)
    {
        return ordergoodsdetailMapper.updateOrdergoodsdetail(ordergoodsdetail);
    }

    /**
     * 批量删除订单货物详情
     * 
     * @param ordergoodsIds 需要删除的订单货物详情主键
     * @return 结果
     */
    @Override
    public int deleteOrdergoodsdetailByOrdergoodsIds(Long[] ordergoodsIds)
    {
        return ordergoodsdetailMapper.deleteOrdergoodsdetailByOrdergoodsIds(ordergoodsIds);
    }

    /**
     * 删除订单货物详情信息
     * 
     * @param ordergoodsId 订单货物详情主键
     * @return 结果
     */
    @Override
    public int deleteOrdergoodsdetailByOrdergoodsId(Long ordergoodsId)
    {
        return ordergoodsdetailMapper.deleteOrdergoodsdetailByOrdergoodsId(ordergoodsId);
    }
}
