package com.example.demo.controller;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import cn.hutool.core.exceptions.ExceptionUtil;
import com.ruoyi.common.core.domain.entity.SysDictData;
import com.ruoyi.system.service.ISysDictDataService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.example.demo.domain.Shijuan;
import com.example.demo.service.IShijuanService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;
import cn.hutool.poi.excel.ExcelWriter;
import javax.servlet.http.HttpServletResponse;

/**
 * 试卷Controller
 *
 * @author heenlin
 * @date 2022-07-25
 */
@Controller
@RequestMapping("/demo/shijuan")
public class ShijuanController extends BaseController
{
    private String prefix = "demo/shijuan";

    @Autowired
    private IShijuanService shijuanService;

    @Autowired
    private ISysDictDataService sysDictDataService;


    @RequiresPermissions("demo:shijuan:view")
    @GetMapping()
    public String shijuan()
    {
        return prefix + "/shijuan";
    }

    /**
     * 查询试卷列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Shijuan shijuan)
    {
        startPage();
        List<Shijuan> list = shijuanService.selectShijuanList(shijuan);
        return getDataTable(list);
    }

    /**
     * 导出试卷列表
     */
    @RequiresPermissions("demo:shijuan:export")
    @Log(title = "试卷", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(Shijuan shijuan)
    {
        List<Shijuan> list = shijuanService.selectShijuanList(shijuan);
        ExcelUtil<Shijuan> util = new ExcelUtil<Shijuan>(Shijuan.class);
        return util.exportExcel(list, "试卷数据");
    }

    /**
     * 新增试卷
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存试卷
     */
    @Log(title = "试卷", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(Shijuan shijuan)
    {
        return AjaxResult.success(shijuanService.insertShijuan(shijuan));
    }

    /**
     * 修改试卷
     */
    @RequiresPermissions("demo:shijuan:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        Shijuan shijuan = shijuanService.selectShijuanById(id);
        mmap.put("shijuan", shijuan);
        return prefix + "/edit";
    }

    /**
     * 修改保存试卷
     */
    @RequiresPermissions("demo:shijuan:edit")
    @Log(title = "试卷", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(Shijuan shijuan)
    {
        return toAjax(shijuanService.updateShijuan(shijuan));
    }

    /**
     * 删除试卷
     */
    @RequiresPermissions("demo:shijuan:remove")
    @Log(title = "试卷", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(shijuanService.deleteShijuanByIds(ids));
    }

    @PostMapping( "/sjParams")
    @ResponseBody
    public TableDataInfo sjParams(SysDictData dic)
    {
        List<SysDictData> sysDictData = sysDictDataService.selectDictDataList(dic);
        return getDataTable(sysDictData);
    }

    @PostMapping("/submitSj")
    @ResponseBody
    public AjaxResult submitSj(Shijuan shijuan)
    {
        return toAjax(shijuanService.submitSj(shijuan));
    }
}
