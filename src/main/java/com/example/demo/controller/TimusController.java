package com.example.demo.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import cn.hutool.core.exceptions.ExceptionUtil;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.example.demo.domain.Timus;
import com.example.demo.service.ITimusService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import org.springframework.web.servlet.ModelAndView;
import javax.servlet.http.HttpServletResponse;
import java.net.URLEncoder;

/**
 * 题库Controller
 *
 * @author heenlin
 * @date 2022-07-25
 */
@Controller
@RequestMapping("/demo/timus")
public class TimusController extends BaseController
{
    private String prefix = "demo/timus";

    @Autowired
    private ITimusService timusService;

    @RequiresPermissions("demo:timus:view")
    @GetMapping()
    public String timus()
    {
        return prefix + "/timus";
    }

    /**
     * 查询题库列表
     */
    @RequiresPermissions("demo:timus:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Timus timus)
    {
        startPage();
        List<Timus> list = timusService.selectTimusList(timus);
        return getDataTable(list);
    }


    /**
     * 新增题库
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存题库
     */
    @RequiresPermissions("demo:timus:add")
    @Log(title = "题库", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(Timus timus)
    {
        return toAjax(timusService.insertTimus(timus));
    }

    /**
     * 修改题库
     */
    @RequiresPermissions("demo:timus:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") String id, ModelMap mmap)
    {
        Timus timus = timusService.selectTimusById(id);
        mmap.put("timus", timus);
        return prefix + "/edit";
    }

    /**
     * 修改保存题库
     */
    @RequiresPermissions("demo:timus:edit")
    @Log(title = "题库", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(Timus timus)
    {
        return toAjax(timusService.updateTimus(timus));
    }

    /**
     * 删除题库
     */
    @RequiresPermissions("demo:timus:remove")
    @Log(title = "题库", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(timusService.deleteTimusByIds(ids));
    }

    @PostMapping( "/excelParse")
    @ResponseBody
    public String excelParse(@RequestParam("file") MultipartFile file) throws Exception {
        String name=file.getOriginalFilename();
        if(name == null || (!name.endsWith(".xls") && !name.endsWith(".xlsx"))){
           ExceptionUtil.wrapRuntimeAndThrow("格式不正确，请上传 .xls 或 .xlsx 文件");
        }
       timusService.excelParse(file);

        return "导入成功";
    }

    /**
     * 下载题库导入模板
     */
    @GetMapping("/downloadTemplate")
    public void downloadTemplate(HttpServletResponse response) throws Exception {
        // 创建Excel写入器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        // 自定义列宽
        writer.setColumnWidth(0, 30);
        writer.setColumnWidth(1, 30);
        writer.setColumnWidth(2, 30);
        writer.setColumnWidth(3, 50);
        writer.setColumnWidth(12, 50);

        // 设置表头
        List<String> headers = new ArrayList<>();
        headers.add("语言类型(0=java,1=C++,2=Mysql,3=Python)");
        headers.add("难度等级(0=简单,1=中等,2=困难)");
        headers.add("题目类型(0=单选,1=多选)");
        headers.add("题目");
        headers.add("A");
        headers.add("B");
        headers.add("C");
        headers.add("D");
        headers.add("答案A(0=正确)");
        headers.add("答案B(0=正确)");
        headers.add("答案C(0=正确)");
        headers.add("答案D(0=正确)");
        headers.add("答案分析");

        // 写入表头
        writer.writeHeadRow(headers);

        // 添加示例数据1 - 单选题
        List<String> example1 = new ArrayList<>();
        example1.add("0");
        example1.add("0");
        example1.add("0");
        example1.add("以下哪个是Java的关键字?");
        example1.add("class");
        example1.add("Class");
        example1.add("CLASS");
        example1.add("clazz");
        example1.add("0");
        example1.add("");
        example1.add("");
        example1.add("");
        example1.add("class是Java的关键字,用于定义类");

        writer.writeRow(example1);

        // 添加示例数据2 - 多选题
        List<String> example2 = new ArrayList<>();
        example2.add("3");
        example2.add("1");
        example2.add("1");
        example2.add("以下哪些是Python的数据类型?");
        example2.add("list");
        example2.add("tuple");
        example2.add("dict");
        example2.add("class");
        example2.add("0");
        example2.add("0");
        example2.add("0");
        example2.add("");
        example2.add("Python的内置数据类型包括list、tuple、dict等");

        writer.writeRow(example2);

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode("题库导入模板.xlsx", "UTF-8"));

        // 输出到浏览器
        writer.flush(response.getOutputStream());
        writer.close();
    }


}
