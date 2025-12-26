package com.example.demo.service;

import java.util.List;
import com.example.demo.domain.ShijuanTimu;
import com.example.demo.domain.Timus;

/**
 * 试卷与题目Service接口
 *
 * @author heenlin
 * @date 2022-07-10
 */
public interface IShijuanTimuService
{
    /**
     * 查询试卷与题目
     *
     * @param id 试卷与题目主键
     * @return 试卷与题目
     */
    public ShijuanTimu selectShijuanTimuById(Long id);

    /**
     * 查询试卷与题目列表
     *
     * @param shijuanTimu 试卷与题目
     * @return 试卷与题目集合
     */
    public List<ShijuanTimu> selectShijuanTimuList(ShijuanTimu shijuanTimu);

    /**
     * 新增试卷与题目
     *
     * @param shijuanTimu 试卷与题目
     * @return 结果
     */
    public int insertShijuanTimu(ShijuanTimu shijuanTimu);

    public List<Timus> selectSjTmList(Timus tms);

    /**
     * 修改试卷与题目
     *
     * @param shijuanTimu 试卷与题目
     * @return 结果
     */
    public int updateShijuanTimu(ShijuanTimu shijuanTimu);

    /**
     * 批量删除试卷与题目
     *
     * @param ids 需要删除的试卷与题目主键集合
     * @return 结果
     */
    public int deleteShijuanTimuByIds(String ids);

    /**
     * 删除试卷与题目信息
     *
     * @param id 试卷与题目主键
     * @return 结果
     */
    public int deleteShijuanTimuById(Long id);
}
