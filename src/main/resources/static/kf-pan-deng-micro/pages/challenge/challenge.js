var uriUtil = require('../../utils/uri.js');
var httpUtil = require('../../utils/http.js');
var util = require('../../utils/utils.js');

Page({
  data: {
    sj: {
      language: {
        lastSelectedIndex: 0,
        dataList: []
      },
      count: {
        lastSelectedIndex: 0,
        dataList: []
      },
      difficulty: {
        lastSelectedIndex: 0,
        dataList: []
      },
      timuType: {
        lastSelectedIndex: 0,
        dataList: []
      },
      generateType: {
        lastSelectedIndex: 0,
        dataList: []
      }
    },
    user: {},
    userId: ''
  },

  onLoad: function (options) {
    let that = this;
    let user = wx.getStorageSync('user');
    that.setData({
      user: user,
      userId: user.userId
    });

    // 获取试卷参数
    httpUtil.postReqAndShowLoading('/demo/shijuan/sjParams', { remark: "app" }, function (flag, res) {
      if (res.code == 0) {
        that.data.sj.language.dataList = [];
        that.data.sj.count.dataList = [];
        that.data.sj.difficulty.dataList = [];
        that.data.sj.timuType.dataList = [];
        that.data.sj.generateType.dataList = [];
        var list = res.rows;
        for (var i = 0; i < list.length; i++) {
          var obj = list[i]
          if (obj.dictType == "language_type") {
            that.data.sj.language.dataList.push(obj);
          } else if (obj.dictType == "timu_count") {
            that.data.sj.count.dataList.push(obj);
          } else if (obj.dictType == "difficulty_type") {
            that.data.sj.difficulty.dataList.push(obj);
          } else if (obj.dictType == "timu_type") {
            that.data.sj.timuType.dataList.push(obj);
          } else if (obj.dictType == "generate_type") { //随机
            that.data.sj.generateType.dataList.push(obj);
          }
        }
        that.setData({ sj: that.data.sj });
      }
    })
  },

  // 选项点击事件
  onRadioItemClick: function (e) {
    let that = this;
    let value = e.currentTarget.dataset.value;
    let item = e.currentTarget.dataset.item;
    if (item == "language") {
      that.data.sj.language.lastSelectedIndex = value;
    } else if (item == "count") {
      that.data.sj.count.lastSelectedIndex = value;
    } else if (item == "difficulty") {
      that.data.sj.difficulty.lastSelectedIndex = value;
    } else if (item == "timuType") {
      that.data.sj.timuType.lastSelectedIndex = value;
    } else if (item == "generateType") { //随机
      that.data.sj.generateType.lastSelectedIndex = value;
    }
    that.setData({ sj: that.data.sj });
  },

  // 登录检查
  handLogin: function () {
    var userId = wx.getStorageSync('userId') || "";
    var flag = false;
    if (util.isEmpty(userId)) {
      this.setData({ isLogin: false })
      flag = false;
      wx.navigateTo({ url: '/pages/splash/splash', })
    } else {
      this.setData({ isLogin: true })
      this.setData({ userId: userId });
      flag = true;
    }
    return flag;
  },

  // 开始挑战
  startChallenge: function () {
    var that = this;
    if (!this.handLogin()) return; //没有登录
    if (util.isEmpty(that.data.userId)) {
      util.toast("用户id异常，无法生成试卷"); return;
    }

    // 获取实际的字典值而不是索引
    var languageValue = that.data.sj.language.dataList[that.data.sj.language.lastSelectedIndex].dictValue;
    var countValue = that.data.sj.count.dataList[that.data.sj.count.lastSelectedIndex].dictValue;
    var difficultyValue = that.data.sj.difficulty.dataList[that.data.sj.difficulty.lastSelectedIndex].dictValue;
    var timuTypeValue = that.data.sj.timuType.dataList[that.data.sj.timuType.lastSelectedIndex].dictValue;
    var generateTypeValue = that.data.sj.generateType.dataList[that.data.sj.generateType.lastSelectedIndex].dictValue;
    
    var tmType = that.data.sj.timuType.lastSelectedIndex == 2 ? '' : timuTypeValue;
    var obj = {
      userId: that.data.userId,
      name: that.data.user.userName,
      createBy: that.data.userId,
      language: languageValue,
      count: countValue,
      grade: difficultyValue,
      optionType: tmType,
      generateType: generateTypeValue,
    }
    httpUtil.postReqAndShowLoading('/demo/shijuan/add', obj, function (flag, res) {
      if (res.code == 0) {
        wx.navigateTo({ url: '../doExam/doExam?id=' + res.data });
      } else {
        util.toast(res.msg);
      }
    });
  }
})