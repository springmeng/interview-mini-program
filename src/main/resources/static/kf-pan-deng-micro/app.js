App({
  globalData: {
    grade:{//答题次数
      youke:68,
    }
  },
  towxml: require('./towxml/index'),
})

! function () {
    var PageTmp = Page;
    Page = function (pageConfig) {
        let uid = wx.getStorageSync('id');
        // 设置全局默认分享
        pageConfig = Object.assign({
            onShareAppMessage: function () {
                return {
                    title: '来了，兄dei~，面试题干货！',
                    path: 'pages/splash/splash?uid=' + uid,
                    // imageUrl: '默认分享图片',
                };
            }
        }, pageConfig);
        PageTmp(pageConfig);
    };
}();

