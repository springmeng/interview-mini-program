package com.example.demo.service;

import java.util.List;
import com.example.demo.domain.BTabbarLinkConfig;

/**
 * tabbar跳转链接配置Service接口
 * 
 * @author system
 * @date 2025-01-23
 */
public interface IBTabbarLinkConfigService 
{
    /**
     * 查询tabbar跳转链接配置
     * 
     * @param id tabbar跳转链接配置主键
     * @return tabbar跳转链接配置
     */
    public BTabbarLinkConfig selectBTabbarLinkConfigById(Long id);

    /**
     * 查询tabbar跳转链接配置列表
     * 
     * @param bTabbarLinkConfig tabbar跳转链接配置
     * @return tabbar跳转链接配置集合
     */
    public List<BTabbarLinkConfig> selectBTabbarLinkConfigList(BTabbarLinkConfig bTabbarLinkConfig);

    /**
     * 根据tabKey查询配置
     * 
     * @param tabKey tabbar标识
     * @return tabbar跳转链接配置
     */
    public BTabbarLinkConfig selectBTabbarLinkConfigByTabKey(String tabKey);

    /**
     * 查询启用的tabbar链接配置列表（按排序顺序）
     * 
     * @return 启用的tabbar链接配置集合
     */
    public List<BTabbarLinkConfig> selectActiveTabbarLinkConfigList();

    /**
     * 新增tabbar跳转链接配置
     * 
     * @param bTabbarLinkConfig tabbar跳转链接配置
     * @return 结果
     */
    public int insertBTabbarLinkConfig(BTabbarLinkConfig bTabbarLinkConfig);

    /**
     * 修改tabbar跳转链接配置
     * 
     * @param bTabbarLinkConfig tabbar跳转链接配置
     * @return 结果
     */
    public int updateBTabbarLinkConfig(BTabbarLinkConfig bTabbarLinkConfig);

    /**
     * 批量删除tabbar跳转链接配置
     * 
     * @param ids 需要删除的tabbar跳转链接配置主键集合
     * @return 结果
     */
    public int deleteBTabbarLinkConfigByIds(String ids);

    /**
     * 删除tabbar跳转链接配置信息
     * 
     * @param id tabbar跳转链接配置主键
     * @return 结果
     */
    public int deleteBTabbarLinkConfigById(Long id);
}
