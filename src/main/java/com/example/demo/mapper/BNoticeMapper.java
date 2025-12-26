package com.example.demo.mapper;

import com.example.demo.domain.BNotice;

import java.util.List;

/**
 * 面试题Mapper接口
 * 
 * @author heenlin
 * @date 2022-07-09
 */
public interface BNoticeMapper 
{
    /**
     * 查询面试题
     * 
     * @param id 面试题主键
     * @return 面试题
     */
    public BNotice selectBNoticeById(Long id);

    /**
     * 查询面试题列表
     * 
     * @param interviewQuestion 面试题
     * @return 面试题集合
     */
    public List<BNotice> selectBNoticeList(BNotice interviewQuestion);

    /**
     * 新增面试题
     * 
     * @param interviewQuestion 面试题
     * @return 结果
     */
    public int insertBNotice(BNotice interviewQuestion);

    /**
     * 修改面试题
     * 
     * @param interviewQuestion 面试题
     * @return 结果
     */
    public int updateBNotice(BNotice interviewQuestion);

    /**
     * 删除面试题
     * 
     * @param id 面试题主键
     * @return 结果
     */
    public int deleteBNoticeById(Long id);

    /**
     * 批量删除面试题
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBNoticeByIds(String[] ids);
}
