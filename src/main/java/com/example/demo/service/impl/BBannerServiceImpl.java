package com.example.demo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.mapper.BBannerMapper;
import com.example.demo.domain.BBanner;
import com.example.demo.service.IBBannerService;

/**
 * 轮播图管理Service业务层处理
 * 
 * @author system
 * @date 2024-01-01
 */
@Service
public class BBannerServiceImpl implements IBBannerService 
{
    @Autowired
    private BBannerMapper bBannerMapper;

    /**
     * 查询轮播图管理
     * 
     * @param id 轮播图管理主键
     * @return 轮播图管理
     */
    @Override
    public BBanner selectBBannerById(Long id)
    {
        return bBannerMapper.selectBBannerById(id);
    }

    /**
     * 查询轮播图管理列表
     * 
     * @param bBanner 轮播图管理
     * @return 轮播图管理
     */
    @Override
    public List<BBanner> selectBBannerList(BBanner bBanner)
    {
        return bBannerMapper.selectBBannerList(bBanner);
    }

    /**
     * 查询启用的轮播图列表（按排序顺序）
     * 
     * @return 启用的轮播图集合
     */
    @Override
    public List<BBanner> selectActiveBannerList()
    {
        return bBannerMapper.selectActiveBannerList();
    }

    /**
     * 新增轮播图管理
     * 
     * @param bBanner 轮播图管理
     * @return 结果
     */
    @Override
    public int insertBBanner(BBanner bBanner)
    {
        bBanner.setCreateTime(DateUtils.getNowDate());
        return bBannerMapper.insertBBanner(bBanner);
    }

    /**
     * 修改轮播图管理
     * 
     * @param bBanner 轮播图管理
     * @return 结果
     */
    @Override
    public int updateBBanner(BBanner bBanner)
    {
        bBanner.setUpdateTime(DateUtils.getNowDate());
        return bBannerMapper.updateBBanner(bBanner);
    }

    /**
     * 批量删除轮播图管理
     * 
     * @param ids 需要删除的轮播图管理主键
     * @return 结果
     */
    @Override
    public int deleteBBannerByIds(String ids)
    {
        return bBannerMapper.deleteBBannerByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除轮播图管理信息
     * 
     * @param id 轮播图管理主键
     * @return 结果
     */
    @Override
    public int deleteBBannerById(Long id)
    {
        return bBannerMapper.deleteBBannerById(id);
    }
}