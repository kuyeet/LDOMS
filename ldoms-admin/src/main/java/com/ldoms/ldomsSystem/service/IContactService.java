package com.ldoms.ldomsSystem.service;

import java.util.List;
import com.ldoms.ldomsSystem.domain.Contact;

/**
 * 联系人信息Service接口
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
public interface IContactService 
{
    /**
     * 查询联系人信息
     * 
     * @param contactId 联系人信息主键
     * @return 联系人信息
     */
    public Contact selectContactByContactId(Long contactId);

    /**
     * 查询联系人信息列表
     * 
     * @param contact 联系人信息
     * @return 联系人信息集合
     */
    public List<Contact> selectContactList(Contact contact);

    /**
     * 新增联系人信息
     * 
     * @param contact 联系人信息
     * @return 结果
     */
    public int insertContact(Contact contact);

    /**
     * 修改联系人信息
     * 
     * @param contact 联系人信息
     * @return 结果
     */
    public int updateContact(Contact contact);

    /**
     * 批量删除联系人信息
     * 
     * @param contactIds 需要删除的联系人信息主键集合
     * @return 结果
     */
    public int deleteContactByContactIds(Long[] contactIds);

    /**
     * 删除联系人信息信息
     * 
     * @param contactId 联系人信息主键
     * @return 结果
     */
    public int deleteContactByContactId(Long contactId);
}
