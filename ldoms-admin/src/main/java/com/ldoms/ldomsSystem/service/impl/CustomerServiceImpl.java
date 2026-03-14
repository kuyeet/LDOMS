package com.ldoms.ldomsSystem.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ldoms.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ldoms.ldomsSystem.domain.Contact;
import com.ldoms.ldomsSystem.mapper.CustomerMapper;
import com.ldoms.ldomsSystem.domain.Customer;
import com.ldoms.ldomsSystem.service.ICustomerService;

/**
 * 客户信息Service业务层处理
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
@Service
public class CustomerServiceImpl implements ICustomerService 
{
    @Autowired
    private CustomerMapper customerMapper;

    /**
     * 查询客户信息
     * 
     * @param customerId 客户信息主键
     * @return 客户信息
     */
    @Override
    public Customer selectCustomerByCustomerId(Long customerId)
    {
        return customerMapper.selectCustomerByCustomerId(customerId);
    }

    /**
     * 查询客户信息列表
     * 
     * @param customer 客户信息
     * @return 客户信息
     */
    @Override
    public List<Customer> selectCustomerList(Customer customer)
    {
        return customerMapper.selectCustomerList(customer);
    }

    /**
     * 新增客户信息
     * 
     * @param customer 客户信息
     * @return 结果
     */
    @Transactional
    @Override
    public int insertCustomer(Customer customer)
    {
        int rows = customerMapper.insertCustomer(customer);
        insertContact(customer);
        return rows;
    }

    /**
     * 修改客户信息
     * 
     * @param customer 客户信息
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCustomer(Customer customer)
    {
        customerMapper.deleteContactByCustomerId(customer.getCustomerId());
        insertContact(customer);
        return customerMapper.updateCustomer(customer);
    }

    /**
     * 批量删除客户信息
     * 
     * @param customerIds 需要删除的客户信息主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerByCustomerIds(Long[] customerIds)
    {
        customerMapper.deleteContactByCustomerIds(customerIds);
        return customerMapper.deleteCustomerByCustomerIds(customerIds);
    }

    /**
     * 删除客户信息信息
     * 
     * @param customerId 客户信息主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerByCustomerId(Long customerId)
    {
        customerMapper.deleteContactByCustomerId(customerId);
        return customerMapper.deleteCustomerByCustomerId(customerId);
    }

    /**
     * 新增联系人信息信息
     * 
     * @param customer 客户信息对象
     */
    public void insertContact(Customer customer)
    {
        List<Contact> contactList = customer.getContactList();
        Long customerId = customer.getCustomerId();
        if (StringUtils.isNotNull(contactList))
        {
            List<Contact> list = new ArrayList<Contact>();
            for (Contact contact : contactList)
            {
                contact.setCustomerId(customerId);
                list.add(contact);
            }
            if (list.size() > 0)
            {
                customerMapper.batchContact(list);
            }
        }
    }
}
