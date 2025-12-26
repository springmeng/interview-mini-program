package com.example.demo.mapper;

import java.util.List;
import com.example.demo.domain.Shijuan;

/**
 * 试卷Mapper接口
 * 
 * @author heenlin
 * @date 2022-07-25
 */
public interface ShijuanMapper 
{
    /**
     * 查询试卷
     * 
     * @param id 试卷主键
     * @return 试卷
     */
    public Shijuan selectShijuanById(Long id);

    /**
     * 查询试卷列表
     * 
     * @param shijuan 试卷
     * @return 试卷集合
     */
    public List<Shijuan> selectShijuanList(Shijuan shijuan);

    /**
     * 新增试卷
     * 
     * @param shijuan 试卷
     * @return 结果
     */
    public int insertShijuan(Shijuan shijuan);

    /**
     * 修改试卷
     * 
     * @param shijuan 试卷
     * @return 结果
     */
    public int updateShijuan(Shijuan shijuan);

    /**
     * 删除试卷
     * 
     * @param id 试卷主键
     * @return 结果
     */
    public int deleteShijuanById(Long id);

    /**
     * 批量删除试卷
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteShijuanByIds(String[] ids);
}
