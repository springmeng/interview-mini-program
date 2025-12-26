package com.example.demo.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * tabbar跳转链接配置对象 b_tabbar_link_config
 * 
 * @author system
 * @date 2025-01-23
 */
public class BTabbarLinkConfig extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** tabbar标识（free_project、vip_project） */
    @Excel(name = "tabbar标识")
    private String tabKey;

    /** tabbar显示名称 */
    @Excel(name = "tabbar显示名称")
    private String tabName;

    /** 跳转链接URL */
    @Excel(name = "跳转链接URL")
    private String linkUrl;

    /** 描述 */
    @Excel(name = "描述")
    private String description;

    /** 状态（0启用 1停用） */
    @Excel(name = "状态", readConverterExp = "0=启用,1=停用")
    private String status;

    /** 排序顺序，数字越小越靠前 */
    @Excel(name = "排序顺序")
    private Integer sortOrder;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setTabKey(String tabKey) 
    {
        this.tabKey = tabKey;
    }

    public String getTabKey() 
    {
        return tabKey;
    }

    public void setTabName(String tabName) 
    {
        this.tabName = tabName;
    }

    public String getTabName() 
    {
        return tabName;
    }

    public void setLinkUrl(String linkUrl) 
    {
        this.linkUrl = linkUrl;
    }

    public String getLinkUrl() 
    {
        return linkUrl;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setSortOrder(Integer sortOrder) 
    {
        this.sortOrder = sortOrder;
    }

    public Integer getSortOrder() 
    {
        return sortOrder;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("tabKey", getTabKey())
            .append("tabName", getTabName())
            .append("linkUrl", getLinkUrl())
            .append("description", getDescription())
            .append("status", getStatus())
            .append("sortOrder", getSortOrder())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
