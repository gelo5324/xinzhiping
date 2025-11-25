<template>
    <div class="body" v-if="loading" :class="{ isMobile: mobile }">
      <div class="herder" v-if="!mobile">
        <div class="text">{{title}}</div>
      </div>
  
       <div class="content">
            <One :list="topList" :loadingData="loadingData1" ></One>

          <Base :loadingData="loadingData" :leftList="leftList" @change="changePaga" :height="'57vh'">
            <div class="search">
              <div class="selectcon-body">

              <xmItem @change="xmItemChange" ref='xmItemRef' :all="true"></xmItem>
                  <div class="selectcon" @click.stop>
                                      <div class="name">截止日期</div>
                                        <el-date-picker
                                        v-model="pickerValue1"
                                         placeholder="请选择"
                                        size="default"
                                        
                                      @change="getList"
                                      /> 
                                  </div>
                                      <div class="selectcon" @click.stop>
                        <div class="name">应收年月</div>
                          <el-date-picker
                          v-model="pickerValue2"
                          disabled
                          type="monthrange"
                       start-placeholder="开始时间"
                          end-placeholder="结束时间"
                          size="default"
                        @change="getList"
                         /> 
                    </div>
              </div>
              <div class="selectcon-btn">
                        <el-button @click="reset" style="margin-left: auto">重置</el-button>
                        <ExportBtn :chart="chart" :disable="loadingData" :customRequest="customRequest" :excelName="title"></ExportBtn>
                      </div>
                </div>
          </Base>
       </div>
    </div>
  </template>
  
  <script setup>
  
  import router from '@/router'
  import { isMobile } from '@/utils/utils'
  import Base from "@/views/customPage/component/400/baseTable.vue"
  import { ref, onMounted, reactive } from 'vue'
  import { shareProxy } from '@/views/share/link/ShareProxy'
  import { getDataFilter } from '@/api/chart'
  import {filterData,formatNumber,formatNumber2,formatMonth,formatDate} from '@/views/customPage/utils'
  import yzxxqsJsonYuan  from "@/views/customPage/json/400/yzxxqs.json";
  import One from "./component/khhxbb/one.vue"
  import cookie from 'js-cookie'


  import xmItem from "./component/wyfsjkb/xmItem.vue"
  import { service ,cancelMap} from '@/config/axios/service'
  import ExportBtn from "@/views/customPage/component/400/export.vue"

  import { req,n,n2 } from './component/wyfsjkb/req'

  const chart=ref(null);

  const yzxxqsJson=JSON.parse(JSON.stringify(yzxxqsJsonYuan))
  const title='物业费数据报表'
  const loading = ref(false)
  const loadingData = ref(false)
  const loadingData1 = ref(false)

  const mobile = ref(isMobile())


  const phone=ref('');
  const card=ref('');
  const name=ref('');
  const xiangmu=ref([]);
  const optionsXm=ref([
    // { value: '1',label: '项目1'},
    // { value: '2',label: '项目2'},
    // { value: '3',label: '项目3'},
])
let date=new Date()
const pickerValue1= ref(date);
const pickerValue2= ref([new Date(date.getFullYear(),0), new Date(date.getFullYear(),11)]);

const topList=reactive([
  {name:"收费合计",num:"0",suffix:"万元",color:"#1A9FFF"},
  {name:"累计当期完成",num:"0",suffix:"万元",color:"#46C648"},
  {name:"当期饱和完成率",num:"0",suffix:"%",color:"#46C648"},
  {name:"累计清欠完成",num:"0",suffix:"万元",color:"#46C648"},
  {name:"清欠饱和完成率",num:"0",suffix:"%",color:"#46C648"},
])

const xmItemRef=ref(null);
const xmItemChange = (newValue) => {
    xiangmu.value = newValue;
    getList();
  }

