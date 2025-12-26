package com.example.demo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 题目选项对象 b_timu_option
 * 
 * @author heenlin
 * @date 2022-05-18
 */
public class TimuOption extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 选项 */
    @Excel(name = "选项")
    private Integer options;

    /** 选项信息 */
    @Excel(name = "选项信息")
    private String descs;

    /** 题目ID */
    @Excel(name = "题目ID")
    private String timuID;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setOptions(Integer options) 
    {
        this.options = options;
    }

    public Integer getOptions() 
    {
        return options;
    }
    public void setDescs(String descs) 
    {
        this.descs = descs;
    }

    public String getDescs() 
    {
        return descs;
    }
    public void setTimuID(String timuID) 
    {
        this.timuID = timuID;
    }

    public String getTimuID() 
    {
        return timuID;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("options", getOptions())
            .append("descs", getDescs())
            .append("timuID", getTimuID())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
