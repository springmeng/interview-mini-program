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
    var userId = wx.getStorageSync('userId')||"";
    if (util.isEmpty(userId)) {
      this.setData({ isLogin: false })
      // 用户未登录，直接进入首页，不强制登录
      that.clockTime();
    } else {
      var user = wx.getStorageSync('user');
      this.handLoginSuccess(user, this);
      that.clockTime();
    }
  },
  clickBack(){
    wx.switchTab({ url: '/pages/index/index', })
  },
  //定时器
  clockTime:function(){
    var that=this;
    var interval= setInterval(function(){
      that.data.stayTimeSecond--;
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
            console.log(id);
            wx.setStorageSync('id', id);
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
    console.log(e);
    var self = this;
    self.getMyUserProfile(function(user) {//获取用户信息
      //var openId="ozWANwe0jb2DiMPCrleXxApQuGWk";
      self.getOpenId().then(openId=>{
        if (!openId || openId === '' || openId === 'undefined') {
          console.error('获取到的openId为空，登录失败');
          util.toast('获取用户登录信息失败，请重试');
          return;
        }
        wx.setStorageSync('openId', openId);
        self.registerWXUser(user,openId).then(userInfo=>{//用户注册
          // 保存微信真实用户信息
          userInfo.wxNickName = user.nickName;
          userInfo.wxAvatarUrl = user.avatarUrl;
          self.handLoginSuccess(userInfo,self);
        },msg=>{
          console.error('用户注册失败:', msg);
          util.toast(msg);
        });
      }).catch(error => {
        console.error('获取openId失败:', error);
        util.toast('获取用户登录信息失败，请重试');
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
  // 保存微信用户信息到本地存储
  if(user.wxNickName) {
    wx.setStorageSync('wxNickName', user.wxNickName);
  }
  if(user.wxAvatarUrl) {
    wx.setStorageSync('wxAvatarUrl', user.wxAvatarUrl);
  }
  
  let addDictUrl = "/demo/wxuser/getVipNumberAddDictData"
  httpUtil.postReqSimple(addDictUrl,{}, function (flag, res) {
    if (flag) {
      let vipNumberAddDictData = res.data;
      wx.setStorageSync('vipNumberAddDictData', vipNumberAddDictData)
  }
})
  let dictUrl = "/demo/wxuser/getUserTypeDictData"
  httpUtil.postReqSimple(dictUrl,{}, function (flag, res) {
    if (flag) {
      let userTypeDictData = res.data;
      wx.setStorageSync('userTypeDictData', userTypeDictData)
  }
})
// 验证userId有效性后再获取VIP信息
if (user && user.userId && user.userId !== '' && user.userId !== 'undefined') {
  let vipNumberUrl = "/demo/wxuser/getUserVipNumber"
  httpUtil.postReqSimple(vipNumberUrl,{
    userId: user.userId
  }, function (flag, res) {
    if (flag) {
      let vipNumber = res.data;
      wx.setStorageSync("vipNumber", vipNumber);
    }
  });
}
let userUrl = "/demo/wxuser/getUserInfo"
        // 验证userId有效性
        if (user && user.userId && user.userId !== '' && user.userId !== 'undefined') {
          httpUtil.postReqSimple(userUrl,{
            userId: user.userId
          }, function (flag, res) {
          if (flag) {
            let userInfo = res.data;
            
            // 处理头像URL，如果是相对路径则拼接域名
            if (userInfo.avatar) {
              userInfo.avatar = self.getFullAvatarUrl(userInfo.avatar);
            }
            
            // 保持微信用户信息
            if(user.wxNickName) {
              userInfo.wxNickName = user.wxNickName;
            }
            if(user.wxAvatarUrl) {
              userInfo.wxAvatarUrl = user.wxAvatarUrl;
            }
            wx.setStorageSync('user', userInfo);
            self.setData({ user: userInfo });
            wx.setStorageSync("userId", userInfo.userId);
            self.setData({ isLogin: true });
            wx.setStorageSync('isLogin', self.data.isLogin);
            
            // 检查用户信息是否完善
            if (!userInfo.userName || !userInfo.phonenumber || 
                userInfo.userName.trim() === '' || userInfo.phonenumber.trim() === '') {
              // 信息不完善，跳转到个人信息填写页面
              wx.navigateTo({
                url: '/pages/userProfileEdit/userProfileEdit'
              });
            } else {
              // 信息已完善，跳转到首页
              wx.switchTab({ url: '/pages/index/index',});
            }
          }
        });
        } else {
          console.error('用户信息无效，userId:', user ? user.userId : 'user对象为空');
          // 如果用户信息无效，直接跳转到首页，不获取详细信息
          wx.switchTab({ url: '/pages/index/index',});
        }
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
            httpUtil.postReqAndShowLoading(url,{code:res.code},function(flag,res) {
              
              if (res.code == 0) {
                let result = JSON.parse(res.msg);
                let openId = result.openid;
                
                // 保存到本地存储
                if (openId) {
                  wx.setStorageSync('openId', openId);
                }
                
                resolve(openId);
              } else {
                reject(res.msg);
              }
            })
          } else {
            console.error('wx.login失败');
            reject('微信登录失败');
          }
        },
        fail(error) {
          console.error('wx.login调用失败:', error);
          reject('微信登录调用失败');
        }
      });
    });
  }
},

})