package com.example.demo.service;

import com.example.demo.domain.Shijuan;
import com.example.demo.domain.UserInterviewChallenged;

import java.util.List;

/**
 * 浏览广告信息
 *
 * @author weixin
 * @date 2023-07-12
 */
public interface UserInterviewChallengedService
{
    /**
     * 查询浏览广告信息
     *
     * @param id 浏览广告信息主键
     * @return 浏览广告信息
     */
    public UserInterviewChallenged selectUserInterviewChallengedById(Long id);

    /**
     * 查询浏览广告信息列表
     *
     * @param bCompanyInfo 浏览广告信息
     * @return 浏览广告信息集合
     */
    public List<UserInterviewChallenged> selectUserInterviewChallengedList(UserInterviewChallenged bCompanyInfo);

    /**
     * 新增浏览广告信息
     *
     * @param bCompanyInfo 浏览广告信息
     * @return 结果
     */
    public int insertUserInterviewChallenged(UserInterviewChallenged bCompanyInfo);

        /**
     * 批量删除浏览广告信息
     *
     * @param ids 需要删除的浏览广告信息主键集合
     * @return 结果
     */
    public int deleteUserInterviewChallengedByIds(String ids);

    /**
     * 删除浏览广告信息信息
     *
     * @param id 浏览广告信息主键
     * @return 结果
     */
    public int deleteUserInterviewChallengedById(Long id);

    int updateRemainNumber(UserInterviewChallenged user);
}
