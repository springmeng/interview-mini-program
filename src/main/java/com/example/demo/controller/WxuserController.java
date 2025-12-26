package com.example.demo.controller;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSONObject;
import com.example.demo.domain.*;
import com.example.demo.utils.HttpUtil;
import com.example.demo.utils.JSONUtil;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.config.ServerConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDictData;
import com.ruoyi.common.core.domain.entity.SysDictType;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.framework.shiro.service.SysPasswordService;
import com.ruoyi.system.service.ISysDictDataService;
import com.ruoyi.system.service.ISysDictTypeService;
import com.ruoyi.system.mapper.SysUserMapper;
import io.swagger.annotations.ApiOperation;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.AlgorithmParameters;
import java.util.*;

/**
 * 微信用户Controller
 *
 * @author heenlin
 * @date 2022-06-05
 */
@Controller
@RequestMapping("/demo/wxuser")
public class WxuserController extends BaseController
{
    private String prefix = "demo/wxuser";
    
    @Value("${weixinpay.micro_app_id}")
    private String microAppId;
    
    @Value("${weixinpay.micro_app_secret}")
    private String microAppSecret;
    
    @Value("${ruoyi.profile:./upload}")
    private String uploadPath;

    @Autowired
    private SysUserMapper userMapper;
    @Autowired
    private SysPasswordService passwordService;
    @Autowired
    private ISysDictTypeService iSysDictTypeService;
    @Autowired
    private ISysDictDataService iSysDictDataService;
    @Autowired
    private RestTemplate restTemplate;
    private String GET_ACCESSTOKEN_URL = "https://api.weixin.qq.com/cgi-bin/token";
    @Autowired
    private ServerConfig serverConfig;
    private static final long MAX_IMAGE_SIZE = 2 * 1024 * 1024;

    @PostMapping("/queryUserByOpenid")
    @ResponseBody
    public AjaxResult queryUserByOpenid(String openid){
        //ozWANwe0jb2DiMPCrleXxApQuGWk
        SysUser sysUser = userMapper.selectUserByLoginName(openid);
        if(sysUser==null){
            sysUser=new SysUser();
        }
        return AjaxResult.success(sysUser);
    }

    @PostMapping("/addUser")
    @ResponseBody
    public AjaxResult addUser(SysUser user){

        if(user.getLoginName() == null || user.getLoginName().isEmpty()) {
            return AjaxResult.error("用户登录名不能为空");
        }

        //ozWANwe0jb2DiMPCrleXxApQuGWk
        SysUser sysUser = userMapper.selectUserByLoginName(user.getLoginName());
        if(sysUser==null){
            // 设置必要的用户信息
            user.setSalt(ShiroUtils.randomSalt());
            user.setPassword(this.passwordService.encryptPassword(user.getLoginName(), user.getPassword(), user.getSalt()));
            user.setCreateBy(user.getUserName() != null ? user.getUserName() : "微信用户");
            user.setCreateTime(new Date());
            user.setStatus("0"); // 设置用户状态为正常

            // 设置默认部门ID（小程序用户部门）
            if(user.getDeptId() == null) {
                user.setDeptId(101L); // 设置为默认部门ID
            }

            // 如果没有设置用户类型，默认为普通用户
            if(user.getUserType() == null || user.getUserType().isEmpty()) {
                user.setUserType("01");
            }

            // 插入用户
            int result = userMapper.insertUser(user);
            if(result > 0) {
                sysUser = user;
            } else {
                return AjaxResult.error("创建用户失败");
            }
        }
        return AjaxResult.success(sysUser);
    }

