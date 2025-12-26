package com.example.demo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 题库对象 b_timus
 *
 * @author heenlin
 * @date 2022-07-25
 */
public class Timus extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private String id;

    /** 语言类型 */
    @Excel(name = "语言类型")
    private String languageType;

    /** 难度等级 */
    @Excel(name = "难度等级")
    private String difficultType;

    /** 题目类型 */
    @Excel(name = "题目类型")
    private String tmType;

    /** 题目 */
    @Excel(name = "题目")
    private String name;

    /** A */
    @Excel(name = "A")
    private String optionA;

    /** B */
    @Excel(name = "B")
    private String optionB;

    /** C */
    @Excel(name = "C")
    private String optionC;

    /** D */
    @Excel(name = "D")
    private String optionD;

    /** 答案A */
    @Excel(name = "答案A")
    private String answerA;

    /** 答案B */
    @Excel(name = "答案B")
    private String answerB;

    /** 答案C */
    @Excel(name = "答案C")
    private String answerC;

    /** 答案D */
    @Excel(name = "答案D")
    private String answerD;

    /** 答案分析 */
    @Excel(name = "答案分析")
    private String analysis;

    private String dtA;

    private String dtB;

    private String dtC;

    private String dtD;


    private String isRight;

    private Integer timuScore;

    public String getIsRight() {
        return isRight;
    }

    public void setIsRight(String isRight) {
        this.isRight = isRight;
    }

    public Integer getTimuScore() {
        return timuScore;
    }

    public void setTimuScore(Integer timuScore) {
        this.timuScore = timuScore;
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

    public void setId(String id)
    {
        this.id = id;
    }

    public String getId()
    {
        return id;
    }
    public void setLanguageType(String languageType)
    {
        this.languageType = languageType;
    }

    public String getLanguageType()
    {
        return languageType;
    }
    public void setDifficultType(String difficultType)
    {
        this.difficultType = difficultType;
    }

    public String getDifficultType()
    {
        return difficultType;
    }
    public void setTmType(String tmType)
    {
        this.tmType = tmType;
    }

    public String getTmType()
    {
        return tmType;
    }
    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }
    public void setOptionA(String optionA)
    {
        this.optionA = optionA;
    }

    public String getOptionA()
    {
        return optionA;
    }
    public void setOptionB(String optionB)
    {
        this.optionB = optionB;
    }

    public String getOptionB()
    {
        return optionB;
    }
    public void setOptionC(String optionC)
    {
        this.optionC = optionC;
    }

    public String getOptionC()
    {
        return optionC;
    }
    public void setOptionD(String optionD)
    {
        this.optionD = optionD;
    }

    public String getOptionD()
    {
        return optionD;
    }
    public void setAnswerA(String answerA)
    {
        this.answerA = answerA;
    }

    public String getAnswerA()
    {
        return answerA;
    }
    public void setAnswerB(String answerB)
    {
        this.answerB = answerB;
    }

    public String getAnswerB()
    {
        return answerB;
    }
    public void setAnswerC(String answerC)
    {
        this.answerC = answerC;
    }

    public String getAnswerC()
    {
        return answerC;
    }
    public void setAnswerD(String answerD)
    {
        this.answerD = answerD;
    }

    public String getAnswerD()
    {
        return answerD;
    }
    public void setAnalysis(String analysis)
    {
        this.analysis = analysis;
    }

    public String getAnalysis()
    {
        return analysis;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("languageType", getLanguageType())
            .append("difficultType", getDifficultType())
            .append("tmType", getTmType())
            .append("name", getName())
            .append("optionA", getOptionA())
            .append("optionB", getOptionB())
            .append("optionC", getOptionC())
            .append("optionD", getOptionD())
            .append("answerA", getAnswerA())
            .append("answerB", getAnswerB())
            .append("answerC", getAnswerC())
            .append("answerD", getAnswerD())
            .append("analysis", getAnalysis())
            .append("remark", getRemark())
            .toString();
    }
}
