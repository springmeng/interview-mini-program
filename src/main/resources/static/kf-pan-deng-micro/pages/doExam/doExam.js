let uriUtil = require('../../utils/uri.js');
let httpUtil = require('../../utils/http.js');
let publicUtil = require('../../utils/public.js');
let mathUtil = require('../../utils/mathUtil.js');
let util = require('../../utils/utils.js');
let interstitialAd = null
Page({
    data: {
        baseUrl: uriUtil.BASE_URL,
        inter:'',//定时器
        stayTimeSecond: util.stayTimeSecond4,//停留时间
        bar:1,//进度条
        averageBar:0,//进度条平均每一份
        user: {},
        selectIndex:0,
        tmOrder:0,
        sjId:'',//试卷id
        tms:[],
        tm:{},
        answerAnalyseShow:false,
        examBtn:{
            up:'btnDefalutColor',
            next:'blueBackGround'
        },
        examInfo: {
            startTime: 0,
            leftTimeInfo: {
                hours: '00',
                minutes: '00',
                seconds: '00'
            },
        },
        user:{},
        chooses:{//多选
            A:false,
            B:false,
            C:false,
            D:false,
        }
    },
    onLoad: function (options) {
        let that = this;
        var user=wx.getStorageSync('user');
        this.setData({user:user});
        that.setData({sjId:options.id});
      // that.setData({sjId:109});
       var data={id:options.id};
          //显示试卷
        httpUtil.postReqAndShowLoading('/demo/shijuan/list',data,function(falg,res){
          if(res.code==0){
            var sj=res.rows[0];
            var index=util.isEmpty(sj.selectIndex)?0:sj.selectIndex;
            that.setData({selectIndex:index,tmOrder:Number(index)+1});
          }
          that.loadSjTm(function(){
            that.doNext();
        });

      });

        //计时器
        let examInfo = that.data.examInfo;
        examInfo.startTime = new Date();
        setInterval(function () {
            let consumed = mathUtil.accSub(new Date().getTime(), examInfo.startTime);
            examInfo.leftTimeInfo = publicUtil.getLeftTimeInfo(consumed);
            that.setData({examInfo: examInfo })
        }, 1000);
    },


    onShow: function () {
        let that = this;
        that.setData({stayTimeSecond:util.stayTimeSecond4});
        var isLogin= wx.getStorageSync('isLogin')||false;
       if(!isLogin){
            wx.navigateTo({ url: '/pages/splash/splash', })
       }else{
           var user=wx.getStorageSync('user');
           this.setData({user:user});
       }
    },

    clickNext:function(){
        var that=this;
        if(that.data.selectIndex==that.data.tms.length)return;
        that.data.selectIndex++;
        this.doNext();
    },
    //下一题
    doNext: function () {
        let that = this;
        this.clearChooseStatus();//清空多选状态
        if(that.data.selectIndex==that.data.tms.length)return;
        var tm=that.data.tms[that.data.selectIndex];
        that.handTm(tm);
        that.handExamBtnColor();
        that.answerAnalyseHide()
    },
    //上一题
    doUp: function () {
        let that = this;
        this.clearChooseStatus();//清空多选状态
        if(that.data.selectIndex==0)return;
        var index=that.data.selectIndex-1;
        this.setData({selectIndex:index})
        var tm=that.data.tms[index];
        that.handTm(tm);
        that.answerAnalyseHide();
        that.handExamBtnColor();
    },
    handTm:function(tm){
        var bar=((Number(this.data.selectIndex)+1)*this.data.averageBar)+'%';
        this.setData({tm:tm,selectIndex:this.data.selectIndex,bar:bar,tmOrder:Number(this.data.selectIndex)+1});
    },
    //设置按钮颜色
    handExamBtnColor:function(){
        if(this.data.selectIndex==0){//第一题
            this.setExamBtnColor('btnDefalutColor','blueBackGround');
        }else if((this.data.selectIndex+1)==this.data.tms.length){//最后一题
            this.setExamBtnColor('blueBackGround','btnDefalutColor');
        }else{
            this.setExamBtnColor('blueBackGround','blueBackGround');
        }
    },
    setExamBtnColor:function(upColor,nextColor){
        this.setData({"examBtn.up":upColor,"examBtn.next":nextColor});
    },

    getMyInfo: function () {
        var that = this;
        let id = wx.getStorageSync('id');
        httpUtil.postReqAndShowLoading(uriUtil.interviewerList, {
            id: id
        }, function (flag, res) {
            wx.stopPullDownRefresh();
            if (flag) {
                let dataList = res.data;
                let info = dataList[0];
                if (info['avatarUrl']) {
                    info['avatarUrl'] = that.data.baseUrl + info['avatarUrl'];
                }
                that.setData({
                    myInfo: info
                })
            }
        });
    },

    //******************多选******************************** */

    clearChooseStatus:function(params) {
        this.data.chooses.A=false;
        this.data.chooses.B=false;
        this.data.chooses.C=false;
        this.data.chooses.D=false;
        this.setData({chooses:this.data.chooses});
    },
    //多选
    changeCheckColor:function(e){
        if(!util.isEmpty(this.data.tm.isRight))return;//已做答,不能再作答
        var chooseOption= e.currentTarget.dataset.daan;
        if(chooseOption=="A"){
            this.data.chooses.A=!this.data.chooses.A;
        }
        if(chooseOption=="B"){
            this.data.chooses.B=!this.data.chooses.B;
         }
         if(chooseOption=="C"){
            this.data.chooses.C=!this.data.chooses.C;
         }
         if(chooseOption=="D"){
            this.data.chooses.D=!this.data.chooses.D;
         }
         this.setData({chooses:this.data.chooses});
    },

    //确认多选
    clickSureChoose:function(){
       if(!util.isEmpty(this.data.tm.isRight))return;//已做答,不能再作答
       this.handCheckDtAnswer();
       var dt=this.getCheckChooseAnswer();
       var answer=this.getCheckRightAnswer();
       var isRight=dt==answer?0:1;
       this.data.tm.isRight=isRight;
       this.data.tms[this.data.selectIndex]=this.data.tm;
       this.setData({tms:this.data.tms,tm:this.data.tm});
    },
    //多选答案记录
    handCheckDtAnswer:function() {
        if(this.data.chooses.A){
            this.data.tm.dtA=0;
        }
        if(this.data.chooses.B){
            this.data.tm.dtB=0;
        }
        if(this.data.chooses.C){
            this.data.tm.dtC=0;
        }
        if(this.data.chooses.D){
            this.data.tm.dtD=0;
        }
    },
    //获取用户作答
    getCheckChooseAnswer:function(){
        var dt="";
        if(this.data.chooses.A){
            dt+="A";
        }
        if(this.data.chooses.B){
            dt+="B";
        }
        if(this.data.chooses.C){
            dt+="C";
        }
        if(this.data.chooses.D){
            dt+="D";
        }
        return  dt;
    },
    //多选正确答案
    getCheckRightAnswer:function() {
        var tm=this.data.tm;
        var right='';
        if(tm.answerA==0&&tm.answerA!=''){
            right+="A";
        }
        if(tm.answerB==0&&tm.answerB!=''){
            right+="B";
        }
        if(tm.answerC==0&&tm.answerC!=''){
            right+="C";
        }
        if(tm.answerD==0&&tm.answerD!=''){
            right+="D";
        }
        return right;
    },
   //******************多选******************************** */
    //加载试卷题目
    loadSjTm:function(call){
        var self=this;
        httpUtil.postReqAndShowLoading('/demo/timu/tmList',{'searchValue':this.data.sjId},function(flag, res){
            if(res.code==0){
                var count=res.rows.length;
                var averageBar=100/count;
                self.setData({tms:res.rows,tm:res.rows[0],averageBar:averageBar});
              call()
            }
        });
    },
    //单选
    changeRadioColor:function(e){
       if(!util.isEmpty(this.data.tm.isRight)||this.data.tm.isRight=='0')return;//已做答,不能再作答
       var chooseOption= e.currentTarget.dataset.daan;
       this.handRecordDt(chooseOption);
       this.data.tm.isRight=this.handDtRight(chooseOption);
       this.data.tms[this.data.selectIndex]=this.data.tm;
       this.setData({tms:this.data.tms,tm:this.data.tm});

    },

    //判断答题正确？
    handDtRight:function(chooseOption){
        var isRight=1;
        if(chooseOption=="A"&&this.data.tm.answerA==0){
            isRight= 0;
        }
        if(chooseOption=="B"&&this.data.tm.answerB==0){
            isRight= 0;
         }
         if(chooseOption=="C"&& this.data.tm.answerC==0){
            isRight= 0;
         }
         if(chooseOption=="D"&&this.data.tm.answerD==0){
            isRight= 0;
         }
         return isRight;
    },

    //记录答题
    handRecordDt:function(chooseOption) {
        if(chooseOption=="A"){
            this.data.tm.dtA=0;
        }
        if(chooseOption=="B"){
            this.data.tm.dtB=0;
         }
         if(chooseOption=="C"){
            this.data.tm.dtC=0;
         }
         if(chooseOption=="D"){
            this.data.tm.dtD=0;
         }
    },

    //查看分析
    answerAnalyseShow:function(){
        this.setData({answerAnalyseShow:true});
    },
    //隐藏分析
    answerAnalyseHide:function(){
        this.setData({answerAnalyseShow:false});
    },


    submit:function(){
        var that=this;
         //插入广告
        // that.adLoad();
        var sjId=this.data.sjId;
        var tms=this.data.tms;
        var selectIndex=this.data.selectIndex;
        var tims=this.data.examInfo.leftTimeInfo;
        var ztTime=tims.hours+":"+tims.minutes+":"+tims.seconds;
        var totalScore=this.getTotalScore();
        var rightCount=this.getTotal(0);
        var errorCount=this.getTotal(1);
        var weiDa=this.data.tms.length-(rightCount+errorCount);
        var flag=weiDa==0?2:1//1暂停 2 完成
        var data={
            id:sjId,
            searchValue:JSON.stringify(tms),
            totalScore:totalScore,
            ztTime:ztTime,
            selectIndex:selectIndex,
            rightCount:rightCount,
            errorCount:errorCount,
            flag:flag,
        };
        httpUtil.postReqAndShowLoading('/demo/shijuan/submitSj',data,function(falg,res){
            if(res.code==0){
                wx.navigateTo({ url: '/pages/score/score?id='+that.data.sjId, })
                let vipNumber = wx.getStorageSync('vipNumber')
                vipNumber.number = parseInt(vipNumber.number) - parseInt(selectIndex)
                wx.setStorageSync('vipNumber',vipNumber)
            }
        });

    },

      /**
     * 启动定时器
     */
    startInter : function(call){
        var that = this;
        that.data.inter= setInterval(function () {
                that.data.stayTimeSecond--;
                wx.showToast({ title:'正在统计分数...', });
                if(that.data.stayTimeSecond==0){
                clearInterval(that.data.inter)
                call()
                }
            }, 1000);
    },

    //分数
    getTotalScore:function(){
        var tms=this.data.tms;
        var total=0;
        for(var i=0;i<tms.length;i++){
            var tm=tms[i]
            if(tm.isRight==0){
                total+=tm.timuScore;
            }
        }
        return total;
    },

    //获取答题数量
    getTotal:function(flag){
        var tms=this.data.tms;
        var total=0;
        for(var i=0;i<tms.length;i++){
            var tm=tms[i]
            if(tm.isRight==flag){
                total+=1;
            }
        }
        return total;
    }

})
