var uriUtils = require('./uri.js')
var header = {
    'Accept': 'application/json',
    'content-type': 'application/x-www-form-urlencoded',
    'cookie': 'JSESSIONID=' + wx.getStorageSync('token'),
}

function postReqSimple(url, data, cb) {
    postReq(url, data, cb, false);
}

function postReqAndShowLoading(url, data, cb) {
    postReq(url, data, cb, true);
}

function postReqJson(url, data, cb, showLoading = true) {
    if (showLoading) {
        wx.showLoading({
            title: '加载中...',
        })
    }
    
    var jsonHeader = {
        'Accept': 'application/json',
        'Content-Type': 'application/json',
        'cookie': 'JSESSIONID=' + wx.getStorageSync('token'),
    }
    
    wx.request({
        url: uriUtils.BASE_URL + url,
        header: jsonHeader,
        data: JSON.stringify(data),
        method: 'post',
        success: function (res) {
            if (res.data.code !== uriUtils.CODE_SUCCESS) {
                //登录超时
                if (res.data.code === uriUtils.CODE_LOGIN_TIME_OUT) {
                    //清空token
                    wx.removeStorageSync('token');
                    loginTimeOut();
                } else {
                    typeof cb == "function" && cb(false, res.data)
                }
            } else {
                typeof cb == "function" && cb(true, res.data)
            }
        },
        fail: function () {
            showErrModal();
            typeof cb == "function" && cb(false)
        },
        complete: function () {
            if (showLoading) {
                wx.hideLoading();
            }
        }
    })
}

function getReqAndShowLoading(url, data, cb) {
    getReq(url, data, cb, true);
}

function getReq(url, data, cb, showLoading = true) {
    if (showLoading) {
        wx.showLoading({
            title: '加载中...',
        })
    }
    
    // 将参数转换为查询字符串
    let queryString = '';
    if (data && Object.keys(data).length > 0) {
        queryString = '?' + Object.keys(data).map(key => {
            return encodeURIComponent(key) + '=' + encodeURIComponent(data[key]);
        }).join('&');
    }
    
    wx.request({
        url: uriUtils.BASE_URL + url + queryString,
        header: {
            'Accept': 'application/json',
            'cookie': 'JSESSIONID=' + wx.getStorageSync('token'),
        },
        method: 'GET',
        success: function (res) {
            if (res.data.code !== uriUtils.CODE_SUCCESS) {
                //登录超时
                if (res.data.code === uriUtils.CODE_LOGIN_TIME_OUT) {
                    //清空token
                    wx.removeStorageSync('token');
                    loginTimeOut();
                } else {
                    typeof cb == "function" && cb(false, res.data)
                }
            } else {
                typeof cb == "function" && cb(true, res.data)
            }
        },
        fail: function () {
            showErrModal();
            typeof cb == "function" && cb(false)
        },
        complete: function () {
            if (showLoading) {
                wx.hideLoading();
            }
        }
    })
}

function postReqForPullDownOrLoadMore(url, data, cb, that, isPullDown) {
    if (isPullDown) {
        data['page'] = 1;
        postReq(url, data, function (flag, data) {
            cb(flag, data);
            if (flag) {
                //onGetDataOk(data.data, that);
                onGetDataOk(data, that);
            } else {
                onGetDataError(that);
            }
            onGetDataComplete(that);
        }, true);
    } else {
        //data['page'] = ++that.data.page;
        data['pageNum'] = ++that.data.page;
        postReq(url, data, function (flag, data) {
            cb(flag, data);
            if (flag) {
                //onGetDataOk(data.data, that);
                onGetDataOk(data, that);
            } else {
                onGetDataError(that);
            }
            onGetDataComplete(that);
        }, false);
    }

}

