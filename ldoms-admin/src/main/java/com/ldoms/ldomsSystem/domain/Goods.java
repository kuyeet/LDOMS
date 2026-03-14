package com.ldoms.ldomsSystem.domain;

import java.math.BigDecimal;
import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ldoms.common.annotation.Excel;
import com.ldoms.common.core.domain.BaseEntity;

/**
 * 货物基本信息对象 goods
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
public class Goods extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 货物ID */
    private Long goodsId;

    /** 货物名称 */
    @Excel(name = "货物名称")
    private String goodsName;

    /** 货物所属类型 */
    @Excel(name = "货物所属类型")
    private String type;

    /** 包装方式 */
    @Excel(name = "包装方式")
    private String packaging;

    /** 计量单位 */
    @Excel(name = "计量单位")
    private String unit;

    /** 单位长度 */
    @Excel(name = "单位长度")
    private BigDecimal length;

    /** 单位宽度 */
    @Excel(name = "单位宽度")
    private BigDecimal width;

    /** 单位高度 */
    @Excel(name = "单位高度")
    private BigDecimal height;

    /** 单位重量 */
    @Excel(name = "单位重量")
    private BigDecimal weight;

    /** 保鲜温度 */
    @Excel(name = "保鲜温度")
    private BigDecimal temperature;

    /** 保质期 */
    @Excel(name = "保质期")
    private Long shelfLife;

    /** 订单货物详情信息 */
    private List<Ordergoodsdetail> ordergoodsdetailList;

    public void setGoodsId(Long goodsId) 
    {
        this.goodsId = goodsId;
    }

    public Long getGoodsId() 
    {
        return goodsId;
    }
    public void setGoodsName(String goodsName) 
    {
        this.goodsName = goodsName;
    }

    public String getGoodsName() 
    {
        return goodsName;
    }
    public void setType(String type) 
    {
        this.type = type;
    }

    public String getType() 
    {
        return type;
    }
    public void setPackaging(String packaging) 
    {
        this.packaging = packaging;
    }

    public String getPackaging() 
    {
        return packaging;
    }
    public void setUnit(String unit) 
    {
        this.unit = unit;
    }

    public String getUnit() 
    {
        return unit;
    }
    public void setLength(BigDecimal length) 
    {
        this.length = length;
    }

    public BigDecimal getLength() 
    {
        return length;
    }
    public void setWidth(BigDecimal width) 
    {
        this.width = width;
    }

    public BigDecimal getWidth() 
    {
        return width;
    }
    public void setHeight(BigDecimal height) 
    {
        this.height = height;
    }

    public BigDecimal getHeight() 
    {
        return height;
    }
    public void setWeight(BigDecimal weight) 
    {
        this.weight = weight;
    }

    public BigDecimal getWeight() 
    {
        return weight;
    }
    public void setTemperature(BigDecimal temperature) 
    {
        this.temperature = temperature;
    }

    public BigDecimal getTemperature() 
    {
        return temperature;
    }
    public void setShelfLife(Long shelfLife) 
    {
        this.shelfLife = shelfLife;
    }

    public Long getShelfLife() 
    {
        return shelfLife;
    }

    public List<Ordergoodsdetail> getOrdergoodsdetailList()
    {
        return ordergoodsdetailList;
    }

    public void setOrdergoodsdetailList(List<Ordergoodsdetail> ordergoodsdetailList)
    {
        this.ordergoodsdetailList = ordergoodsdetailList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("goodsId", getGoodsId())
            .append("goodsName", getGoodsName())
            .append("type", getType())
            .append("packaging", getPackaging())
            .append("unit", getUnit())
            .append("length", getLength())
            .append("width", getWidth())
            .append("height", getHeight())
            .append("weight", getWeight())
            .append("temperature", getTemperature())
            .append("shelfLife", getShelfLife())
            .append("ordergoodsdetailList", getOrdergoodsdetailList())
            .toString();
    }
}
