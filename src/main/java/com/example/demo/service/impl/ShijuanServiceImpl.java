package com.example.demo.service.impl;

import java.util.List;

import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.example.demo.controller.ShijuanTimuController;
import com.example.demo.domain.ShijuanTimu;
import com.example.demo.domain.Timus;
import com.example.demo.mapper.ShijuanTimuMapper;
import com.example.demo.mapper.TimusMapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.mapper.SysUserMapper;
import io.swagger.models.auth.In;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.example.demo.mapper.ShijuanMapper;
import com.example.demo.domain.Shijuan;
import com.example.demo.service.IShijuanService;
import com.ruoyi.common.core.text.Convert;

/**
 * 试卷Service业务层处理
 *
 * @author heenlin
 * @date 2022-07-25
 */
@Service
public class ShijuanServiceImpl implements IShijuanService
{
    @Autowired
    private ShijuanMapper shijuanMapper;

    @Autowired
    private TimusMapper timusMapper;

    @Autowired
    private ShijuanTimuMapper shijuanTimuMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    /**
     * 查询试卷
     *
     * @param id 试卷主键
     * @return 试卷
     */
    @Override
    public Shijuan selectShijuanById(Long id)
    {
        return shijuanMapper.selectShijuanById(id);
    }

    /**
     * 查询试卷列表
     *
     * @param shijuan 试卷
     * @return 试卷
     */
    @Override
    public List<Shijuan> selectShijuanList(Shijuan shijuan)
    {
        return shijuanMapper.selectShijuanList(shijuan);
    }

    /**
     * 新增试卷
     *
     * @param shijuan 试卷
     * @return 结果
     */
    @Override
    public int insertShijuan(Shijuan shijuan)
    {
        //试卷信息
        shijuan.setCreateTime(DateUtils.getNowDate());
        shijuanMapper.insertShijuan(shijuan);

        //题目
        Timus timus=new Timus();
        timus.setDifficultType(shijuan.getGrade());
        timus.setLanguageType(shijuan.getLanguage());
        timus.setTmType(shijuan.getOptionType());
        timus.getParams().put("count",shijuan.getCount());
        List<Timus> tms = timusMapper.selectSjTmList(timus);
        Integer tmScore=100/shijuan.getCount();
        for(Timus tm:tms){
            //生成试卷
            ShijuanTimu shijuanTimu=new ShijuanTimu();
            shijuanTimu.setShijuanId(shijuan.getId());
            shijuanTimu.setTimuScore(tmScore);
            shijuanTimu.setTimuId(tm.getId());
            shijuanTimu.setCreateBy(shijuan.getCreateBy());
            shijuanTimuMapper.insertShijuanTimu(shijuanTimu);
        }
        return Integer.parseInt(shijuan.getId()+"");
    }

    /**
     * 修改试卷
     *
     * @param shijuan 试卷
     * @return 结果
     */
    @Override
    public int updateShijuan(Shijuan shijuan)
    {
        shijuan.setUpdateTime(DateUtils.getNowDate());
        return shijuanMapper.updateShijuan(shijuan);
    }


    @Override
    public int submitSj(Shijuan shijuan)
    {
        String tms = shijuan.getSearchValue();
        List<JSONObject> list = (List)JSONArray.parseArray(tms);
        for(JSONObject obj :list){
            ShijuanTimu sjtm=new ShijuanTimu();
            Object objA=obj.get("dtA");
            Object objB=obj.get("dtB");
            Object objC=obj.get("dtC");
            Object objD=obj.get("dtD");
            Object objIsRight=obj.get("isRight");
            sjtm.setId(Long.parseLong(obj.get("id").toString()));
            if(!isEmptyObject(objA)){sjtm.setDtA(objA.toString());}
            if(!isEmptyObject(objB)){sjtm.setDtB(objB.toString());}
            if(!isEmptyObject(objC)){sjtm.setDtC(objC.toString());}
            if(!isEmptyObject(objD)){sjtm.setDtD(objD.toString());}
            if(!isEmptyObject(objIsRight)){sjtm.setIsRight(objIsRight.toString());}
            if(!isEmptyObject(objIsRight)){
                shijuanTimuMapper.updateShijuanTimu(sjtm);
            }
        }
        shijuan.setUpdateTime(DateUtils.getNowDate());
        return shijuanMapper.updateShijuan(shijuan);
    }

    private boolean isEmptyObject(Object obj){
        if (obj == null || "".equals(obj)) {
            return true;
        }
        return false;
    }

    /**
     * 批量删除试卷
     *
     * @param ids 需要删除的试卷主键
     * @return 结果
     */
    @Override
    public int deleteShijuanByIds(String ids)
    {
        return shijuanMapper.deleteShijuanByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除试卷信息
     *
     * @param id 试卷主键
     * @return 结果
     */
    @Override
    public int deleteShijuanById(Long id)
    {
        return shijuanMapper.deleteShijuanById(id);
    }


}
