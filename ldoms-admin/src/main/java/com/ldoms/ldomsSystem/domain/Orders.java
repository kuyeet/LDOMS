package com.ldoms.ldomsSystem.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ldoms.common.annotation.Excel;
import com.ldoms.common.core.domain.BaseEntity;

/**
 * 订单信息对象 orders
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
public class Orders extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单ID */
    private Long ordersId;

    /** 客户ID */
    @Excel(name = "客户ID")
    private Long customerId;

    /** 下订单日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "下订单日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderDate;

    /** 发货人 */
    @Excel(name = "发货人")
    private String shipper;

    /** 发货人联系电话 */
    @Excel(name = "发货人联系电话")
    private String shipperPhone;

    /** 发货地址 */
    @Excel(name = "发货地址")
    private String shippingAddress;

    /** 发货所在省市区 */
    @Excel(name = "发货所在省市区")
    private String shippingPcd;

    /** 发货人电子邮箱 */
    @Excel(name = "发货人电子邮箱")
    private String shipperEmail;

    /** 收货人 */
    @Excel(name = "收货人")
    private String recipient;

    /** 收货人联系电话 */
    @Excel(name = "收货人联系电话")
    private String recipientPhone;

    /** 收货地址 */
    @Excel(name = "收货地址")
    private String deliveryAddress;

    /** 收货所在省市区 */
    @Excel(name = "收货所在省市区")
    private String deliveryPcd;

    /** 收货人电子邮箱 */
    @Excel(name = "收货人电子邮箱")
    private String recipientEmail;

    /** 审核意见 */
    @Excel(name = "审核意见")
    private String auditorComment;

    /** 审核状态 */
    @Excel(name = "审核状态")
    private String auditStatus;

    /** 备注 */
    @Excel(name = "备注")
    private String notes;

    public void setOrdersId(Long ordersId) 
    {
        this.ordersId = ordersId;
    }

    public Long getOrdersId() 
    {
        return ordersId;
    }
    public void setCustomerId(Long customerId) 
    {
        this.customerId = customerId;
    }

    public Long getCustomerId() 
    {
        return customerId;
    }
    public void setOrderDate(Date orderDate) 
    {
        this.orderDate = orderDate;
    }

    public Date getOrderDate() 
    {
        return orderDate;
    }
    public void setShipper(String shipper) 
    {
        this.shipper = shipper;
    }

    public String getShipper() 
    {
        return shipper;
    }
    public void setShipperPhone(String shipperPhone) 
    {
        this.shipperPhone = shipperPhone;
    }

    public String getShipperPhone() 
    {
        return shipperPhone;
    }
    public void setShippingAddress(String shippingAddress) 
    {
        this.shippingAddress = shippingAddress;
    }

    public String getShippingAddress() 
    {
        return shippingAddress;
    }
    public void setShippingPcd(String shippingPcd) 
    {
        this.shippingPcd = shippingPcd;
    }

    public String getShippingPcd() 
    {
        return shippingPcd;
    }
    public void setShipperEmail(String shipperEmail) 
    {
        this.shipperEmail = shipperEmail;
    }

    public String getShipperEmail() 
    {
        return shipperEmail;
    }
    public void setRecipient(String recipient) 
    {
        this.recipient = recipient;
    }

    public String getRecipient() 
    {
        return recipient;
    }
    public void setRecipientPhone(String recipientPhone) 
    {
        this.recipientPhone = recipientPhone;
    }

    public String getRecipientPhone() 
    {
        return recipientPhone;
    }
    public void setDeliveryAddress(String deliveryAddress) 
    {
        this.deliveryAddress = deliveryAddress;
    }

    public String getDeliveryAddress() 
    {
        return deliveryAddress;
    }
    public void setDeliveryPcd(String deliveryPcd) 
    {
        this.deliveryPcd = deliveryPcd;
    }

    public String getDeliveryPcd() 
    {
        return deliveryPcd;
    }
    public void setRecipientEmail(String recipientEmail) 
    {
        this.recipientEmail = recipientEmail;
    }

    public String getRecipientEmail() 
    {
        return recipientEmail;
    }
    public void setAuditorComment(String auditorComment) 
    {
        this.auditorComment = auditorComment;
    }

    public String getAuditorComment() 
    {
        return auditorComment;
    }
    public void setAuditStatus(String auditStatus) 
    {
        this.auditStatus = auditStatus;
    }

    public String getAuditStatus() 
    {
        return auditStatus;
    }
    public void setNotes(String notes) 
    {
        this.notes = notes;
    }

    public String getNotes() 
    {
        return notes;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ordersId", getOrdersId())
            .append("customerId", getCustomerId())
            .append("orderDate", getOrderDate())
            .append("shipper", getShipper())
            .append("shipperPhone", getShipperPhone())
            .append("shippingAddress", getShippingAddress())
            .append("shippingPcd", getShippingPcd())
            .append("shipperEmail", getShipperEmail())
            .append("recipient", getRecipient())
            .append("recipientPhone", getRecipientPhone())
            .append("deliveryAddress", getDeliveryAddress())
            .append("deliveryPcd", getDeliveryPcd())
            .append("recipientEmail", getRecipientEmail())
            .append("auditorComment", getAuditorComment())
            .append("auditStatus", getAuditStatus())
            .append("notes", getNotes())
            .toString();
    }
}
