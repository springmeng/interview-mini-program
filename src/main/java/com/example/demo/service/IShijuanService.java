package com.example.demo.service;

import java.util.List;
import com.example.demo.domain.Shijuan;
import org.springframework.web.multipart.MultipartFile;

/**
 * 试卷Service接口
 *
 * @author heenlin
 * @date 2022-07-25
 */
public interface IShijuanService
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

    public int submitSj(Shijuan shijuan);

    /**
     * 批量删除试卷
     *
     * @param ids 需要删除的试卷主键集合
     * @return 结果
     */
    public int deleteShijuanByIds(String ids);

    /**
     * 删除试卷信息
     *
     * @param id 试卷主键
     * @return 结果
     */
    public int deleteShijuanById(Long id);

}