    @PostMapping("/getOpenId")
    @ResponseBody
    public AjaxResult getOpenId(String code){
        
        if(code == null || code.isEmpty()) {
            return AjaxResult.error("code不能为空");
        }
        
        if(microAppId == null || microAppId.isEmpty()) {
            return AjaxResult.error("微信小程序AppId配置错误");
        }
        
        if(microAppSecret == null || microAppSecret.isEmpty()) {
            return AjaxResult.error("微信小程序AppSecret配置错误");
        }
        
        String result = null;
        String url = "https://api.weixin.qq.com/sns/jscode2session?appid=" + microAppId + "&secret=" + microAppSecret + "&js_code=" + code + "&grant_type=authorization_code";
        
        try {
            result = HttpUtil.get(url);
            
            // 解析响应，检查是否有错误
            if(result != null) {
                if(result.contains("openid")) {
                } else if(result.contains("errcode")) {
                    return AjaxResult.error("微信接口调用失败：" + result);
                }
            } else {
                return AjaxResult.error("微信接口无响应");
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            return AjaxResult.error("调用微信接口异常：" + ex.getMessage());
        }
        return AjaxResult.success(result);
    }


    @GetMapping("/getcookie")
    @ResponseBody
    public String getcookie(HttpServletRequest request) {
        String cookieStr = null;
        HttpSession session = request.getSession();
        String id = session.getId();
        Cookie[] cookies = request.getCookies();
        Cookie[] var4 = cookies;
        int var5 = cookies.length;

        for(int var6 = 0; var6 < var5; ++var6) {
            Cookie cookie = var4[var6];
            String name = cookie.getName();
            String value = cookie.getValue();
            cookieStr = name + "=" + value;
        }

        return cookieStr;
    }

    @PostMapping("/getDictData")
    @ResponseBody
    public AjaxResult getDictData(){
        SysDictType sysDictData = iSysDictTypeService.selectDictTypeByType("user_dati_number");
        return AjaxResult.success(sysDictData);
    }

    @PostMapping("/getUserTypeDictData")
    @ResponseBody
    public AjaxResult getUserTypeDictData(){
        SysDictData sysDictData = new SysDictData();
        sysDictData.setDictType("sys_user_type");
        List<SysDictData> list = this.iSysDictDataService.selectDictDataList(sysDictData);
        return AjaxResult.success(list);
    }

    @PostMapping("/getUserInfo")
    @ResponseBody
    public AjaxResult getUserInfo(@RequestParam("userId") String userIdStr){

        if (userIdStr == null || userIdStr.trim().isEmpty() || "undefined".equals(userIdStr) || "null".equals(userIdStr)) {
            return AjaxResult.error("用户ID不能为空");
        }

        try {
            Long userId = Long.parseLong(userIdStr);
            SysUser sysUser = userMapper.selectUserById(userId);
            if (sysUser == null) {
                return AjaxResult.error("用户不存在");
            }

            return AjaxResult.success(sysUser);
        } catch (NumberFormatException e) {
            return AjaxResult.error("用户ID格式错误: " + userIdStr);
        }
    }
    public  String getAccessToken() {
        HttpRequest request = cn.hutool.http.HttpUtil.createGet(GET_ACCESSTOKEN_URL);
        request.form("grant_type", "client_credential");
        request.form("appid", microAppId);
        request.form("secret", microAppSecret);
        // 发送请求
        HttpResponse response = request.execute();
        System.out.println(response.body()+"------------------phone-----------------------------");
        AccessToken phoneInfo = JSONUtil.parseObject(response.body(), AccessToken.class);
        String token = phoneInfo.getAccess_token();
        return token;
    }
    public  String decryptPhoneNumber(String sessionKey, String encryptedData, String iv)
            throws Exception {

        byte[] sessionKeyBytes = Base64.getDecoder().decode(sessionKey) ;
        byte[] encryptedDataBytes = Base64.getDecoder().decode(encryptedData);
        byte[] ivBytes = Base64.getDecoder().decode(iv);

        SecretKeySpec keySpec = new SecretKeySpec(sessionKeyBytes, "AES");
        AlgorithmParameters params = AlgorithmParameters.getInstance("AES");
        params.init(new IvParameterSpec(ivBytes));

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, keySpec, params);

        byte[] resultBytes = cipher.doFinal(encryptedDataBytes);
        String resultJson = new String(resultBytes, StandardCharsets.UTF_8);

        // 验证数据
        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.readTree(resultJson);

        if (!node.get("watermark").get("appid").asText().equals(microAppId)) {
            throw new RuntimeException("APPID不匹配");
        }

        return node.get("purePhoneNumber").asText();
    }
    ;

    public   String getSessionKey(String code) throws Exception {
        String url = String.format(
                "https://api.weixin.qq.com/sns/jscode2session?appid=%s&secret=%s&js_code=%s&grant_type=authorization_code",
                microAppId, microAppSecret, code);

        CloseableHttpClient client = HttpClients.createDefault();
        HttpGet request = new HttpGet(url);

        try (CloseableHttpResponse response = client.execute(request)) {
            String json = EntityUtils.toString(response.getEntity());
            ObjectMapper mapper = new ObjectMapper();
            JsonNode node = mapper.readTree(json);

            if (node.has("errcode")) {
                throw new RuntimeException("微信接口错误: " + json);
            }

            return node.get("session_key").asText();
        }
    }
    @ApiOperation("获取用户手机号")
    @PostMapping("/getPhoneNumber")
    @ResponseBody
    public AjaxResult getPhoneNumber(@RequestParam("code") String code,
                                     @RequestParam("encryptedData") String encryptedData,
                                     @RequestParam("iv") String iv) {

        try {
            // 1. 获取session_key
            String sessionKey =  getSessionKey(code);

            // 2. 解密手机号
            String phoneNumber =  decryptPhoneNumber(
                    sessionKey,
                    encryptedData,
                    iv
            );

            return AjaxResult.success(phoneNumber)   ;
        } catch (Exception e) {
            throw new RuntimeException("解密失败: " + e.getMessage());
        }
    }


    @ResponseBody
    @PostMapping("/updateUserInfo")
    public AjaxResult updateUserInfo(@RequestParam("userId") String userId,
                                     @RequestParam("avatar") String avatar,
                                     @RequestParam("userName") String userName,
                                     @RequestParam("phonenumber") String phonenumber
                                     ) {
        SysUser sysUser = new SysUser();
        sysUser.setUserId(Long.parseLong(userId));
        sysUser.setAvatar(avatar);
        sysUser.setUserName(userName);
        sysUser.setPhonenumber(phonenumber);
        int i = userMapper.updateUser(sysUser);
        SysUser user = null;
        if(i==1){
            user = userMapper.selectUserById(Long.parseLong(userId));
        }
        return  AjaxResult.success(user) ;

    }

    @ResponseBody
    @PostMapping("/uploadAvatar")
    public AjaxResult uploadAvatar(MultipartFile file, String folderName) {
        try {
            String filePath = RuoYiConfig.getUploadPath();
            String fileName = FileUploadUtils.upload(filePath, file);
            return AjaxResult.success(fileName);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @ResponseBody
    @PostMapping("/uploadMarkImage")
    public JSONObject uploadMarkImage(@RequestParam(value = "editormd-image-file", required = true) MultipartFile file,HttpServletRequest request) {
        try {

            if (file.getSize() > MAX_IMAGE_SIZE) {
                throw new RuntimeException("图片大小不能超过2M");
            }

            String filePath = RuoYiConfig.getUploadPath();
            String fileName = FileUploadUtils.upload(filePath, file);
            String url = this.serverConfig.getUrl() + fileName;
            if (url != null && url.startsWith("http://")) {
                url =  url.replace("http://", "https://");
            }
            JSONObject res = new JSONObject();
            res.put("url", url);
            res.put("success", 1);
            res.put("message", "upload success!");
            //return AjaxResult.success(fileName);
            return res;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
