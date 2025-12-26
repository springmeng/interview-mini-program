package com.example.demo.mapper;

import java.util.List;
import com.example.demo.domain.Timus;

/**
 * 题库Mapper接口
 *
 * @author heenlin
 * @date 2022-07-25
 */
public interface TimusMapper
{
    /**
     * 查询题库
     *
     * @param id 题库主键
     * @return 题库
     */
    public Timus selectTimusById(String id);

    /**
     * 查询题库列表
     *
     * @param timus 题库
     * @return 题库集合
     */
    public List<Timus> selectTimusList(Timus timus);

    public List<Timus> selectSjTmList(Timus timus);


    /**
     * 新增题库
     *
     * @param timus 题库
     * @return 结果
     */
    public int insertTimus(Timus timus);

    /**
     * 修改题库
     *
     * @param timus 题库
     * @return 结果
     */
    public int updateTimus(Timus timus);

    /**
     * 删除题库
     *
     * @param id 题库主键
     * @return 结果
     */
    public int deleteTimusById(String id);

    /**
     * 批量删除题库
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTimusByIds(String[] ids);
}
