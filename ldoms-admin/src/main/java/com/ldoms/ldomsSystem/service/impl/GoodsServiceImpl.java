package com.ldoms.ldomsSystem.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ldoms.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ldoms.ldomsSystem.domain.Ordergoodsdetail;
import com.ldoms.ldomsSystem.mapper.GoodsMapper;
import com.ldoms.ldomsSystem.domain.Goods;
import com.ldoms.ldomsSystem.service.IGoodsService;

/**
 * 货物基本信息Service业务层处理
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
@Service
public class GoodsServiceImpl implements IGoodsService 
{
    @Autowired
    private GoodsMapper goodsMapper;

    /**
     * 查询货物基本信息
     * 
     * @param goodsId 货物基本信息主键
     * @return 货物基本信息
     */
    @Override
    public Goods selectGoodsByGoodsId(Long goodsId)
    {
        return goodsMapper.selectGoodsByGoodsId(goodsId);
    }

    /**
     * 查询货物基本信息列表
     * 
     * @param goods 货物基本信息
     * @return 货物基本信息
     */
    @Override
    public List<Goods> selectGoodsList(Goods goods)
    {
        return goodsMapper.selectGoodsList(goods);
    }

    /**
     * 新增货物基本信息
     * 
     * @param goods 货物基本信息
     * @return 结果
     */
    @Transactional
    @Override
    public int insertGoods(Goods goods)
    {
        int rows = goodsMapper.insertGoods(goods);
        insertOrdergoodsdetail(goods);
        return rows;
    }

    /**
     * 修改货物基本信息
     * 
     * @param goods 货物基本信息
     * @return 结果
     */
    @Transactional
    @Override
    public int updateGoods(Goods goods)
    {
        goodsMapper.deleteOrdergoodsdetailByGoodsId(goods.getGoodsId());
        insertOrdergoodsdetail(goods);
        return goodsMapper.updateGoods(goods);
    }

    /**
     * 批量删除货物基本信息
     * 
     * @param goodsIds 需要删除的货物基本信息主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteGoodsByGoodsIds(Long[] goodsIds)
    {
        goodsMapper.deleteOrdergoodsdetailByGoodsIds(goodsIds);
        return goodsMapper.deleteGoodsByGoodsIds(goodsIds);
    }

    /**
     * 删除货物基本信息信息
     * 
     * @param goodsId 货物基本信息主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteGoodsByGoodsId(Long goodsId)
    {
        goodsMapper.deleteOrdergoodsdetailByGoodsId(goodsId);
        return goodsMapper.deleteGoodsByGoodsId(goodsId);
    }

    /**
     * 新增订单货物详情信息
     * 
     * @param goods 货物基本信息对象
     */
    public void insertOrdergoodsdetail(Goods goods)
    {
        List<Ordergoodsdetail> ordergoodsdetailList = goods.getOrdergoodsdetailList();
        Long goodsId = goods.getGoodsId();
        if (StringUtils.isNotNull(ordergoodsdetailList))
        {
            List<Ordergoodsdetail> list = new ArrayList<Ordergoodsdetail>();
            for (Ordergoodsdetail ordergoodsdetail : ordergoodsdetailList)
            {
                ordergoodsdetail.setGoodsId(goodsId);
                list.add(ordergoodsdetail);
            }
            if (list.size() > 0)
            {
                goodsMapper.batchOrdergoodsdetail(list);
            }
        }
    }
}
