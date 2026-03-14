package com.ldoms.ldomsSystem.service;

import java.util.List;
import com.ldoms.ldomsSystem.domain.Goods;

/**
 * 货物基本信息Service接口
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
public interface IGoodsService 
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
     * 批量删除货物基本信息
     * 
     * @param goodsIds 需要删除的货物基本信息主键集合
     * @return 结果
     */
    public int deleteGoodsByGoodsIds(Long[] goodsIds);

    /**
     * 删除货物基本信息信息
     * 
     * @param goodsId 货物基本信息主键
     * @return 结果
     */
    public int deleteGoodsByGoodsId(Long goodsId);
}
