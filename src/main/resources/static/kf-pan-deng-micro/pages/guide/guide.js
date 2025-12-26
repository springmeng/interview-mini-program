let uriUtil = require('../../utils/uri.js');
let util = require('../../utils/utils.js');
let httpUtil = require('../../utils/http.js');
Page({
  data: {
    baseUrl: uriUtil.BASE_URL,
    stayTimeSecond: 5,
    isLogin:false,
  },

  /**
   * 获取完整的头像URL
   */
  getFullAvatarUrl: function(avatar) {
    if (!avatar) return '';
    
    // 如果已经是完整的URL（包含http或https），直接返回
    if (avatar.startsWith('http://') || avatar.startsWith('https://')) {
      return avatar;
    }
    
    // 如果是相对路径，拼接域名
    if (avatar.startsWith('/')) {
      return uriUtil.BASE_URL + avatar;
    }
    
    // 如果不是以/开头，也添加/
    return uriUtil.BASE_URL + '/' + avatar;
  },

  onShow: function () {
    let that = this;
    that.data.stayTimeSecond=5;
    that.setData({stayTimeSecond: that.data.stayTimeSecond});
    that.clockTime();
  },
  clickBack(){
    wx.switchTab({ url: '/pages/index/index', })
  },
  //定时器
  clockTime:function(){
    var that=this;
    var interval= setInterval(function(){
      that.data.stayTimeSecond--;
      if(that.data.stayTimeSecond<0){
        that.data.stayTimeSecond=0;
      }
      that.setData({stayTimeSecond: that.data.stayTimeSecond});
      if(that.data.stayTimeSecond==0){
        clearInterval(interval);
        that.navigateToIndex();
      }
    },1000);
  },

  adLoad() {
    this.data.stayTimeSecond = 0;
    this.getUserProfile();
  },
  adError(err) {
    this.data.stayTimeSecond = 3;
  },
  adClose() {
    this.data.stayTimeSecond = 3;
  },

  checkLogin: function () {
    let that = this;
    wx.login({
      success(res) {
        if (res.code) {
          let token = wx.getStorageSync('token');
          httpUtil.postReqSimple(uriUtil.interviewerAdd, {
            loginCode: res.code,
            token: token
          }, function (flag, res) {
            if (!flag) {
              that.requestLoginAgain();
              return;
            }
            let tokenBean = res.data['tokenBean'];
            let tokenBeanObj = JSON.parse(tokenBean);
            let id = tokenBeanObj['id'];
            let token = tokenBeanObj['token'];
            wx.setStorageSync('id', id);
            console.log(id);
            wx.setStorageSync('token', token);
            that.judgeJump();
          });
        } else {
          that.requestLoginAgain();
        }
      }
    })
  },
  //关闭
  clickColse(){
    this.navigateToIndex();
  },
  //首页
  navigateToIndex:function(){
    wx.switchTab({
      url: '../index/index'
    })
  },
  judgeJump: function () {
    let that = this;
    if (that.data.stayTimeSecond <= 3) {
      setTimeout(() => {
        that.data.stayTimeSecond++;
        that.judgeJump();
      }, 1000);
      return;
    }
    wx.switchTab({
      url: '../index/index'
    })
  },

  requestLoginAgain: function () {
    let that = this;
    wx.showModal({
      title: '网络请求有误',
      content: '网络请求有误，请检查您的网络配置',
      showCancel: false,
      confirmText: '再试一次',
      success: function (res) {
        that.checkLogin();
      }
    })
  },
  //===========================================
 
  getUserProfile(e) {
    var self = this;
    self.getMyUserProfile(function(user) {//获取用户信息
      //var openId="ozWANwe0jb2DiMPCrleXxApQuGWk";
      self.getOpenId().then(openId=>{
        wx.setStorageSync('openId', openId);
        self.registerWXUser(user,openId).then(userInfo=>{//用户注册
          // 保存微信真实用户信息
          userInfo.wxNickName = user.nickName;
          userInfo.wxAvatarUrl = user.avatarUrl;
          self.handLoginSuccess(userInfo,self);
        },msg=>{
          util.toast(msg);
        });
      });//获取openid
     
    });
  },

  getMyUserProfile(call) {
    var user=null;
    wx.getUserProfile({
      desc: '展示用户信息', // 声明获取用户个人信息后的用途，后续会展示在弹窗中，请谨慎填写
      success: (res) => {
        user = res.userInfo;
        call(user);
      }
    })
  },

 
//登录成功
handLoginSuccess(user, self) {
  // 处理头像URL，如果是相对路径则拼接域名
  if (user.avatar) {
    user.avatar = self.getFullAvatarUrl(user.avatar);
  }
  
  wx.setStorageSync("userId", user.userId);
  wx.setStorageSync('user', user);
  // 如果有微信用户信息，也保存到本地存储
  if(user.wxNickName) {
    wx.setStorageSync('wxNickName', user.wxNickName);
  }
  if(user.wxAvatarUrl) {
    wx.setStorageSync('wxAvatarUrl', user.wxAvatarUrl);
  }
  self.setData({ user: user });
  self.setData({ isLogin: true });
  wx.setStorageSync('isLogin', this.data.isLogin);
  wx.switchTab({ url: '/pages/index/index',})
},

//退出登录
clickOutLogin(){
  var self=this;
  wx.setStorageSync("userId", "");
  wx.setStorageSync('user', {userId:""});
  self.setData({ user: {} });
  self.setData({ isLogin: false });
  wx.setStorageSync('isLogin', this.data.isLogin);
},
isExistUser(openid) {
  return new Promise((resolve, reject) => {
    httpUtil.postReqAndShowLoading("/demo/wxuser/queryUserByOpenid",{ openid: openid },function(flag,res){
      if (res.code == 0) {
        resolve(res.data);
      } else {
        reject(res.msg);
      }
    });
  })
},
//登录
login: function (openid) {
  return new Promise((resolve, reject) => {
    app.request({ url: "/demo/wxuser/queryUserByOpenid", method: "post", data: { openid: openid } }).then(res => {
      if (res.code == 0) {
        resolve(res.data)
      } else {
        reject(res.msg);
      }
    });
  });

},
//注册用户
registerWXUser(user, openid) {
  let para = {
    loginName: openid,
    avatar: user.avatarUrl || "",
    userName: user.nickName || "",
    sex: user.gender || 0,
    deptId: 101,
    password: "123456",
    userType: "01",
  };
  return new Promise((resolve, reject) => {
      httpUtil.postReqAndShowLoading("/demo/wxuser/addUser",para,function(flag,res){
          if (res.code == 0) {
            resolve(res.data);
          } else {
            reject(res.msg);
          }
      })
  })
},

//获取openid
getOpenId() {
  var openid = wx.getStorageSync('openId') || null;
  if (!util.isEmpty(openid)) {
    return new Promise((resolve, reject) => {
      resolve(openid);
    });
  } else {
    return new Promise((resolve, reject) => {
      wx.login({
        success(res) {
          if (res.code) {
            let url = "/demo/wxuser/getOpenId";
            httpUtil.postReqSimple(url,{code:res.code},function(flag,res) {
              if (res.code == 0) {
                let result = JSON.parse(res.msg);
                let openId = result.openid;
                resolve(openId);
              } else {
                reject(res.msg);
              }
            })
          }
        }
      });
    });
  }
},

})