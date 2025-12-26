package com.example.demo.service.impl;

import com.example.demo.domain.BNotice;
import com.example.demo.mapper.BNoticeMapper;
import com.example.demo.service.IBNoticeService;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 面试题Service业务层处理
 * 
 * @author heenlin
 * @date 2022-07-09
 */
@Service
public class BNoticeServiceImpl implements IBNoticeService 
{
    @Autowired
    private BNoticeMapper bNoticeMapper;

    /**
     * 查询面试题
     * 
     * @param id 面试题主键
     * @return 面试题
     */
    @Override
    public BNotice selectBNoticeById(Long id)
    {
        return bNoticeMapper.selectBNoticeById(id);
    }

    /**
     * 查询面试题列表
     * 
     * @param interviewQuestion 面试题
     * @return 面试题
     */
    @Override
    public List<BNotice> selectBNoticeList(BNotice interviewQuestion)
    {
        return bNoticeMapper.selectBNoticeList(interviewQuestion);
    }

    /**
     * 新增面试题
     * 
     * @param interviewQuestion 面试题
     * @return 结果
     */
    @Override
    public int insertBNotice(BNotice interviewQuestion)
    {
        interviewQuestion.setCreateTime(DateUtils.getNowDate());
        return bNoticeMapper.insertBNotice(interviewQuestion);
    }

    /**
     * 修改面试题
     * 
     * @param interviewQuestion 面试题
     * @return 结果
     */
    @Override
    public int updateBNotice(BNotice interviewQuestion)
    {
        interviewQuestion.setUpdateTime(DateUtils.getNowDate());
        return bNoticeMapper.updateBNotice(interviewQuestion);
    }

    /**
     * 批量删除面试题
     * 
     * @param ids 需要删除的面试题主键
     * @return 结果
     */
    @Override
    public int deleteBNoticeByIds(String ids)
    {
        return bNoticeMapper.deleteBNoticeByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除面试题信息
     * 
     * @param id 面试题主键
     * @return 结果
     */
    @Override
    public int deleteBNoticeById(Long id)
    {
        return bNoticeMapper.deleteBNoticeById(id);
    }
}
