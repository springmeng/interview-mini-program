package com.example.demo.service.impl;

import java.util.List;

import com.example.demo.domain.Timus;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.mapper.ShijuanTimuMapper;
import com.example.demo.domain.ShijuanTimu;
import com.example.demo.service.IShijuanTimuService;
import com.ruoyi.common.core.text.Convert;

/**
 * 试卷与题目Service业务层处理
 *
 * @author heenlin
 * @date 2022-07-10
 */
@Service
public class ShijuanTimuServiceImpl implements IShijuanTimuService
{
    @Autowired
    private ShijuanTimuMapper shijuanTimuMapper;

    /**
     * 查询试卷与题目
     *
     * @param id 试卷与题目主键
     * @return 试卷与题目
     */
    @Override
    public ShijuanTimu selectShijuanTimuById(Long id)
    {
        return shijuanTimuMapper.selectShijuanTimuById(id);
    }

    /**
     * 查询试卷与题目列表
     *
     * @param shijuanTimu 试卷与题目
     * @return 试卷与题目
     */
    @Override
    public List<ShijuanTimu> selectShijuanTimuList(ShijuanTimu shijuanTimu)
    {
        return shijuanTimuMapper.selectShijuanTimuList(shijuanTimu);
    }

    /**
     * 新增试卷与题目
     *
     * @param shijuanTimu 试卷与题目
     * @return 结果
     */
    @Override
    public int insertShijuanTimu(ShijuanTimu shijuanTimu)
    {
        shijuanTimu.setCreateTime(DateUtils.getNowDate());
        return shijuanTimuMapper.insertShijuanTimu(shijuanTimu);
    }

    public List<Timus> selectSjTmList(Timus tms){
        return shijuanTimuMapper.selectSjTmList(tms);
    }

    /**
     * 修改试卷与题目
     *
     * @param shijuanTimu 试卷与题目
     * @return 结果
     */
    @Override
    public int updateShijuanTimu(ShijuanTimu shijuanTimu)
    {
        shijuanTimu.setUpdateTime(DateUtils.getNowDate());
        return shijuanTimuMapper.updateShijuanTimu(shijuanTimu);
    }


    /**
     * 批量删除试卷与题目
     *
     * @param ids 需要删除的试卷与题目主键
     * @return 结果
     */
    @Override
    public int deleteShijuanTimuByIds(String ids)
    {
        return shijuanTimuMapper.deleteShijuanTimuByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除试卷与题目信息
     *
     * @param id 试卷与题目主键
     * @return 结果
     */
    @Override
    public int deleteShijuanTimuById(Long id)
    {
        return shijuanTimuMapper.deleteShijuanTimuById(id);
    }
}
