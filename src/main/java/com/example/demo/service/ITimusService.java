package com.example.demo.service;

import java.util.List;
import com.example.demo.domain.Timus;
import org.springframework.web.multipart.MultipartFile;

/**
 * 题库Service接口
 *
 * @author heenlin
 * @date 2022-07-25
 */
public interface ITimusService
{
    public void excelParse(MultipartFile file) throws Exception;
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
     * 批量删除题库
     *
     * @param ids 需要删除的题库主键集合
     * @return 结果
     */
    public int deleteTimusByIds(String ids);

    /**
     * 删除题库信息
     *
     * @param id 题库主键
     * @return 结果
     */
    public int deleteTimusById(String id);
}
