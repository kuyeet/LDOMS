package com.ldoms.ldomsSystem.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ldoms.common.annotation.Excel;
import com.ldoms.common.core.domain.BaseEntity;

/**
 * 联系人信息对象 contact
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
public class Contact extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 联系人ID */
    private Long contactId;

    /** 客户ID */
    private Long customerId;

    /** 联系人姓名 */
    @Excel(name = "联系人姓名")
    private String contactName;

    /** 联系人称谓 */
    @Excel(name = "联系人称谓")
    private String title;

    /** 联系人手机 */
    @Excel(name = "联系人手机")
    private String mobile;

    /** 联系人电话 */
    @Excel(name = "联系人电话")
    private String telephone;

    /** 联系人传真 */
    @Excel(name = "联系人传真")
    private String fax;

    /** 联系人邮箱 */
    @Excel(name = "联系人邮箱")
    private String contactEmail;

    public void setContactId(Long contactId) 
    {
        this.contactId = contactId;
    }

    public Long getContactId() 
    {
        return contactId;
    }
    public void setCustomerId(Long customerId) 
    {
        this.customerId = customerId;
    }

    public Long getCustomerId() 
    {
        return customerId;
    }
    public void setContactName(String contactName) 
    {
        this.contactName = contactName;
    }

    public String getContactName() 
    {
        return contactName;
    }
    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }
    public void setMobile(String mobile) 
    {
        this.mobile = mobile;
    }

    public String getMobile() 
    {
        return mobile;
    }
    public void setTelephone(String telephone) 
    {
        this.telephone = telephone;
    }

    public String getTelephone() 
    {
        return telephone;
    }
    public void setFax(String fax) 
    {
        this.fax = fax;
    }

    public String getFax() 
    {
        return fax;
    }
    public void setContactEmail(String contactEmail) 
    {
        this.contactEmail = contactEmail;
    }

    public String getContactEmail() 
    {
        return contactEmail;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("contactId", getContactId())
            .append("customerId", getCustomerId())
            .append("contactName", getContactName())
            .append("title", getTitle())
            .append("mobile", getMobile())
            .append("telephone", getTelephone())
            .append("fax", getFax())
            .append("contactEmail", getContactEmail())
            .toString();
    }
}
