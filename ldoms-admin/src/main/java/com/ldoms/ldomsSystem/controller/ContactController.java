package com.ldoms.ldomsSystem.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ldoms.common.annotation.Log;
import com.ldoms.common.core.controller.BaseController;
import com.ldoms.common.core.domain.AjaxResult;
import com.ldoms.common.enums.BusinessType;
import com.ldoms.ldomsSystem.domain.Contact;
import com.ldoms.ldomsSystem.service.IContactService;
import com.ldoms.common.utils.poi.ExcelUtil;
import com.ldoms.common.core.page.TableDataInfo;

/**
 * 联系人信息Controller
 * 
 * @author kuyeet
 * @date 2024-06-11
 */
@RestController
@RequestMapping("/ldomsSystem/contact")
public class ContactController extends BaseController
{
    @Autowired
    private IContactService contactService;

    /**
     * 查询联系人信息列表
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:contact:list')")
    @GetMapping("/list")
    public TableDataInfo list(Contact contact)
    {
        startPage();
        List<Contact> list = contactService.selectContactList(contact);
        return getDataTable(list);
    }

    /**
     * 导出联系人信息列表
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:contact:export')")
    @Log(title = "联系人信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Contact contact)
    {
        List<Contact> list = contactService.selectContactList(contact);
        ExcelUtil<Contact> util = new ExcelUtil<Contact>(Contact.class);
        util.exportExcel(response, list, "联系人信息数据");
    }

    /**
     * 获取联系人信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:contact:query')")
    @GetMapping(value = "/{contactId}")
    public AjaxResult getInfo(@PathVariable("contactId") Long contactId)
    {
        return success(contactService.selectContactByContactId(contactId));
    }

    /**
     * 新增联系人信息
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:contact:add')")
    @Log(title = "联系人信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Contact contact)
    {
        return toAjax(contactService.insertContact(contact));
    }

    /**
     * 修改联系人信息
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:contact:edit')")
    @Log(title = "联系人信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Contact contact)
    {
        return toAjax(contactService.updateContact(contact));
    }

    /**
     * 删除联系人信息
     */
    @PreAuthorize("@ss.hasPermi('ldomsSystem:contact:remove')")
    @Log(title = "联系人信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{contactIds}")
    public AjaxResult remove(@PathVariable Long[] contactIds)
    {
        return toAjax(contactService.deleteContactByContactIds(contactIds));
    }
}
