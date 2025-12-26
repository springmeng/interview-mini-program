package com.example.demo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 试卷对象 b_shijuan
 * 
 * @author heenlin
 * @date 2022-07-25
 */
public class Shijuan extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;

    /** 试卷名称 */
    @Excel(name = "试卷名称")
    private String name;

    /** 语言 */
    @Excel(name = "语言")
    private String language;

    /** 选项类型 */
    @Excel(name = "选项类型")
    private String optionType;

    /** 0随机1顺序 */
    @Excel(name = "0随机1顺序")
    private String generateType;

    /** 0:简单1:中等2：困难 */
    @Excel(name = "0:简单1:中等2：困难")
    private String grade;

    /** 题目数量 */
    @Excel(name = "题目数量")
    private Integer count;

    /** 得分 */
    @Excel(name = "得分")
    private Integer totalScore;

    /** 正确数量 */
    @Excel(name = "正确数量")
    private Integer rightCount;

    /** 错误数量 */
    @Excel(name = "错误数量")
    private Integer errorCount;

    /** 做题时间 */
    @Excel(name = "做题时间")
    private String ztTime;

    /** 0生成试卷1暂停作答2交卷 */
    @Excel(name = "0生成试卷1暂停作答2交卷")
    private String flag;

    /** 做题标记 */
    @Excel(name = "做题标记")
    private String selectIndex;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setLanguage(String language) 
    {
        this.language = language;
    }

    public String getLanguage() 
    {
        return language;
    }
    public void setOptionType(String optionType) 
    {
        this.optionType = optionType;
    }

    public String getOptionType() 
    {
        return optionType;
    }
    public void setGenerateType(String generateType) 
    {
        this.generateType = generateType;
    }

    public String getGenerateType() 
    {
        return generateType;
    }
    public void setGrade(String grade) 
    {
        this.grade = grade;
    }

    public String getGrade() 
    {
        return grade;
    }
    public void setCount(Integer count) 
    {
        this.count = count;
    }

    public Integer getCount() 
    {
        return count;
    }
    public void setTotalScore(Integer totalScore) 
    {
        this.totalScore = totalScore;
    }

    public Integer getTotalScore() 
    {
        return totalScore;
    }
    public void setRightCount(Integer rightCount) 
    {
        this.rightCount = rightCount;
    }

    public Integer getRightCount() 
    {
        return rightCount;
    }
    public void setErrorCount(Integer errorCount) 
    {
        this.errorCount = errorCount;
    }

    public Integer getErrorCount() 
    {
        return errorCount;
    }
    public void setZtTime(String ztTime) 
    {
        this.ztTime = ztTime;
    }

    public String getZtTime() 
    {
        return ztTime;
    }
    public void setFlag(String flag) 
    {
        this.flag = flag;
    }

    public String getFlag() 
    {
        return flag;
    }
    public void setSelectIndex(String selectIndex) 
    {
        this.selectIndex = selectIndex;
    }

    public String getSelectIndex() 
    {
        return selectIndex;
    }
    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("name", getName())
            .append("language", getLanguage())
            .append("optionType", getOptionType())
            .append("generateType", getGenerateType())
            .append("grade", getGrade())
            .append("count", getCount())
            .append("totalScore", getTotalScore())
            .append("rightCount", getRightCount())
            .append("errorCount", getErrorCount())
            .append("ztTime", getZtTime())
            .append("flag", getFlag())
            .append("selectIndex", getSelectIndex())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
