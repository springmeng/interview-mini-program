var uriUtil = require('./uri.js');
function takePhoto(maxChooseCount, cb) {
  //拍照、从相册选择上传
  wx.chooseImage({
    count: maxChooseCount, //这个是上传的最大数量，默认为9
    sizeType: ['compressed'], //这个可以理解为上传的图片质量类型（官方给的），虽然没什么卵用，要不然还要我们自己写压缩做什么
    sourceType: ['album', 'camera'], //这个是图片来源，相册或者相机
    success: function (res) {
      var tempFilePaths = res.tempFilePaths //这个是选择后返回的图片列表
      if (tempFilePaths && tempFilePaths.length > 0) {
        typeof cb === "function" && cb(tempFilePaths)
      }
    }
  });
}


function deleteImage(imageList, index, cb) {
  wx.showModal({
    title: '删除图片',
    content: '您确定要删除该图片么',
    cancelText: '取消',
    cancelColor: '#c1c1c1',
    confirmText: '删除',
    confirmColor: '#f40',
    success(res) {
      if (res.confirm) {
        imageList.splice(index, 1);
        typeof cb === "function" && cb(true);
      }
    }
  })
}

function showImgs(imageList, index, that) {
  var utilsHelper = require('./utils.js');
  let urls = [];
  for (let i = 0; i < imageList.length; i++) {
    let imgItem = imageList[i];
    if (imgItem['type'] === 'remote') {
      urls.push(utilsHelper.formatImageUrl(imgItem['path']));
    }
  }
  wx.previewImage({
    urls: urls,
    current: utilsHelper.formatImageUrl(imageList[index]['path'] || imageList[index]),
  })
}

function chooseImageAndDeal(that, e) {
  let field = e.currentTarget.dataset.field;
  let maxchoosecount = e.currentTarget.dataset.maxchoosecount;

  let imageList = that.data[field];
  if (imageList.length > maxchoosecount) {
    wx.showModal({
      title: '提示',
      content: '最多可上传' + maxchoosecount + '张图片哦'
    })
    return;
  }
  let leftCount = maxchoosecount - imageList.length + 1;
  getNetImgUrl(leftCount, function (netImgUrlArr) {
    //倒数第二个位置追加
    for (let i = 0; i < netImgUrlArr.length; i++) {
      imageList.splice(imageList.length - 1, 0, netImgUrlArr[i])
    }
    let obj = {};
    obj[field] = imageList;
    that.setData(obj)
    wx.hideLoading();
  });
}

function getNetImgUrl(maxChooseCount, cb) {
  takePhoto(maxChooseCount, function (tempFilePaths) {
    //上传获取网络路径
    wx.showLoading({
      title: '正在上传...',
    })
    uploadImage(tempFilePaths, cb);
  });
}

function uploadImage(localImageArr, cb, newArr) {
  let localImgUrl;
  if (localImageArr.length > 0) {
    localImgUrl = localImageArr.shift();
  } else {
    //将列表返回
    return typeof cb === "function" && cb(newArr)
  }
  if (!newArr) {
    newArr = new Array();
  }
  wx.uploadFile({
    url: uriUtil.BASE_URL + uriUtil.UPLOAD_FILE,
    filePath: localImgUrl,
    name: 'files',
    success(res) {
      let data = JSON.parse(res.data);
      if (data.state === 'SUCCESS') {
        let netImageUrl = {
          type: 'remote',
          path: data['url']
        };
        newArr.push(netImageUrl)
      } else if (localImageArr.length <= 0) {
        wx.showModal({
          title: '文件上传失败',
          content: data.state
        })
      }
    },
    complete: function () {
      uploadImage(localImageArr, cb, newArr)
    }
  })
}
module.exports = {
  chooseImageAndDeal: chooseImageAndDeal,
  getNetImgUrl: getNetImgUrl,
  deleteImage: deleteImage,
  showImgs: showImgs,
}