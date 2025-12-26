package com.example.demo.mapper;

import java.util.List;
import com.example.demo.domain.BBanner;

/**
 * 轮播图管理Mapper接口
 * 
 * @author system
 * @date 2024-01-01
 */
public interface BBannerMapper 
{
    /**
     * 查询轮播图管理
     * 
     * @param id 轮播图管理主键
     * @return 轮播图管理
     */
    public BBanner selectBBannerById(Long id);

    /**
     * 查询轮播图管理列表
     * 
     * @param bBanner 轮播图管理
     * @return 轮播图管理集合
     */
    public List<BBanner> selectBBannerList(BBanner bBanner);

    /**
     * 查询启用的轮播图列表（按排序顺序）
     * 
     * @return 启用的轮播图集合
     */
    public List<BBanner> selectActiveBannerList();

    /**
     * 新增轮播图管理
     * 
     * @param bBanner 轮播图管理
     * @return 结果
     */
    public int insertBBanner(BBanner bBanner);

    /**
     * 修改轮播图管理
     * 
     * @param bBanner 轮播图管理
     * @return 结果
     */
    public int updateBBanner(BBanner bBanner);

    /**
     * 删除轮播图管理
     * 
     * @param id 轮播图管理主键
     * @return 结果
     */
    public int deleteBBannerById(Long id);

    /**
     * 批量删除轮播图管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBBannerByIds(String[] ids);
}