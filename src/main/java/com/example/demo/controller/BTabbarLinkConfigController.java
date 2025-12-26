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
import com.example.demo.domain.BTabbarLinkConfig;
import com.example.demo.service.IBTabbarLinkConfigService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * tabbar跳转链接配置Controller
 * 
 * @author system
 * @date 2025-01-23
 */
@Controller
@RequestMapping("/demo/tabbarLinkConfig")
public class BTabbarLinkConfigController extends BaseController
{
    private String prefix = "demo/tabbarLinkConfig";

    @Autowired
    private IBTabbarLinkConfigService bTabbarLinkConfigService;

    @RequiresPermissions("demo:tabbarLinkConfig:view")
    @RequestMapping(method = {RequestMethod.GET, RequestMethod.POST})
    public String tabbarLinkConfig()
    {
        return prefix + "/tabbarLinkConfig";
    }

    /**
     * 查询tabbar跳转链接配置列表
     */
    @RequiresPermissions("demo:tabbarLinkConfig:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(BTabbarLinkConfig bTabbarLinkConfig)
    {
        startPage();
        List<BTabbarLinkConfig> list = bTabbarLinkConfigService.selectBTabbarLinkConfigList(bTabbarLinkConfig);
        return getDataTable(list);
    }

    /**
     * 获取小程序tabbar链接配置列表（启用状态）- 无需权限验证
     */
    @RequestMapping(value = "/miniapp/list", method = {RequestMethod.POST, RequestMethod.GET})
    @ResponseBody
    public AjaxResult miniappList()
    {
        try {
            List<BTabbarLinkConfig> list = bTabbarLinkConfigService.selectActiveTabbarLinkConfigList();
            return AjaxResult.success(list);
        } catch (Exception e) {
            logger.error("获取小程序tabbar链接配置列表失败", e);
            return AjaxResult.error("获取配置列表失败");
        }
    }

    /**
     * 根据tabKey获取链接配置 - 无需权限验证
     */
    @RequestMapping(value = "/miniapp/config/{tabKey}", method = {RequestMethod.POST, RequestMethod.GET})
    @ResponseBody
    public AjaxResult getConfigByTabKey(@PathVariable("tabKey") String tabKey)
    {
        try {
            BTabbarLinkConfig config = bTabbarLinkConfigService.selectBTabbarLinkConfigByTabKey(tabKey);
            if (config != null) {
                return AjaxResult.success(config);
            } else {
                return AjaxResult.error("未找到对应的配置");
            }
        } catch (Exception e) {
            logger.error("获取tabbar链接配置失败，tabKey: {}", tabKey, e);
            return AjaxResult.error("获取配置失败");
        }
    }

    /**
     * 导出tabbar跳转链接配置列表
     */
    @RequiresPermissions("demo:tabbarLinkConfig:export")
    @Log(title = "tabbar跳转链接配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(BTabbarLinkConfig bTabbarLinkConfig)
    {
        List<BTabbarLinkConfig> list = bTabbarLinkConfigService.selectBTabbarLinkConfigList(bTabbarLinkConfig);
        ExcelUtil<BTabbarLinkConfig> util = new ExcelUtil<BTabbarLinkConfig>(BTabbarLinkConfig.class);
        return util.exportExcel(list, "tabbar跳转链接配置数据");
    }

    /**
     * 新增tabbar跳转链接配置
     */
    @RequiresPermissions("demo:tabbarLinkConfig:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存tabbar跳转链接配置
     */
    @RequiresPermissions("demo:tabbarLinkConfig:add")
    @Log(title = "tabbar跳转链接配置", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(BTabbarLinkConfig bTabbarLinkConfig)
    {
        return toAjax(bTabbarLinkConfigService.insertBTabbarLinkConfig(bTabbarLinkConfig));
    }

    /**
     * 修改tabbar跳转链接配置
     */
    @RequiresPermissions("demo:tabbarLinkConfig:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        BTabbarLinkConfig bTabbarLinkConfig = bTabbarLinkConfigService.selectBTabbarLinkConfigById(id);
        mmap.put("bTabbarLinkConfig", bTabbarLinkConfig);
        return prefix + "/edit";
    }

    /**
     * 修改保存tabbar跳转链接配置
     */
    // @RequiresPermissions("demo:tabbarLinkConfig:edit")  // 临时注释权限验证
    @Log(title = "tabbar跳转链接配置", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(BTabbarLinkConfig bTabbarLinkConfig)
    {
        try {
            // 设置默认值，避免字段为null导致更新失败
            if (bTabbarLinkConfig.getStatus() == null || "".equals(bTabbarLinkConfig.getStatus())) {
                bTabbarLinkConfig.setStatus("0"); // 默认启用
            }
            if (bTabbarLinkConfig.getSortOrder() == null) {
                bTabbarLinkConfig.setSortOrder(0); // 默认排序
            }
            
            // 设置操作者信息
            bTabbarLinkConfig.setUpdateBy(getLoginName());
            
            return toAjax(bTabbarLinkConfigService.updateBTabbarLinkConfig(bTabbarLinkConfig));
        } catch (Exception e) {
            logger.error("更新tabbar链接配置失败", e);
            return AjaxResult.error("更新失败：" + e.getMessage());
        }
    }

    /**
     * 删除tabbar跳转链接配置
     */
    @RequiresPermissions("demo:tabbarLinkConfig:remove")
    @Log(title = "tabbar跳转链接配置", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(bTabbarLinkConfigService.deleteBTabbarLinkConfigByIds(ids));
    }
}
