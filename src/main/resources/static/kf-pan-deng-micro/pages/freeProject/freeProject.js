var uriUtil = require('../../utils/uri.js');
var util = require('../../utils/utils.js');
var httpUtil = require('../../utils/http.js');

Page({
  data: {
    projectUrl: 'https://mp.weixin.qq.com/s/VAua4bxVbTudd93gFlUv9g', // 默认链接
    loading: true,
    error: false
  },
  
  onLoad: function (options) {
    this.loadProjectUrl();
  },

  /**
   * 加载项目链接
   */
  loadProjectUrl: function() {
    let that = this;
    
    httpUtil.postReq("/demo/tabbarLinkConfig/miniapp/config/free_project", {}, function(flag, res) {
      that.setData({ loading: false });
      
      if (flag && res.code === 0 && res.data && res.data.linkUrl) {
        that.setData({
          projectUrl: res.data.linkUrl
        });
      } else {
        console.warn('获取免费项目链接失败，使用默认链接');
        that.setData({
          error: true
        });
      }
    });
  },

  /**
   * 重新加载
   */
  retry: function() {
    this.setData({ 
      loading: true, 
      error: false 
    });
    this.loadProjectUrl();
  }
})