function postReq(url, data, cb, showLoading = true) {
    if (showLoading) {
        wx.showLoading({
            title: '加载中...',
        })
    }
    wx.request({
        url: uriUtils.BASE_URL + url,
        header: header,
        data: data,
        method: 'post',
        success: function (res) {
            if (res.data.code !== uriUtils.CODE_SUCCESS) {
                //登录超时
                if (res.data.code === uriUtils.CODE_LOGIN_TIME_OUT) {
                    //清空token
                    wx.removeStorageSync('token');
                    loginTimeOut();
                } else {
                    typeof cb == "function" && cb(false, res.data)
                }
            } else {
                typeof cb == "function" && cb(true, res.data)
            }
        },
        fail: function () {
            showErrModal();
            typeof cb == "function" && cb(false)
        },
        complete: function () {
            if (showLoading) {
                wx.hideLoading();
            }
        }
    })

}

function loginTimeOut() {
    wx.showModal({
        title: '登录超时',
        content: '登录超时，请重新登陆',
        showCancel: false,
        confirmText: '重新登陆',
        success: function (res) {
            wx.reLaunch({
                url: '../splash/splash',
            })
        }
    })
}

function showErrModal(content, title) {
    wx.showModal({
        title: title ? title : '网络错误',
        content: content ? content : '网络出错，请重试',
        showCancel: false
    })
}

function initPullDownRefresh(that) {
    wx.getSystemInfo({
        success: (res) => {
            that.setData({
                height: res.windowHeight,
                page: 1,
                limit: 15,
                triggered: true,
                loadingMore: false,
                requesting: false,
                predictHasMoreData: true //假设有更多数据
            })
            that.refresh(); //调用刷新数据
        }
    })
}

function onRefresh(that) {
    if (that.data.requesting) {
        that.setData({
            triggered: false,
            predictHasMoreData: false
        })
        return;
    }
    that.data.requesting = true;
    that.data.page = 1;
    that.getDataList(true);
}

function onScrollToLower(that) {
    if (!that.data.predictHasMoreData) {
        return;
    }
    if (that.data.requesting) {
        return;
    }
    that.data.requesting = true;
    //that.data.loadingMore = true;
    that.getDataList(false);
}

function onGetDataError(that) {
    //暂无更多数据
    that.setData({
        predictHasMoreData: false
    })
}
function onGetDataOk(data, that) {
  if (that.data.loadingMore) {
      if (data.rows.length <= 0) {
          //暂无更多数据
          that.setData({
              predictHasMoreData: false
          })
      }
  } else {
      //下拉刷新，如果小于15条，则说明没有更多数据
        if (data==undefined ||data.rows.length < that.data.limit) {
          //暂无更多数据
          that.setData({
              predictHasMoreData: false
          })
      } else {
          that.setData({
              predictHasMoreData: true
          })
      }
  }
  that.data.requesting = false;
  that.data.loadingMore = false;
}
function onGetDataOk1(data, that) {
    if (that.data.loadingMore) {
        if (data.length <= 0) {
            //暂无更多数据
            that.setData({
                predictHasMoreData: false
            })
        }
    } else {
        //下拉刷新，如果小于15条，则说明没有更多数据
          if (data==undefined ||data.length < that.data.limit) {
            //暂无更多数据
            that.setData({
                predictHasMoreData: false
            })
        } else {
            that.setData({
                predictHasMoreData: true
            })
        }
    }
    that.data.requesting = false;
    that.data.loadingMore = false;
}

function onGetDataComplete(that) {
    that.data.requesting = false;
    that.data.loadingMore = false;
    that.setData({
        triggered: false
    })
}

module.exports = {
    postReq: postReq,
    postReqSimple: postReqSimple,
    postReqAndShowLoading: postReqAndShowLoading,
    postReqJson: postReqJson,
    getReq: getReq,
    getReqAndShowLoading: getReqAndShowLoading,
    showErrModal: showErrModal,

    postReqForPullDownOrLoadMore: postReqForPullDownOrLoadMore,
    initPullDownRefresh: initPullDownRefresh,
    onRefresh: onRefresh,
    onScrollToLower: onScrollToLower
}