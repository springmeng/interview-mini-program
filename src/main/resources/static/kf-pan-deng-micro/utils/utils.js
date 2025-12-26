  //空值判断
  function isEmpty(str) {
    if (str == null || str == "" || str == "undefined") {
      return true;
    }
    return false;
  }

  function checkLogin(options = {}){
    var userId= wx.getStorageSync('userId');
    if(this.isEmpty(userId)){
      if (options.showModal === false) {
        // 直接跳转到登录页面，不显示弹窗
        wx.navigateTo({ url: '/pages/splash/splash', })
      } else {
        // 显示选择弹窗
        wx.showModal({
          title: '提示',
          content: '该功能需要登录才能使用，是否立即登录？',
          confirmText: '立即登录',
          cancelText: '暂不登录',
          success(res) {
            if (res.confirm) {
              wx.navigateTo({ url: '/pages/splash/splash', })
            } else {
              // 用户选择暂不登录，回到首页
              wx.switchTab({ url: '/pages/index/index' })
            }
          }
        })
      }
      return false;
    }
    return true;
  }
function toast(msg){
  wx.showToast({
    title: msg,
  })
}

/**
 * 处理图片URL，自动判断是否需要拼接域名
 * @param {string} imageUrl - 图片URL路径
 * @param {string} baseUrl - 基础域名，默认从uri.js获取
 * @returns {string} - 处理后的完整图片URL
 */
function formatImageUrl(imageUrl, baseUrl) {
  // 如果没有传入baseUrl，则使用默认的
  if (!baseUrl) {
    var uriUtil = require('./uri.js');
    baseUrl = uriUtil.BASE_URL;
  }
  
  // 如果图片URL为空，返回空字符串
  if (isEmpty(imageUrl)) {
    return '';
  }
  
  // 如果已经是完整的URL（以http或https开头），直接返回
  if (imageUrl.startsWith('http://') || imageUrl.startsWith('https://')) {
    return imageUrl;
  }
  
  // 如果是相对路径，拼接baseUrl
  // 确保路径以/开头
  var path = imageUrl;
  if (!path.startsWith('/')) {
    path = '/' + path;
  }
  
  return baseUrl + path;
}
  //询问
  function showModel(msg,call){
    wx.showModal({
      title: '提示',
      content: msg,
      success (res) {
        if (res.confirm) {
         call();
        } else if (res.cancel) {
        }
      }
    })
  }
  let stayTimeSecond6 =6
  let stayTimeSecond4 =4
  let pageSize=10
  module.exports = {
    isEmpty,
    showModel,
    toast,
    stayTimeSecond6,
    stayTimeSecond4,
    pageSize,
    checkLogin,
    formatImageUrl,
  }