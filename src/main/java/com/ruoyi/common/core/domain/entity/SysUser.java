package com.ruoyi.common.core.domain.entity;/**
 * @author Admin
 */
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excels;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.annotation.Excel.Type;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.xss.Xss;
import java.util.Date;
import java.util.List;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class SysUser extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Excel(
            name = "用户序号",
            cellType = ColumnType.NUMERIC,
            prompt = "用户编号"
    )
    private Long userId;
    @Excel(
            name = "部门编号",
            type = Type.IMPORT
    )
    private Long deptId;
    private Long parentId;
    private Long roleId;
    @Excel(
            name = "登录名称"
    )
    private String loginName;
    @Excel(
            name = "用户名称"
    )
    private String userName;
    private String userType;
    @Excel(
            name = "用户邮箱"
    )
    private String email;
    @Excel(
            name = "手机号码"
    )
    private String phonenumber;
    @Excel(
            name = "用户性别",
            readConverterExp = "0=男,1=女,2=未知"
    )
    private String sex;
    private String avatar;
    private String password;
    private String salt;
    @Excel(
            name = "帐号状态",
            readConverterExp = "0=正常,1=停用"
    )
    private String status;
    private String delFlag;
    @Excel(
            name = "最后登录IP",
            type = Type.EXPORT
    )
    private String loginIp;
    @Excel(
            name = "最后登录时间",
            width = 30.0,
            dateFormat = "yyyy-MM-dd HH:mm:ss",
            type = Type.EXPORT
    )
    private Date loginDate;
    private Date pwdUpdateDate;
    @Excels({@Excel(
            name = "部门名称",
            targetAttr = "deptName",
            type = Type.EXPORT
    ), @Excel(
            name = "部门负责人",
            targetAttr = "leader",
            type = Type.EXPORT
    )})
    private SysDept dept;
    private List<SysRole> roles;
    private Long[] roleIds;
    private Long[] postIds;

    public SysUser() {
    }

    public SysUser(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return this.userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public boolean isAdmin() {
        return isAdmin(this.userId);
    }

    public static boolean isAdmin(Long userId) {
        return userId != null && 1L == userId;
    }

    public Long getDeptId() {
        return this.deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public Long getParentId() {
        return this.parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public Long getRoleId() {
        return this.roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    @Xss(
            message = "登录账号不能包含脚本字符"
    )
    public @NotBlank(
            message = "登录账号不能为空"
    ) @Size(
            min = 0,
            max = 30,
            message = "登录账号长度不能超过30个字符"
    ) String getLoginName() {
        return this.loginName;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    @Xss(
            message = "用户昵称不能包含脚本字符"
    )
    public @Size(
            min = 0,
            max = 30,
            message = "用户昵称长度不能超过30个字符"
    ) String getUserName() {
        return this.userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserType() {
        return this.userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public @Email(
            message = "邮箱格式不正确"
    ) @Size(
            min = 0,
            max = 50,
            message = "邮箱长度不能超过50个字符"
    ) String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public @Size(
            min = 0,
            max = 11,
            message = "手机号码长度不能超过11个字符"
    ) String getPhonenumber() {
        return this.phonenumber;
    }

    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }

    public String getSex() {
        return this.sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    @JsonIgnore
    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @JsonIgnore
    public String getSalt() {
        return this.salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDelFlag() {
        return this.delFlag;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getLoginIp() {
        return this.loginIp;
    }

    public void setLoginIp(String loginIp) {
        this.loginIp = loginIp;
    }

    public Date getLoginDate() {
        return this.loginDate;
    }

    public void setLoginDate(Date loginDate) {
        this.loginDate = loginDate;
    }

    public Date getPwdUpdateDate() {
        return this.pwdUpdateDate;
    }

    public void setPwdUpdateDate(Date pwdUpdateDate) {
        this.pwdUpdateDate = pwdUpdateDate;
    }

    public SysDept getDept() {
        if (this.dept == null) {
            this.dept = new SysDept();
        }

        return this.dept;
    }

    public void setDept(SysDept dept) {
        this.dept = dept;
    }

    public List<SysRole> getRoles() {
        return this.roles;
    }

    public void setRoles(List<SysRole> roles) {
        this.roles = roles;
    }

    public Long[] getRoleIds() {
        return this.roleIds;
    }

    public void setRoleIds(Long[] roleIds) {
        this.roleIds = roleIds;
    }

    public Long[] getPostIds() {
        return this.postIds;
    }

    public void setPostIds(Long[] postIds) {
        this.postIds = postIds;
    }

    public String toString() {
        return (new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)).append("userId", this.getUserId()).append("deptId", this.getDeptId()).append("loginName", this.getLoginName()).append("userName", this.getUserName()).append("userType", this.getUserType()).append("email", this.getEmail()).append("phonenumber", this.getPhonenumber()).append("sex", this.getSex()).append("avatar", this.getAvatar()).append("password", this.getPassword()).append("salt", this.getSalt()).append("status", this.getStatus()).append("delFlag", this.getDelFlag()).append("loginIp", this.getLoginIp()).append("loginDate", this.getLoginDate()).append("createBy", this.getCreateBy()).append("createTime", this.getCreateTime()).append("updateBy", this.getUpdateBy()).append("updateTime", this.getUpdateTime()).append("remark", this.getRemark()).append("dept", this.getDept()).append("roles", this.getRoles()).toString();
    }
}
