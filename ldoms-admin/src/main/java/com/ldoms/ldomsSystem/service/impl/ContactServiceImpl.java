package com.ldoms.ldomsSystem.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ldoms.ldomsSystem.mapper.ContactMapper;
import com.ldoms.ldomsSystem.domain.Contact;
import com.ldoms.ldomsSystem.service.IContactService;

/**
 * 联系人信息Service业务层处理
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
@Service
public class ContactServiceImpl implements IContactService 
{
    @Autowired
    private ContactMapper contactMapper;

    /**
     * 查询联系人信息
     * 
     * @param contactId 联系人信息主键
     * @return 联系人信息
     */
    @Override
    public Contact selectContactByContactId(Long contactId)
    {
        return contactMapper.selectContactByContactId(contactId);
    }

    /**
     * 查询联系人信息列表
     * 
     * @param contact 联系人信息
     * @return 联系人信息
     */
    @Override
    public List<Contact> selectContactList(Contact contact)
    {
        return contactMapper.selectContactList(contact);
    }

    /**
     * 新增联系人信息
     * 
     * @param contact 联系人信息
     * @return 结果
     */
    @Override
    public int insertContact(Contact contact)
    {
        return contactMapper.insertContact(contact);
    }

    /**
     * 修改联系人信息
     * 
     * @param contact 联系人信息
     * @return 结果
     */
    @Override
    public int updateContact(Contact contact)
    {
        return contactMapper.updateContact(contact);
    }

    /**
     * 批量删除联系人信息
     * 
     * @param contactIds 需要删除的联系人信息主键
     * @return 结果
     */
    @Override
    public int deleteContactByContactIds(Long[] contactIds)
    {
        return contactMapper.deleteContactByContactIds(contactIds);
    }

    /**
     * 删除联系人信息信息
     * 
     * @param contactId 联系人信息主键
     * @return 结果
     */
    @Override
    public int deleteContactByContactId(Long contactId)
    {
        return contactMapper.deleteContactByContactId(contactId);
    }
}
