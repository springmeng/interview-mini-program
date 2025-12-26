package com.example.demo.controller;

import java.util.List;

import com.example.demo.domain.Timus;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.example.demo.domain.ShijuanTimu;
import com.example.demo.service.IShijuanTimuService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 试卷与题目Controller
 *
 * @author heenlin
 * @date 2022-07-10
 */
@Controller
@RequestMapping("/demo/timu")
public class ShijuanTimuController extends BaseController
{
    private String prefix = "demo/timu";

    @Autowired
    private IShijuanTimuService shijuanTimuService;

    @RequiresPermissions("demo:timu:view")
    @GetMapping()
    public String timu()
    {
        return prefix + "/timu";
    }

    /**
     * 查询试卷与题目列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(ShijuanTimu shijuanTimu)
    {
        startPage();
        List<ShijuanTimu> list = shijuanTimuService.selectShijuanTimuList(shijuanTimu);
        return getDataTable(list);
    }

    /**
     * 导出试卷与题目列表
     */
    @RequiresPermissions("demo:timu:export")
    @Log(title = "试卷与题目", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(ShijuanTimu shijuanTimu)
    {
        List<ShijuanTimu> list = shijuanTimuService.selectShijuanTimuList(shijuanTimu);
        ExcelUtil<ShijuanTimu> util = new ExcelUtil<ShijuanTimu>(ShijuanTimu.class);
        return util.exportExcel(list, "试卷与题目数据");
    }

    /**
     * 新增试卷与题目
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存试卷与题目
     */
    @RequiresPermissions("demo:timu:add")
    @Log(title = "试卷与题目", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(ShijuanTimu shijuanTimu)
    {
        return toAjax(shijuanTimuService.insertShijuanTimu(shijuanTimu));
    }

    @PostMapping("/tmList")
    @ResponseBody
    public TableDataInfo selectSjTmList(Timus tms)
    {
        List<Timus> list = shijuanTimuService.selectSjTmList(tms);
        return getDataTable(list);
    }

    @PostMapping("/tmListNoPage")
    @ResponseBody
    public TableDataInfo tmListNoPage(Timus tms)
    {
        List<Timus> list = shijuanTimuService.selectSjTmList(tms);
        return getDataTable(list);
    }

    /**
     * 修改试卷与题目
     */
    @RequiresPermissions("demo:timu:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        ShijuanTimu shijuanTimu = shijuanTimuService.selectShijuanTimuById(id);
        mmap.put("shijuanTimu", shijuanTimu);
        return prefix + "/edit";
    }

    /**
     * 修改保存试卷与题目
     */
    @RequiresPermissions("demo:timu:edit")
    @Log(title = "试卷与题目", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(ShijuanTimu shijuanTimu)
    {
        return toAjax(shijuanTimuService.updateShijuanTimu(shijuanTimu));
    }

    /**
     * 删除试卷与题目
     */
    @RequiresPermissions("demo:timu:remove")
    @Log(title = "试卷与题目", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(shijuanTimuService.deleteShijuanTimuByIds(ids));
    }
}
