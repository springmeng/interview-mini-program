package com.example.demo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.util.List;

/**
 * 试卷与题目对象 b_shijuan_timu
 *
 * @author heenlin
 * @date 2022-07-10
 */
public class ShijuanTimu extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 试卷id */
    @Excel(name = "试卷id")
    private Long shijuanId;

    /** 题目id */
    @Excel(name = "题目id")
    private String timuId;

    /** 做题答案A */
    @Excel(name = "做题答案A")
    private String dtA;

    /** 做题答案B */
    @Excel(name = "做题答案B")
    private String dtB;

    /** 做题答案C */
    @Excel(name = "做题答案C")
    private String dtC;

    /** 做题答案D */
    @Excel(name = "做题答案D")
    private String dtD;

    /** 正确与否 */
    @Excel(name = "正确与否")
    private String isRight;

    /** 题目分数 */
    @Excel(name = "题目分数")
    private Integer timuScore;

    List<Timus> timuses;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setShijuanId(Long shijuanId)
    {
        this.shijuanId = shijuanId;
    }

    public Long getShijuanId()
    {
        return shijuanId;
    }
    public void setTimuId(String timuId)
    {
        this.timuId = timuId;
    }

    public String getTimuId()
    {
        return timuId;
    }

    public void setIsRight(String isRight)
    {
        this.isRight = isRight;
    }

    public String getIsRight()
    {
        return isRight;
    }
    public void setTimuScore(Integer timuScore)
    {
        this.timuScore = timuScore;
    }

    public Integer getTimuScore()
    {
        return timuScore;
    }


    public List<Timus> getTimuses() {
        return timuses;
    }

    public void setTimuses(List<Timus> timuses) {
        this.timuses = timuses;
    }

    public String getDtA() {
        return dtA;
    }

    public void setDtA(String dtA) {
        this.dtA = dtA;
    }

    public String getDtB() {
        return dtB;
    }

    public void setDtB(String dtB) {
        this.dtB = dtB;
    }

    public String getDtC() {
        return dtC;
    }

    public void setDtC(String dtC) {
        this.dtC = dtC;
    }

    public String getDtD() {
        return dtD;
    }

    public void setDtD(String dtD) {
        this.dtD = dtD;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("shijuanId", getShijuanId())
            .append("timuId", getTimuId())
            .append("isRight", getIsRight())
            .append("timuScore", getTimuScore())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
