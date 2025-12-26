package com.example.demo.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.example.demo.domain.BBanner;
import com.example.demo.service.IBBannerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 轮播图管理Controller
 * 
 * @author system
 * @date 2024-01-01
 */
@Controller
@RequestMapping("/demo/banner")
public class BBannerController extends BaseController
{
    private String prefix = "demo/banner";

    @Autowired
    private IBBannerService bBannerService;

    @RequiresPermissions("demo:banner:view")
    @GetMapping()
    public String banner()
    {
        return prefix + "/banner";
    }

    /**
     * 查询轮播图管理列表
     */
    @RequiresPermissions("demo:banner:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(BBanner bBanner)
    {
        startPage();
        List<BBanner> list = bBannerService.selectBBannerList(bBanner);
        return getDataTable(list);
    }

    /**
     * 获取小程序轮播图列表（启用状态）- 无需权限验证
     */
    @RequestMapping(value = "/miniapp/list", method = {RequestMethod.POST, RequestMethod.GET})
    @ResponseBody
    public AjaxResult miniappList()
    {
        try {
            List<BBanner> list = bBannerService.selectActiveBannerList();
            return AjaxResult.success(list);
        } catch (Exception e) {
            logger.error("获取小程序轮播图列表失败", e);
            return AjaxResult.error("获取轮播图列表失败");
        }
    }

    /**
     * 导出轮播图管理列表
     */
    @RequiresPermissions("demo:banner:export")
    @Log(title = "轮播图管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(BBanner bBanner)
    {
        List<BBanner> list = bBannerService.selectBBannerList(bBanner);
        ExcelUtil<BBanner> util = new ExcelUtil<BBanner>(BBanner.class);
        return util.exportExcel(list, "轮播图管理数据");
    }

    /**
     * 新增轮播图管理
     */
    @RequiresPermissions("demo:banner:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存轮播图管理
     */
    @RequiresPermissions("demo:banner:add")
    @Log(title = "轮播图管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(BBanner bBanner)
    {
        return toAjax(bBannerService.insertBBanner(bBanner));
    }

    /**
     * 修改轮播图管理
     */
    @RequiresPermissions("demo:banner:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        BBanner bBanner = bBannerService.selectBBannerById(id);
        mmap.put("bBanner", bBanner);
        return prefix + "/edit";
    }

    /**
     * 修改保存轮播图管理
     */
    @RequiresPermissions("demo:banner:edit")
    @Log(title = "轮播图管理", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(BBanner bBanner)
    {
        return toAjax(bBannerService.updateBBanner(bBanner));
    }

    /**
     * 删除轮播图管理
     */
    @RequiresPermissions("demo:banner:remove")
    @Log(title = "轮播图管理", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(bBannerService.deleteBBannerByIds(ids));
    }
}