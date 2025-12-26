var uriUtil = require('../../utils/uri.js');
var httpUtil = require('../../utils/http.js');
var publicUtil = require('../../utils/public.js');
var app = getApp();
Page({
    data: {
        baseUrl: uriUtil.BASE_URL,
        obj:{},
        user:{avatar:'',userName:''},
    },

    onLoad: function (options) {
        let that = this;
        var user=wx.getStorageSync('user')||{};
        that.setData({user:user});
        var data={id:options.id};
        httpUtil.postReqAndShowLoading('/demo/shijuan/list',data,function(falg,res){
          if(res.code==0){
            that.setData({obj:res.rows[0]});
          }
      });
    }, 
    //查看试卷
    clickViewSj:function(params) {
      wx.navigateTo({
        url: '/pages/sjTimu/sjTimu?id='+this.data.obj.id,
      })
    },
    onShow: function () {
        var that = this;
    },
    //继续答题
    clickContion:function(){
     wx.navigateTo({
       url: '/pages/doExam/doExam?id='+this.data.obj.id,
     })
    },
    //重新挑战
    clickRefresh:function(){
      // wx.switchTab({
      //   url: '/pages/index/index',
      // })
      wx.navigateTo({
        url: '/pages/challenge/challenge'
    });
    },  
})