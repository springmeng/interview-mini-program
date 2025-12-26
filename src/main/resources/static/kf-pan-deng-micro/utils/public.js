let weeks = ["周日", "周一", "周二", "周三", "周四", "周五", "周六"];
let getQueryString = function (url, name) {
    var reg = new RegExp('(^|&|/?)' + name + '=([^&|/?]*)(&|/?|$)', 'i')
    var r = url.substr(1).match(reg)
    if (r != null) {
        return r[2]
    }
    return null;
}

/**
 * 对象的深层拷贝
 */
function deepCopy(obj) {
    if (typeof obj != 'object') {
        return obj;
    }
    var newobj = {};
    for (var attr in obj) {
        newobj[attr] = deepCopy(obj[attr]);
    }
    return newobj;
}

function getDateStrByTimeStamp(value) {
    var date = new Date(value);
    if (!date) {
        return '';
    }

    var day = date.getDate() > 9 ? date.getDate() : "0" + date.getDate();
    var month = (date.getMonth() + 1) > 9 ? (date.getMonth() + 1) : "0" +
        (date.getMonth() + 1);
    var hor = date.getHours() > 9 ? date.getHours() : '0' + date.getHours();
    var min = date.getMinutes() > 9 ? date.getMinutes() : '0' + date.getMinutes();
    var sec = date.getSeconds() > 9 ? date.getSeconds() : '0' + date.getSeconds();
    return date.getFullYear() + '-' + month + '-' + day + " " + hor + ":" + min + ":" + sec;
}


function getDateStrWithoutYearByTimeStamp(value) {
    var date = new Date(value);
    if (!date) {
        return '';
    }

    var day = date.getDate() > 9 ? date.getDate() : "0" + date.getDate();
    var month = (date.getMonth() + 1) > 9 ? (date.getMonth() + 1) : "0" +
        (date.getMonth() + 1);
    var hor = date.getHours() > 9 ? date.getHours() : '0' + date.getHours();
    var min = date.getMinutes() > 9 ? date.getMinutes() : '0' + date.getMinutes();
    var sec = date.getSeconds() > 9 ? date.getSeconds() : '0' + date.getSeconds();
    return month + '月' + day + "日" + hor + "时" + min + "分";
}

function getDateTimeInfo(value) {
    var date = new Date(value);
    if (!date) {
        return '';
    }
    let weekIndex = date.getDay();
    var week = weeks[weekIndex];
    var day = date.getDate() > 9 ? date.getDate() : "0" + date.getDate();
    var month = (date.getMonth() + 1) > 9 ? (date.getMonth() + 1) : "0" +
        (date.getMonth() + 1);
    var hour = date.getHours() > 9 ? date.getHours() : '0' + date.getHours();
    var minute = date.getMinutes() > 9 ? date.getMinutes() : '0' + date.getMinutes();
    var second = date.getSeconds() > 9 ? date.getSeconds() : '0' + date.getSeconds();
    return {
        year: date.getFullYear(),
        month: month,
        day: day,
        hour: hour,
        minute: minute,
        second: second,
        week: week
    };
}

/**
 * 计算剩余的时间
 * @param {*} leftTime
 */
function getLeftTimeInfo(leftTime) {
    //计算出相差天数
    var days = Math.floor(leftTime / (24 * 3600 * 1000))

    //计算出小时数
    var leave1 = leftTime % (24 * 3600 * 1000) //计算天数后剩余的毫秒数
    var hours = Math.floor(leave1 / (3600 * 1000))

    //计算相差分钟数
    var leave2 = leave1 % (3600 * 1000) //计算小时数后剩余的毫秒数
    var minutes = Math.floor(leave2 / (60 * 1000))

    //计算相差秒数
    var leave3 = leave2 % (60 * 1000) //计算分钟数后剩余的毫秒数
    var seconds = Math.round(leave3 / 1000)
    //格式化时间
    days = days > 9 ? days : "0" + days;
    hours = hours > 9 ? hours : "0" + hours;
    minutes = minutes > 9 ? minutes : "0" + minutes;
    seconds = seconds > 9 ? seconds : "0" + seconds;
    return {
        days: days,
        hours: hours,
        minutes: minutes,
        seconds: seconds,
    };
}


/*
用途：将js字符串对象转换为js中的date对象
输入：
str：字符串日期 "2009-12-02 12:25:09";
返回：
js date日期对象
*/
function strToDate(str) {
    var tempStrs = str.split(" ");
    var dateStrs = tempStrs[0].split("-");
    var year = parseInt(dateStrs[0], 10);
    var month = parseInt(dateStrs[1], 10) - 1;
    var day = parseInt(dateStrs[2], 10);
    var timeStrs = tempStrs[1].split(":");
    var hour = parseInt(timeStrs[0], 10);
    var minute = parseInt(timeStrs[1], 10) - 1;
    var second = parseInt(timeStrs[2], 10);
    var date = new Date(year, month, day, hour, minute, second);
    return date;
}

function showTipError(msg) {
    wx.showModal({
        title: '提示',
        content: msg,
        showCancel: false
    })
}

function showTipSuccess(title, msg) {
    wx.showModal({
        title: title,
        content: msg,
        showCancel: false
    })
}

module.exports = {
    getQueryString: getQueryString,
    deepCopy: deepCopy,
    getDateStrByTimeStamp: getDateStrByTimeStamp,
    getDateStrWithoutYearByTimeStamp: getDateStrWithoutYearByTimeStamp,
    getDateTimeInfo: getDateTimeInfo,
    getLeftTimeInfo: getLeftTimeInfo,
    strToDate: strToDate,
    showTipError: showTipError,
    showTipSuccess: showTipSuccess
}