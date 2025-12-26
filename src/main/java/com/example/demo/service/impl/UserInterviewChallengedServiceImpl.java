package com.example.demo.service.impl;

import com.example.demo.domain.Shijuan;
import com.example.demo.domain.UserInterviewChallenged;
import com.example.demo.mapper.UserInterviewChallengedMapper;
import com.example.demo.service.UserInterviewChallengedService;
import com.ruoyi.common.core.domain.entity.SysDictType;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysDictTypeService;
import io.swagger.models.auth.In;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 浏览广告信息
 *
 * @author weixin
 * @date 2023-07-13
 */
@Service
public class UserInterviewChallengedServiceImpl implements UserInterviewChallengedService
{
    @Autowired
    private UserInterviewChallengedMapper userInterviewChallengedMapper;
    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private ISysDictTypeService iSysDictTypeService;

    /**
     * 查询浏览广告信息
     *
     * @param id 浏览广告信息主键
     * @return 浏览广告信息
     */
    @Override
    public UserInterviewChallenged selectUserInterviewChallengedById(Long id)
    {
        return userInterviewChallengedMapper.selectUserInterviewChallengedById(id);
    }

    /**
     * 查询浏览广告信息列表
     *
     * @param userInterviewChallenged 浏览广告信息
     * @return 浏览广告信息
     */
    @Override
    public List<UserInterviewChallenged> selectUserInterviewChallengedList(UserInterviewChallenged userInterviewChallenged)
    {
        return userInterviewChallengedMapper.selectUserInterviewChallengedList(userInterviewChallenged);
    }

    /**
     * 新增浏览广告信息
     *
     * @param userInterviewChallenged 浏览广告信息
     * @return 结果
     */
    @Override
    public int insertUserInterviewChallenged(UserInterviewChallenged userInterviewChallenged)
    {
        return userInterviewChallengedMapper.insertUserInterviewChallenged(userInterviewChallenged);
    }

    /**
     * 修改浏览广告信息
     *
     * @param userInterviewChallenged 浏览广告信息
     * @return 结果
     */


    /**
     * 批量删除浏览广告信息
     *
     * @param ids 需要删除的浏览广告信息主键
     * @return 结果
     */
    @Override
    public int deleteUserInterviewChallengedByIds(String ids)
    {
        return userInterviewChallengedMapper.deleteUserInterviewChallengedByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除浏览广告信息信息
     *
     * @param id 浏览广告信息主键
     * @return 结果
     */
    @Override
    public int deleteUserInterviewChallengedById(Long id)
    {
        return userInterviewChallengedMapper.deleteUserInterviewChallengedById(id);
    }

    @Override
    public int updateRemainNumber(UserInterviewChallenged user) {
        // 开源版本：所有用户都可以无限刷题，无需检查VIP权限
        return 0;
    }
}