const dataFilterTable=(e)=>{
       return e;
}
  let leftList=reactive({
    paginationDisalbe:false,
      headerKey:"key",
      formatter:{
        'yzxm-wsll':dataFilterTable,
        'xb-wsll':dataFilterTable,
        'sjh-wsll':dataFilterTable,
        'sfzh-wsll':dataFilterTable,
        'yhdj-wsll':dataFilterTable,
        'fcxz-wsll':dataFilterTable,
        'fwzt-wsll':dataFilterTable,
        'xyd-wsll':dataFilterTable,
      },
      header:[
            {"key": "cityCompany", "name": "城市公司" },
            // {"key": "projectRegion", "name": "大区" },
            {"key": "projectName", "name": "项目" },
            {"key": "totalCharges", "name": "收费合计(0元)" },
            {"key": "todayTotalCharges", "name": "截止日当日完成(0元)" },
            {"key": "dangqi", "name": "当期" ,
              children:[
                {"key": "currentAccrued", "name": "累计当期应收(0元)" },
                {"key": "currentReceived", "name": "累计当期完成(0元)" },
                {"key": "currentSaturationRate", "name": "当期饱和完成率(0%)" },
                {"key": "currentAssess", "name": "累计考核(0元)" },
                {"key": "currentOperationalMetricsRate", "name": "运营指标完成率(0%)" },
                {"key": "currentOperationalMetricsDifference", "name": "运营指标差额(0元)" },
                {"key": "currentTodayTotalCharges", "name": "截止当日完成(0元)" },
              ]
            },   
             {"key": "qq", "name": "清欠" ,
              children:[
                {"key": "clearAccrued", "name": "累计清欠(0元)" },
                {"key": "clearReceived", "name": "累计清欠完成(0元)" },
                {"key": "clearSaturationRate", "name": "清欠饱和完成率(0%)" },
                {"key": "clearAssess", "name": "累计考核(0元)" },
                {"key": "clearOperationalMetricsRate", "name": "运营指标完成率(0%)" },
                {"key": "clearOperationalMetricsDifference", "name": "运营指标差额(0元)" },
                {"key": "clearTodayTotalCharges", "name": "截止当日完成(0元)" },
              ]
            },
            {"key": "xmfzr", "name": "项目负责人" },

      ],
      total:null,
      list:[
        // {xm:"心愿1",mk:"安全",xxclBsu:10,xxclCls:20,xxclXxcll:30},
        // {xm:"心愿2",mk:"安全",xxclBsu:10,xxclCls:20,xxclXxcll:30},
        // {xm:"心愿3",mk:"安全",xxclBsu:10,xxclCls:20,xxclXxcll:30},
        // {xm:"心愿4",mk:"安全",xxclBsu:10,xxclCls:20,xxclXxcll:30},
        // {xm:"心愿5",mk:"安全",xxclBsu:10,xxclCls:20,xxclXxcll:30},
      ]
     }
  )
  let _pageSize=20,_currentPage=1;
  const changePaga=({pageSize,currentPage,isInitial})=>{
    _pageSize = pageSize;
    _currentPage = currentPage;
    if (!isInitial) {
      getList();
    }
  }
  let raw,myHeaders;
   const customRequest=()=>{
      const token=  cookie.get('token')

       var myHeaders = new Headers();
myHeaders.append("Authorization", "Bearer "+token);
      myHeaders.append("Content-Type", "application/json");
var requestOptions = {
   method: 'POST',
   headers: myHeaders,
   body:  JSON.stringify(params),
   redirect: 'follow'
};

return fetch("xzp/api/bi/AssessmentMonth/importAssessmentMonthTable", requestOptions)
   .then(response => response.blob())

  }

  const reset=()=>{
    
    pickerValue1.value =date;
    pickerValue2.value = [new Date(date.getFullYear(),0), new Date(date.getFullYear(),11)];
    xmItemRef.value.reset();
    getList();
  }

  let isLoadData=false;
    let controller = new AbortController();;
    let controller2 = new AbortController();;

    function getMonthsInRange(startDate, endDate) {

    
    // 存储结果的数组
    const months = [];
    
    // 当前日期从开始日期开始
    let currentDate = new Date(startDate);
    
    // 循环直到当前日期超过结束日期
    while (currentDate <= endDate) {
        // 获取当前年月，格式化为 YYYY-MM
        const year = currentDate.getFullYear();
        const month = String(currentDate.getMonth() + 1).padStart(2, '0');
        months.push(`'${year}-${month}'`);
        
        // 移动到下一个月
        currentDate.setMonth(currentDate.getMonth() + 1);
    }
    
    // 拼接成字符串
    return months.join(',');
}
 let params;
  const getList=()=>{

     if(xiangmu.value.length === 0) return ElMessage.warning("请选择项目！")

        loadingData.value = true;
        loadingData1.value = true;

         params = {
           "payout_date": formatDate(pickerValue1.value),
        "last_month": formatMonth(pickerValue2.value[1]),
        "project_name_":xiangmu.value.map(e=>`'${e[2]}'`).join(','),
        cost_year_month_:getMonthsInRange(pickerValue2.value[0],pickerValue2.value[1]),
      }
      req({ key: 'property_board_table', params }).then(result => {
        console.log(result)
        result.data.forEach(e => {
          e.cityCompany = e['城市公司'];
          e.projectName = e['项目'];
          e.xmfzr = e['项目负责人'];
          e.currentReceived = e['当期-已收'];
          e.currentAccrued = e['当期-应收'];
          e.todayTotalCharges = e['截止当日完成'];
          e.currentAssess = e['当期-考核'];
          e.currentOperationalMetricsRate = e['当期-运营指标完成率'];
          e.currentOperationalMetricsDifference = e['当期-运营指标差额'];
          e.currentSaturationRate = e['当期-饱和完成率'];
          e.currentTodayTotalCharges = e['当期-截止当日完成'];
          e.totalCharges = e['收费合计'];
          e.clearReceived = e['清欠-已收'];
          e.clearAccrued = e['清欠-应收'];
          e.clearTodayTotalCharges = e['清欠-今日完成金额'];
          e.clearAssess = e['清欠-考核'];
          e.clearOperationalMetricsRate = e['清欠-运营指标完成率'];
          e.clearOperationalMetricsDifference = e['清欠-运营指标差额'];
          e.clearSaturationRate = e['清欠-饱和完成率'];

        })
        leftList.list = result.data;
                loadingData.value = false;

      })

      req({ key: 'property_board_table_header', params }).then(result => {
        console.log(result)
   
                loadingData1.value = false;
                    let data=result.data[0];
    topList[0].num=n(data['收费合计'])
    topList[1].num=n(data['当期-已收'])
    topList[2].num=(data['当期-饱和完成率'])
    topList[3].num=n(data['清欠-已收'])
    topList[4].num=(data['清欠-饱和完成率'])

    leftList.header[2].name=`收费合计(${data['收费合计']||0}元)`
    leftList.header[3].name=`截止日当日完成(${data['截止当日完成']||0}元)`
    leftList.header[4].children[0].name=`累计当期应收(${data['当期-应收']||0}元)`
    leftList.header[4].children[1].name=`累计当期完成(${data['当期-已收']||0}元)`
    leftList.header[4].children[2].name=`当期饱和完成率(${data['当期-饱和完成率']||0}%)`
    leftList.header[4].children[3].name=`累计考核(${data['当期-考核']||0}元)`
    leftList.header[4].children[4].name=`运营指标完成率(${data['当期-运营指标完成率']||0}%)`
    leftList.header[4].children[5].name=`运营指标差额(${data['当期-运营指标差额']||0}元)`
    leftList.header[4].children[6].name=`截止当日完成(${data['当期-截止当日完成']||0}元)`

       leftList.header[5].children[0].name=`累计清欠(${data['清欠-应收']||0}元)`
    leftList.header[5].children[1].name=`累计清欠完成(${data['清欠-已收']||0}元)`
    leftList.header[5].children[2].name=`当期饱和完成率(${data['清欠-饱和完成率']||0}%)`
    leftList.header[5].children[3].name=`累计考核(${data['清欠-考核']||0}元)`
    leftList.header[5].children[4].name=`运营指标完成率(${data['清欠-运营指标完成率']||0}%)`
    leftList.header[5].children[5].name=`运营指标差额(${data['清欠-运营指标差额']||0}元)`
    leftList.header[5].children[6].name=`截止当日完成(${data['清欠-今日完成金额']||0}元)`
      })

  
  }

  shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(e => {
    loading.value = true
  })
  window.addEventListener('resize', () => {
    let screenWidth = window.innerWidth
    let screenHeight = window.innerHeight
    if (isMobile()) {
    } else {
      const s = Math.min(screenWidth / 1920, screenHeight / 1080) // 选择较小的比例，以防止超出视口
      let rootFontSize = 10 * s
      document.documentElement.style.fontSize = rootFontSize + 'px'
    }
  })
  onMounted(async () => {
    document.title = title
    console.log('onMounted')
    if (isMobile()) {
      let screenWidth = window.innerWidth
      const s = screenWidth / 750 // 选择较小的比例，以防止超出视口
      document.documentElement.style.fontSize = 16 + 'px'
      let view = document.getElementById('viewport')
      view.content = `width=750, initial-scale=${s}, maximum-scale=${s}, minimum-scale=${s},user-scalable=no`
    }
    window.dispatchEvent(new Event('resize'))
    window.addEventListener('popstate', (event) => {
      location.reload();
    })
  })
  </script>
  
  <style lang="less">
  .ed-loading-mask {
    background: rgba(0, 0, 0, 0);
  }
  html,
  body,
  .body {
    background-color: rgba(236, 238, 248, 1);
    height: 100%;
  }
  @font-face {
    font-family: YouSheBiaoTiHei;
    src: url('./assets/YouSheBiaoTiHei-2.ttf');
  }
  .ed-cascader-panel{
      .ed-cascader-node{
      padding: 0 30px 0 20px;
      }
    }
    .ed-select-dropdown{
      max-width: 300px;
    }
  </style>
  <style lang="less" scoped>
  html,
  body,
  .body {
    background-color: rgba(236, 238, 248, 1);
  }
  .herder {
    width: 100%;
    height: 8rem;
    background: url('./assets/khhxbb/header.svg') no-repeat;
    background-size: 100% 100%;
    display: flex;
    justify-content: center;
    .text {
      width: 50rem;
      height: 5rem;
      font-family: YouSheBiaoTiHei;
      font-size: 4.2rem;
      font-weight: 400;
      color: white;
      text-align: center;
      // background: url('./assets/xsj/herderText.svg') no-repeat;
      // background-size: 100% 100%;
      // margin-top: 2.5rem;
    }
  }
  .body {
    position: relative;
    // background: url('./assets/xsj/bg.svg') no-repeat;
    background-size: 100% 100%;
    width: 100vw;
    height: 100vh;
  
  }
  .search {
    display: flex;
    gap: 2rem;
    margin-bottom: 2rem;
    justify-content: space-between;
  }
  .selectcon-body {
    display: flex;
    gap: 1rem;
    flex-wrap: wrap;

  }
  .selectcon-btn{
    display: flex;
    gap: 1rem;
  }
  .selectcon {
    display: flex;
    align-items: center;
    font-size: 14px;
    gap: 1rem;
    color: #000;
    .name {
      white-space: nowrap;
      // width: 7rem;
      // pointer-events: none;
    }
  }
  .content {
    display: flex;
    padding: 0 4rem 1.5rem 4rem;
    // gap: 2rem;
    margin-top: 2rem;
    flex-direction: column;
    .table{
      margin-top: 2rem;
    }
  }
  .isMobile {
    .content {
      margin-top: 0rem;
      padding:1rem 1rem 0;
      width: 100vw;
      .one{
        width: 100vw;
                  flex-wrap: wrap;
                  justify-self: center;
                  // gap: 0;

        :deep(.item){
          width: 30vw;
          .num{
            font-size: 2rem;
          }
          .name{
            font-size: 1.2rem;
          }
        }
      }
      .center{
        padding-bottom: 0;
        :deep(.selectcon-body){
          flex-wrap: wrap;
          gap: 1rem;
          .zhankai{
            position: absolute;
            right: 0;
            bottom: -.7rem;
          }
          .name{
            min-width: 60px;
          }
         
        }
        :deep(.ed-collapse-item__header){
            align-items:flex-end;
            height: auto;
          }
      }
  
    }
    
  }
  .info{
     position: fixed;
     top: 0;
     left: 0;
     background: rgba(0, 0, 0, .5);
     width: 100vw;
      height: 100vh;
      display: flex;
      justify-content: center;
      align-items: center;
      z-index: 10;
      :deep(.table){
        background: white;
      }
    }
  </style>