package com.example.demo.controller;

import com.example.demo.domain.BNotice;
import com.example.demo.service.IBNoticeService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * 面试题Controller
 *
 * @author heenlin
 * @date 2022-07-09
 */
@Controller
@RequestMapping("/demo/BNotice")
public class BNoticeController extends BaseController
{
    private String prefix = "demo/BNotice";

    @Autowired
    private IBNoticeService bNoticeService;

    @RequiresPermissions("demo:BNotice:view")
    @GetMapping()
    public String BNotice(ModelMap mmap)
    {
        return prefix + "/BNotice";
    }

    /**
     * 查询面试题列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(BNotice bNotice)
    {
        startPage();
        List<BNotice> list = bNoticeService.selectBNoticeList(bNotice);
        return getDataTable(list);
    }

    /**
     * 导出面试题列表
     */
    @RequiresPermissions("demo:BNotice:export")
    @Log(title = "面试题", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(BNotice bNotice)
    {
        List<BNotice> list = bNoticeService.selectBNoticeList(bNotice);
        ExcelUtil<BNotice> util = new ExcelUtil<BNotice>(BNotice.class);
        return util.exportExcel(list, "面试题数据");
    }

    /**
     * 新增面试题
     */
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        return prefix + "/add";
    }

    /**
     * 新增保存面试题
     */
    @RequiresPermissions("demo:BNotice:add")
    @Log(title = "面试题", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(BNotice bNotice)
    {
        bNotice.setCreateTime(new Date());
        return toAjax(bNoticeService.insertBNotice(bNotice));
    }

    /**
     * 修改面试题
     */
    @RequiresPermissions("demo:BNotice:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        BNotice bNotice = bNoticeService.selectBNoticeById(id);
        mmap.put("bNotice", bNotice);
        return prefix + "/edit";
    }

    /**
     * 修改保存面试题
     */
    @RequiresPermissions("demo:BNotice:edit")
    @Log(title = "面试题", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(BNotice bNotice)
    {
        return toAjax(bNoticeService.updateBNotice(bNotice));
    }

    /**
     * 删除面试题
     */
    @RequiresPermissions("demo:BNotice:remove")
    @Log(title = "面试题", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(bNoticeService.deleteBNoticeByIds(ids));
    }
}
