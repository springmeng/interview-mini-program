var uriUtil = require('../../utils/uri.js');
var util = require('../../utils/utils.js');
var httpUtil = require('../../utils/http.js');
var publicUtil = require('../../utils/public.js');
var app = getApp();
Page({
    data: {
        baseUrl: uriUtil.BASE_URL,
        isLogin: false,
        user: {userId: ''}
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

    onLoad: function (options) {
        // 页面加载时不做处理，等待onShow
    },

    onShow: function () {
        var that = this;
        var userId = wx.getStorageSync('userId') || "";

        if (util.isEmpty(userId)) {
            // 用户未登录，直接跳转到登录页面
            wx.navigateTo({ url: '/pages/splash/splash' })
            return;
        } else {
            var user = wx.getStorageSync('user');
            // 每次显示时重新获取最新的用户信息
            if (user && user.userId && user.userId !== '' && user.userId !== 'undefined') {
                let userUrl = "/demo/wxuser/getUserInfo"
                httpUtil.postReqSimple(userUrl, {
                    userId: user.userId
                }, function (flag, res) {
                    if (flag) {
                        let latestUser = res.data;
                        // 处理头像URL
                        if (latestUser.avatar) {
                            latestUser.avatar = that.getFullAvatarUrl(latestUser.avatar);
                        }

                        // 保留微信用户信息（作为备选显示）
                        var wxNickName = wx.getStorageSync('wxNickName');
                        var wxAvatarUrl = wx.getStorageSync('wxAvatarUrl');
                        if(wxNickName) {
                            latestUser.wxNickName = wxNickName;
                        }
                        if(wxAvatarUrl) {
                            latestUser.wxAvatarUrl = wxAvatarUrl;
                        }

                        // 更新本地缓存和页面数据
                        wx.setStorageSync('user', latestUser);
                        that.handLoginSuccess(latestUser);
                    } else {
                        // 如果API调用失败，使用缓存数据
                        var wxNickName = wx.getStorageSync('wxNickName');
                        var wxAvatarUrl = wx.getStorageSync('wxAvatarUrl');
                        if(wxNickName) {
                            user.wxNickName = wxNickName;
                        }
                        if(wxAvatarUrl) {
                            user.wxAvatarUrl = wxAvatarUrl;
                        }
                        that.handLoginSuccess(user);
                    }
                });
            } else {
                // 如果用户信息无效，跳转到登录页面
                console.warn('用户信息无效，跳转到登录页面');
                wx.navigateTo({ url: '/pages/splash/splash' });
                return;
            }
        }
    },

    /**
     * 登录成功处理
     */
    handLoginSuccess: function(user) {
        this.setData({
            isLogin: true,
            user: user
        })
    },

    /**
     * 获取用户信息
     */
    getUserProfile(e) {
        var self = this;
        self.getMyUserProfile(function(user) {
            if(user == null) return;
            let openId = self.getOpenId();
            self.isExistUser(openId).then(userParams => {
                if(userParams.userId == null){
                    self.registerWXUser(user, openId).then(flag => {
                        if(flag) {
                            self.handLoginSuccess(userParams);
                        }
                    })
                } else {
                    self.handLoginSuccess(userParams);
                }
            })
        });
    },

    /**
     * 获取微信用户信息
     */
    getMyUserProfile: function(callback) {
        wx.getUserProfile({
            desc: '用于完善用户资料',
            success: function (res) {
                var user = {
                    nickName: res.userInfo.nickName,
                    avatarUrl: res.userInfo.avatarUrl
                };
                wx.setStorageSync('wxNickName', user.nickName);
                wx.setStorageSync('wxAvatarUrl', user.avatarUrl);
                callback(user);
            },
            fail: function (res) {
                util.toast('获取用户信息失败');
                callback(null);
            }
        })
    },

    /**
     * 获取OpenID
     */
    getOpenId: function() {
        return wx.getStorageSync('openId') || "";
    },

    /**
     * 判断用户是否存在
     */
    isExistUser: function(openId) {
        return new Promise((resolve, reject) => {
            let url = "/demo/wxuser/getUserByOpenid";
            httpUtil.postReqSimple(url, {openId: openId}, function(flag, res) {
                if(flag && res.code == 0) {
                    var user = res.data;
                    if(user != null) {
                        wx.setStorageSync('user', user);
                        wx.setStorageSync('userId', user.userId);
                        resolve(user);
                    } else {
                        resolve({userId: null});
                    }
                } else {
                    resolve({userId: null});
                }
            });
        });
    },

    /**
     * 注册微信用户
     */
    registerWXUser: function(wxUser, openId) {
        return new Promise((resolve, reject) => {
            let url = "/demo/wxuser/register";
            let params = {
                nickName: wxUser.nickName,
                avatarUrl: wxUser.avatarUrl,
                openId: openId
            };
            httpUtil.postReqSimple(url, params, function(flag, res) {
                if(flag && res.code == 0) {
                    var user = res.data;
                    wx.setStorageSync('user', user);
                    wx.setStorageSync('userId', user.userId);
                    resolve(true);
                } else {
                    util.toast('注册失败');
                    resolve(false);
                }
            });
        });
    },

    /**
     * 退出登录
     */
    onLogout: function() {
        wx.showModal({
            title: '提示',
            content: '确定要退出登录吗？',
            success: function(res) {
                if (res.confirm) {
                    wx.clearStorageSync();
                    wx.reLaunch({
                        url: '/pages/splash/splash'
                    });
                }
            }
        });
    }
})
