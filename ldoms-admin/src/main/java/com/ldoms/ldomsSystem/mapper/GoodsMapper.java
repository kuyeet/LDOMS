package com.ldoms.ldomsSystem.mapper;

import java.util.List;
import com.ldoms.ldomsSystem.domain.Goods;
import com.ldoms.ldomsSystem.domain.Ordergoodsdetail;

/**
 * 货物基本信息Mapper接口
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
public interface GoodsMapper 
{
    /**
     * 查询货物基本信息
     * 
     * @param goodsId 货物基本信息主键
     * @return 货物基本信息
     */
    public Goods selectGoodsByGoodsId(Long goodsId);

    /**
     * 查询货物基本信息列表
     * 
     * @param goods 货物基本信息
     * @return 货物基本信息集合
     */
    public List<Goods> selectGoodsList(Goods goods);

    /**
     * 新增货物基本信息
     * 
     * @param goods 货物基本信息
     * @return 结果
     */
    public int insertGoods(Goods goods);

    /**
     * 修改货物基本信息
     * 
     * @param goods 货物基本信息
     * @return 结果
     */
    public int updateGoods(Goods goods);

    /**
     * 删除货物基本信息
     * 
     * @param goodsId 货物基本信息主键
     * @return 结果
     */
    public int deleteGoodsByGoodsId(Long goodsId);

    /**
     * 批量删除货物基本信息
     * 
     * @param goodsIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGoodsByGoodsIds(Long[] goodsIds);

    /**
     * 批量删除订单货物详情
     * 
     * @param goodsIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOrdergoodsdetailByGoodsIds(Long[] goodsIds);
    
    /**
     * 批量新增订单货物详情
     * 
     * @param ordergoodsdetailList 订单货物详情列表
     * @return 结果
     */
    public int batchOrdergoodsdetail(List<Ordergoodsdetail> ordergoodsdetailList);
    

    /**
     * 通过货物基本信息主键删除订单货物详情信息
     * 
     * @param goodsId 货物基本信息ID
     * @return 结果
     */
    public int deleteOrdergoodsdetailByGoodsId(Long goodsId);
}
