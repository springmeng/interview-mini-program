package com.example.demo.controller;

import com.example.demo.domain.Shijuan;
import com.example.demo.domain.UserInterviewChallenged;
import com.example.demo.service.UserInterviewChallengedService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.framework.shiro.service.SysPasswordService;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping({"/demo/userInterviewChallenged"})
public class UserInterviewChallengedController extends BaseController {

    @Autowired
    private UserInterviewChallengedService userInterviewChallengedService;

    @Autowired
    private SysPasswordService passwordService;

    @RequiresPermissions({"system:user:list"})
    @PostMapping({"/list"})
    @ResponseBody
    public TableDataInfo list(UserInterviewChallenged user) {
        this.startPage();
        
        List<UserInterviewChallenged>   list = this.userInterviewChallengedService.selectUserInterviewChallengedList(user);

        return this.getDataTable(list);
    }

    @RequiresPermissions({"system:user:add"})
    @Log(
            title = "用户管理",
            businessType = BusinessType.INSERT
    )
    @PostMapping({"/add"})
    @ResponseBody
    public AjaxResult addSave(@Validated UserInterviewChallenged user) {
        return this.toAjax(this.userInterviewChallengedService.insertUserInterviewChallenged(user));
    }


    @RequiresPermissions({"system:user:remove"})
    @Log(
            title = "用户管理",
            businessType = BusinessType.DELETE
    )
    @PostMapping({"/remove"})
    @ResponseBody
    public AjaxResult remove(String ids) {
        return ArrayUtils.contains(Convert.toLongArray(ids), this.getUserId()) ? this.error("当前用户不能删除") : this.toAjax(this.userInterviewChallengedService.deleteUserInterviewChallengedByIds(ids));
    }


    @PostMapping("/updateRemainNumber")
    @ResponseBody
    public AjaxResult updateRemainNumber(UserInterviewChallenged user) {
        return toAjax(userInterviewChallengedService.updateRemainNumber(user));
    }

}
