package com.ldoms.ldomsSystem.domain;

import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ldoms.common.annotation.Excel;
import com.ldoms.common.core.domain.BaseEntity;

/**
 * 客户信息对象 customer
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
public class Customer extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 客户ID */
    private Long customerId;

    /** 客户中文名称 */
    @Excel(name = "客户中文名称")
    private String customerCnName;

    /** 客户英文名称 */
    @Excel(name = "客户英文名称")
    private String customerEnName;

    /** 客户简称 */
    @Excel(name = "客户简称")
    private String nameAbbr;

    /** 客户所在省 */
    @Excel(name = "客户所在省")
    private String province;

    /** 客户所在市 */
    @Excel(name = "客户所在市")
    private String city;

    /** 客户所在区 */
    @Excel(name = "客户所在区")
    private String district;

    /** 负责人 */
    @Excel(name = "负责人")
    private String personinCharge;

    /** 负责人联系电话 */
    @Excel(name = "负责人联系电话")
    private String contactNumber;

    /** 客户地址 */
    @Excel(name = "客户地址")
    private String customerAddress;

    /** 电子邮箱 */
    @Excel(name = "电子邮箱")
    private String customerEmail;

    /** 邮政编码 */
    @Excel(name = "邮政编码")
    private String postalcode;

    /** 开户银行 */
    @Excel(name = "开户银行")
    private String bankofdeposit;

    /** 银行账号 */
    @Excel(name = "银行账号")
    private String bankAccount;

    /** 联系人信息信息 */
    private List<Contact> contactList;

    public void setCustomerId(Long customerId) 
    {
        this.customerId = customerId;
    }

    public Long getCustomerId() 
    {
        return customerId;
    }
    public void setCustomerCnName(String customerCnName) 
    {
        this.customerCnName = customerCnName;
    }

    public String getCustomerCnName() 
    {
        return customerCnName;
    }
    public void setCustomerEnName(String customerEnName) 
    {
        this.customerEnName = customerEnName;
    }

    public String getCustomerEnName() 
    {
        return customerEnName;
    }
    public void setNameAbbr(String nameAbbr) 
    {
        this.nameAbbr = nameAbbr;
    }

    public String getNameAbbr() 
    {
        return nameAbbr;
    }
    public void setProvince(String province) 
    {
        this.province = province;
    }

    public String getProvince() 
    {
        return province;
    }
    public void setCity(String city) 
    {
        this.city = city;
    }

    public String getCity() 
    {
        return city;
    }
    public void setDistrict(String district) 
    {
        this.district = district;
    }

    public String getDistrict() 
    {
        return district;
    }
    public void setPersoninCharge(String personinCharge) 
    {
        this.personinCharge = personinCharge;
    }

    public String getPersoninCharge() 
    {
        return personinCharge;
    }
    public void setContactNumber(String contactNumber) 
    {
        this.contactNumber = contactNumber;
    }

    public String getContactNumber() 
    {
        return contactNumber;
    }
    public void setCustomerAddress(String customerAddress) 
    {
        this.customerAddress = customerAddress;
    }

    public String getCustomerAddress() 
    {
        return customerAddress;
    }
    public void setCustomerEmail(String customerEmail) 
    {
        this.customerEmail = customerEmail;
    }

    public String getCustomerEmail() 
    {
        return customerEmail;
    }
    public void setPostalcode(String postalcode) 
    {
        this.postalcode = postalcode;
    }

    public String getPostalcode() 
    {
        return postalcode;
    }
    public void setBankofdeposit(String bankofdeposit) 
    {
        this.bankofdeposit = bankofdeposit;
    }

    public String getBankofdeposit() 
    {
        return bankofdeposit;
    }
    public void setBankAccount(String bankAccount) 
    {
        this.bankAccount = bankAccount;
    }

    public String getBankAccount() 
    {
        return bankAccount;
    }

    public List<Contact> getContactList()
    {
        return contactList;
    }

    public void setContactList(List<Contact> contactList)
    {
        this.contactList = contactList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("customerId", getCustomerId())
            .append("customerCnName", getCustomerCnName())
            .append("customerEnName", getCustomerEnName())
            .append("nameAbbr", getNameAbbr())
            .append("province", getProvince())
            .append("city", getCity())
            .append("district", getDistrict())
            .append("personinCharge", getPersoninCharge())
            .append("contactNumber", getContactNumber())
            .append("customerAddress", getCustomerAddress())
            .append("customerEmail", getCustomerEmail())
            .append("postalcode", getPostalcode())
            .append("bankofdeposit", getBankofdeposit())
            .append("bankAccount", getBankAccount())
            .append("contactList", getContactList())
            .toString();
    }
}
