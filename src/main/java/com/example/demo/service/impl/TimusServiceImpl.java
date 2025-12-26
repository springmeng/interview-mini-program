package com.example.demo.service.impl;

import java.io.File;
import java.util.List;

import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.generator.util.GenUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.mapper.TimusMapper;
import com.example.demo.domain.Timus;
import com.example.demo.service.ITimusService;
import com.ruoyi.common.core.text.Convert;
import org.springframework.web.multipart.MultipartFile;

/**
 * 题库Service业务层处理
 *
 * @author heenlin
 * @date 2022-07-25
 */
@Service
public class TimusServiceImpl implements ITimusService
{
    private static final Logger log = LoggerFactory.getLogger(TimusServiceImpl.class);

    @Autowired
    private TimusMapper timusMapper;

    /**
     * 查询题库
     *
     * @param id 题库主键
     * @return 题库
     */
    @Override
    public Timus selectTimusById(String id)
    {
        return timusMapper.selectTimusById(id);
    }

    /**
     * 查询题库列表
     *
     * @param timus 题库
     * @return 题库
     */
    @Override
    public List<Timus> selectTimusList(Timus timus)
    {
        return timusMapper.selectTimusList(timus);
    }

    /**
     * 新增题库
     *
     * @param timus 题库
     * @return 结果
     */
    @Override
    public int insertTimus(Timus timus)
    {
        timus.setId(IdUtils.randomUUID());
        timus.setCreateTime(DateUtils.getNowDate());
        this.handTiMu(timus);
        return timusMapper.insertTimus(timus);
    }
    private void handTiMu(Timus tm){
        String answer="";
        if(answer.equals(tm.getAnswerA())){
            tm.setAnswerA(null);
        }
        if(answer.equals(tm.getAnswerB())){
            tm.setAnswerB(null);
        }
        if(answer.equals(tm.getAnswerC())){
            tm.setAnswerC(null);
        }
        if(answer.equals(tm.getAnswerD())){
            tm.setAnswerD(null);
        }
    }

    /**
     * 修改题库
     *
     * @param timus 题库
     * @return 结果
     */
    @Override
    public int updateTimus(Timus timus)
    {
        return timusMapper.updateTimus(timus);
    }

    /**
     * 批量删除题库
     *
     * @param ids 需要删除的题库主键
     * @return 结果
     */
    @Override
    public int deleteTimusByIds(String ids)
    {
        return timusMapper.deleteTimusByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除题库信息
     *
     * @param id 题库主键
     * @return 结果
     */
    @Override
    public int deleteTimusById(String id)
    {
        return timusMapper.deleteTimusById(id);
    }

    public void excelParse(MultipartFile file) throws Exception{
        log.info("开始解析Excel文件: {}", file.getOriginalFilename());

        ExcelReader reader = null;
        try {
            reader = ExcelUtil.getReader(file.getInputStream());
            // 读取所有数据，跳过第一行表头
            List<List<Object>> rows = reader.read(1);
            log.info("读取到 {} 行数据", rows.size());

            int successCount = 0;
            int failCount = 0;

            for (int i = 0; i < rows.size(); i++) {
                try {
                    List<Object> row = rows.get(i);
                    if (row == null || row.isEmpty()) {
                        log.warn("第 {} 行数据为空，跳过", i + 2);
                        continue;
                    }

                    Timus tm = getTimu(row);
                    timusMapper.insertTimus(tm);
                    successCount++;
                    log.debug("成功导入第 {} 行数据", i + 2);
                } catch (Exception e) {
                    failCount++;
                    log.error("导入第 {} 行数据失败: {}", i + 2, e.getMessage(), e);
                }
            }

            log.info("Excel导入完成，成功: {} 条，失败: {} 条", successCount, failCount);

            if (failCount > 0) {
                throw new RuntimeException(String.format("导入完成，成功 %d 条，失败 %d 条", successCount, failCount));
            }
        } finally {
            if (reader != null) {
                reader.close();
            }
        }
    }

    private Timus getTimu(List<Object> list){
        Timus tm=new Timus();
        tm.setId(IdUtils.randomUUID());
        tm.setCreateBy(ShiroUtils.getUserId()+"");
        tm.setCreateTime(DateUtils.getNowDate());

        // 添加数组越界保护和数据转换
        if(list.size() > 0 && !isEmptyObj(list.get(0))) {
            String languageType = convertToString(list.get(0));
            tm.setLanguageType(languageType);
        }
        if(list.size() > 1 && !isEmptyObj(list.get(1))) {
            String difficultType = convertToString(list.get(1));
            tm.setDifficultType(difficultType);
        }
        if(list.size() > 2 && !isEmptyObj(list.get(2))) {
            String tmType = convertToString(list.get(2));
            tm.setTmType(tmType);
        }
        if(list.size() > 3 && !isEmptyObj(list.get(3))) tm.setName(list.get(3).toString().trim());
        if(list.size() > 4 && !isEmptyObj(list.get(4))) tm.setOptionA(list.get(4).toString().trim());
        if(list.size() > 5 && !isEmptyObj(list.get(5))) tm.setOptionB(list.get(5).toString().trim());
        if(list.size() > 6 && !isEmptyObj(list.get(6))) tm.setOptionC(list.get(6).toString().trim());
        if(list.size() > 7 && !isEmptyObj(list.get(7))) tm.setOptionD(list.get(7).toString().trim());
        if(list.size() > 8 && !isEmptyObj(list.get(8))) {
            String answerA = convertToString(list.get(8));
            tm.setAnswerA("0".equals(answerA) ? "0" : null);
        }
        if(list.size() > 9 && !isEmptyObj(list.get(9))) {
            String answerB = convertToString(list.get(9));
            tm.setAnswerB("0".equals(answerB) ? "0" : null);
        }
        if(list.size() > 10 && !isEmptyObj(list.get(10))) {
            String answerC = convertToString(list.get(10));
            tm.setAnswerC("0".equals(answerC) ? "0" : null);
        }
        if(list.size() > 11 && !isEmptyObj(list.get(11))) {
            String answerD = convertToString(list.get(11));
            tm.setAnswerD("0".equals(answerD) ? "0" : null);
        }
        if(list.size() > 12 && !isEmptyObj(list.get(12))) tm.setAnalysis(list.get(12).toString().trim());

        return  tm;
    }

    /**
     * 将对象转换为字符串,去除小数点
     * 例如: 1.0 -> 1, 0.0 -> 0
     */
    private String convertToString(Object obj) {
        if (obj == null) {
            return "";
        }
        String str = obj.toString().trim();
        // 如果是数字类型,去除小数点后的0
        if (str.matches("\\d+\\.0+")) {
            return str.substring(0, str.indexOf('.'));
        }
        return str;
    }
    private boolean isEmptyObj(Object obj){
        if(obj == null){
            return true;
        }
        String str = obj.toString().trim();
        return str.isEmpty();
    }
}
