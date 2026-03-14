package com.ldoms.ldomsSystem.mapper;

import java.util.List;
import com.ldoms.ldomsSystem.domain.Customer;
import com.ldoms.ldomsSystem.domain.Contact;

/**
 * 客户信息Mapper接口
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
public interface CustomerMapper 
{
    /**
     * 查询客户信息
     * 
     * @param customerId 客户信息主键
     * @return 客户信息
     */
    public Customer selectCustomerByCustomerId(Long customerId);

    /**
     * 查询客户信息列表
     * 
     * @param customer 客户信息
     * @return 客户信息集合
     */
    public List<Customer> selectCustomerList(Customer customer);

    /**
     * 新增客户信息
     * 
     * @param customer 客户信息
     * @return 结果
     */
    public int insertCustomer(Customer customer);

    /**
     * 修改客户信息
     * 
     * @param customer 客户信息
     * @return 结果
     */
    public int updateCustomer(Customer customer);

    /**
     * 删除客户信息
     * 
     * @param customerId 客户信息主键
     * @return 结果
     */
    public int deleteCustomerByCustomerId(Long customerId);

    /**
     * 批量删除客户信息
     * 
     * @param customerIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCustomerByCustomerIds(Long[] customerIds);

    /**
     * 批量删除联系人信息
     * 
     * @param customerIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteContactByCustomerIds(Long[] customerIds);
    
    /**
     * 批量新增联系人信息
     * 
     * @param contactList 联系人信息列表
     * @return 结果
     */
    public int batchContact(List<Contact> contactList);
    

    /**
     * 通过客户信息主键删除联系人信息信息
     * 
     * @param customerId 客户信息ID
     * @return 结果
     */
    public int deleteContactByCustomerId(Long customerId);
}
