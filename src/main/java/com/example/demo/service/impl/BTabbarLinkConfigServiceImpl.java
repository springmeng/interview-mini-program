package com.example.demo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.mapper.BTabbarLinkConfigMapper;
import com.example.demo.domain.BTabbarLinkConfig;
import com.example.demo.service.IBTabbarLinkConfigService;
import com.ruoyi.common.core.text.Convert;

/**
 * tabbar跳转链接配置Service业务层处理
 * 
 * @author system
 * @date 2025-01-23
 */
@Service
public class BTabbarLinkConfigServiceImpl implements IBTabbarLinkConfigService 
{
    @Autowired
    private BTabbarLinkConfigMapper bTabbarLinkConfigMapper;

    /**
     * 查询tabbar跳转链接配置
     * 
     * @param id tabbar跳转链接配置主键
     * @return tabbar跳转链接配置
     */
    @Override
    public BTabbarLinkConfig selectBTabbarLinkConfigById(Long id)
    {
        return bTabbarLinkConfigMapper.selectBTabbarLinkConfigById(id);
    }

    /**
     * 查询tabbar跳转链接配置列表
     * 
     * @param bTabbarLinkConfig tabbar跳转链接配置
     * @return tabbar跳转链接配置
     */
    @Override
    public List<BTabbarLinkConfig> selectBTabbarLinkConfigList(BTabbarLinkConfig bTabbarLinkConfig)
    {
        return bTabbarLinkConfigMapper.selectBTabbarLinkConfigList(bTabbarLinkConfig);
    }

    /**
     * 根据tabKey查询配置
     * 
     * @param tabKey tabbar标识
     * @return tabbar跳转链接配置
     */
    @Override
    public BTabbarLinkConfig selectBTabbarLinkConfigByTabKey(String tabKey)
    {
        return bTabbarLinkConfigMapper.selectBTabbarLinkConfigByTabKey(tabKey);
    }

    /**
     * 查询启用的tabbar链接配置列表（按排序顺序）
     * 
     * @return 启用的tabbar链接配置集合
     */
    @Override
    public List<BTabbarLinkConfig> selectActiveTabbarLinkConfigList()
    {
        return bTabbarLinkConfigMapper.selectActiveTabbarLinkConfigList();
    }

    /**
     * 新增tabbar跳转链接配置
     * 
     * @param bTabbarLinkConfig tabbar跳转链接配置
     * @return 结果
     */
    @Override
    public int insertBTabbarLinkConfig(BTabbarLinkConfig bTabbarLinkConfig)
    {
        bTabbarLinkConfig.setCreateTime(DateUtils.getNowDate());
        return bTabbarLinkConfigMapper.insertBTabbarLinkConfig(bTabbarLinkConfig);
    }

    /**
     * 修改tabbar跳转链接配置
     * 
     * @param bTabbarLinkConfig tabbar跳转链接配置
     * @return 结果
     */
    @Override
    public int updateBTabbarLinkConfig(BTabbarLinkConfig bTabbarLinkConfig)
    {
        bTabbarLinkConfig.setUpdateTime(DateUtils.getNowDate());
        return bTabbarLinkConfigMapper.updateBTabbarLinkConfig(bTabbarLinkConfig);
    }

    /**
     * 批量删除tabbar跳转链接配置
     * 
     * @param ids 需要删除的tabbar跳转链接配置主键
     * @return 结果
     */
    @Override
    public int deleteBTabbarLinkConfigByIds(String ids)
    {
        return bTabbarLinkConfigMapper.deleteBTabbarLinkConfigByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除tabbar跳转链接配置信息
     * 
     * @param id tabbar跳转链接配置主键
     * @return 结果
     */
    @Override
    public int deleteBTabbarLinkConfigById(Long id)
    {
        return bTabbarLinkConfigMapper.deleteBTabbarLinkConfigById(id);
    }
}
