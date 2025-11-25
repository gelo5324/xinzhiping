<template>
    <div class="body" v-if="loading" :class="{ isMobile: mobile }">
      <div class="herder" v-if="!mobile">
        <div class="text">{{title}}</div>
      </div>
  
       <div class="content">
          <Base :loadingData="loadingData" :leftList="leftList" @change="changePaga">
            <div class="search">
              <div class="selectcon-body">

              <xmItem @change="xmItemChange" ref='xmItemRef'></xmItem>

              </div>
              <div class="selectcon-btn">
                        <el-button @click="reset" style="margin-left: auto">重置</el-button>
                        <ExportBtn :chart="chart" :disable="loadingData"></ExportBtn>
                      </div>
                </div>
          </Base>
       </div>
       <div class="info" v-if="info" @click="info=false">
          <Base :loadingData="loadingInfoData" :leftList="centerList" @click.stop  @change="changePaga2">
            <div class="search">
              <div class="selectcon-body">
            <ExportBtn :chart="chart" :disable="loadingInfoData" ></ExportBtn>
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
  import {filterData,formatNumber,formatNumber2} from '@/views/customPage/utils'
  import yzxxqsJsonYuan  from "@/views/customPage/json/400/yzxxqs.json";
  import tan1Json  from "@/views/customPage/json/400/yzxxqs/tan1.json";
  import tan2Json  from "@/views/customPage/json/400/yzxxqs/tan2.json";
  import tan3Json  from "@/views/customPage/json/400/yzxxqs/tan3.json";
  import tan4Json  from "@/views/customPage/json/400/yzxxqs/tan4.json";
  import tan5Json  from "@/views/customPage/json/400/yzxxqs/tan5.json";
  import tan6Json  from "@/views/customPage/json/400/yzxxqs/tan6.json";
  import tan7Json  from "@/views/customPage/json/400/yzxxqs/tan7.json";
  import tan8Json  from "@/views/customPage/json/400/yzxxqs/tan8.json";

  import xmItem from "../component/400/xmItem.vue"
  import { service ,cancelMap} from '@/config/axios/service'
  import ExportBtn from "@/views/customPage/component/400/export.vue"
  const chart=ref(null);

  const yzxxqsJson=JSON.parse(JSON.stringify(yzxxqsJsonYuan))
  const title='400-业主基本信息缺失表'
  const loading = ref(false)
  const loadingData = ref(true)
  const mobile = ref(isMobile())
  const loadingInfoData = ref(false)
  const info=ref(false)
  const centerList=reactive({
    indexDisalbe:false,
    paginationDisalbe:false,
    headerKey:"name",
    header:tan1Json.xAxis.map(e=>{
        return{
          key:e.dataeaseName,
          name:e.chartShowName||e.name,
        }
      }),
          list:[]

  })

  const phone=ref('');
  const card=ref('');
  const name=ref('');
  const xiangmu=ref([]);
  const optionsXm=ref([
    // { value: '1',label: '项目1'},
    // { value: '2',label: '项目2'},
    // { value: '3',label: '项目3'},
])
let infoJson={
  'yzxm-wwsl':tan1Json,
  'xb-wwsl':tan2Json,
  'sjh-wwsl':tan3Json,
  'sfzh-wwsl':tan4Json,
  'yhdj-wwsl':tan5Json,
  'fcxz-wwsl':tan6Json,
  'fwzt-wwsl':tan7Json,
  'xyd-wwsl':tan8Json,
}
const xmItemRef=ref(null);
const xmItemChange = (newValue) => {
    xiangmu.value = newValue;
    getList();
  }

const dataFilterTable=(e)=>{
       return e;
}
  let leftList=reactive({
    handleCellClick:(row, column, cell, event)=>{
  
  if(cell.style.cursor=='pointer') getCellList(row, column, cell, event);
},
  getCellStyle:({ row, column ,rowIndex,columnIndex}) => {
    const columnIndexs=[4,7,10,13,16,19,22,25]
    if ( columnIndexs.includes(columnIndex)
    &&row[column.property] > 0
  ) {
      
      return {
        color: '#409eff',
        cursor: 'pointer',
        'text-decoration': 'underline',
      }
    }
    
    return {}
  },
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
            {"key": "xmlc", "name": "项目名称" },
            {"key": "zhs", "name": "总户数" },
            {"key": "yzxm", "name": "业主姓名" ,
              children:[
                {"key": "yzxm-wsl", "name": "完善量" },
                {"key": "yzxm-wwsl", "name": "未完善量" },
                {"key": "yzxm-wsll", "name": "完善率" },
              ]
            },   
             {"key": "xb", "name": "性别" ,
              children:[
                {"key": "xb-wsl", "name": "完善量" },
                {"key": "xb-wwsl", "name": "未完善量" },
                {"key": "xb-wsll", "name": "完善率" },
              ]
            },
            {"key": "sjh", "name": "手机号" ,
              children:[
                {"key": "sjh-wsl", "name": "完善量" },
                {"key": "sjh-wwsl", "name": "未完善量" },
                {"key": "sjh-wsll", "name": "完善率" },
              ]
            },
            {"key": "sfzh", "name": "身份证号" ,
              children:[
                {"key": "sfzh-wsl", "name": "完善量" },
                {"key": "sfzh-wwsl", "name": "未完善量" },
                {"key": "sfzh-wsll", "name": "完善率" },
              ]
            },
            {"key": "xyd", "name": "信用度" ,
              children:[
                {"key": "xyd-wsl", "name": "完善量" },
                {"key": "xyd-wwsl", "name": "未完善量" },
                {"key": "xyd-wsll", "name": "完善率" },
              ]
            },
            {"key": "yhdj", "name": "用户等级" ,
              children:[
                {"key": "yhdj-wsl", "name": "完善量" },
                {"key": "yhdj-wwsl", "name": "未完善量" },
                {"key": "yhdj-wsll", "name": "完善率" },
              ]
            },
            {"key": "fcxz", "name": "房产性质" ,
              children:[
                {"key": "fcxz-wsl", "name": "完善量" },
                {"key": "fcxz-wwsl", "name": "未完善量" },
                {"key": "fcxz-wsll", "name": "完善率" },
              ]
            },
        
            {"key": "fwzt", "name": "房屋状态" ,
              children:[
                {"key": "fwzt-wsl", "name": "完善量" },
                {"key": "fwzt-wwsl", "name": "未完善量" },
                {"key": "fwzt-wsll", "name": "完善率" },
              ]
            },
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
  let _pageSize=100,_currentPage=1;
  const changePaga=({pageSize,currentPage,isInitial})=>{
    _pageSize = pageSize;
    _currentPage = currentPage;
    if (!isInitial) {
      getList();
    }
  }
  const reset=()=>{
    
    xiangmu.value = [];
    name.value = '';
    card.value = '';
    phone.value = '';
    xmItemRef.value.reset();
    getList();
  }
  const changePaga2=({pageSize,currentPage,isInitial})=>{
    _pageSize = pageSize;
    _currentPage = currentPage;
    if (!isInitial) {
      getList2();
    }
  }
  let reqJson2;
  const getList2=()=>{
    loadingInfoData.value = true
    reqJson2.chartExtRequest.pageSize=_pageSize
    reqJson2.chartExtRequest.goPage=_currentPage
    getDataFilter(reqJson2).then(res=>{
      
      loadingInfoData.value = false;

      chart.value=res;
        
        let dataObj= filterData(null, res)
        centerList.total=res.totalItems;

        console.log(dataObj)
      
        centerList.list=dataObj;
    })
  }
  const getCellList=(row, column, cell, event)=>{
    console.log(row, column, cell, event)
    info.value=true;
     reqJson2=infoJson[column.property];
     reqJson2.chartExtRequest.filter[0].value=[row.xmlc]
     centerList.list=[];

    getList2()
  }
  let isLoadData=false;
  const getList=()=>{
    yzxxqsJson.chartExtRequest.pageSize=_pageSize
    yzxxqsJson.chartExtRequest.goPage=_currentPage
    if(xiangmu.value.length) {
      yzxxqsJsonYuan.chartExtRequest.filter[0].value= [...new Set(xiangmu.value.map(e=>e[4]))];
      yzxxqsJson.chartExtRequest.filter=yzxxqsJsonYuan.chartExtRequest.filter;
    }else{
      yzxxqsJson.chartExtRequest.filter=[];
      return ElMessage.warning("请选择项目！")

    }
    loadingData.value = true

    if(isLoadData) {
     cancelMap['/chartData/getData']()
    }
    isLoadData=true;
    getDataFilter(yzxxqsJson).then(res=>{
      res.title=title;
      chart.value=res;

        leftList.total=res.totalItems;
        isLoadData=false;

        let dataObj= filterData({
    "xmlc": "项目名称",
    "zhs": "总户数",
    "yzxm-wsl": "业主姓名-完善量",
    "xb-wsl": "性别-完善量",
    "sjh-wsl": "手机号-完善量",
    "sfzh-wsl": "身份证号-完善量",
    "yhdj-wsl": "用户等级-完善量",
    "fcxz-wsl": "房产性质-完善量",
    "fwzt-wsl": "房屋状态-完善量",
    "yzxm-wwsl": "业主姓名-未完善量",
    "xb-wwsl": "性别-未完善量",
    "sjh-wwsl": "手机号-未完善量",
    "sfzh-wwsl": "身份证号-未完善量",
    "yhdj-wwsl": "用户等级-未完善量",
    "fcxz-wwsl": "房产性质-未完善量",
    "fwzt-wwsl": "房屋状态-未完善量",
    "yzxm-wsll": "业主姓名-完善率",
    "xb-wsll": "性别-完善率",
    "sjh-wsll": "手机号-完善率",
    "sfzh-wsll": "身份证号-完善率",
    "yhdj-wsll": "用户等级-完善率",
    "fcxz-wsll": "房产性质-完善率",
    "fwzt-wsll": "房屋状态-完善率",

    "xyd-wsl": "信用度-完善量",
    "xyd-wwsl": "信用度-未完善量",
    "xyd-wsll": "信用度-完善率"
}, res)
        console.log(dataObj)
        leftList.list=dataObj;
        loadingData.value = false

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
    src: url('../assets/YouSheBiaoTiHei-2.ttf');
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
    background: url('../assets/khhxbb/header.svg') no-repeat;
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
  }
  .isMobile {
    .content {
      margin-top: 0rem;
      padding:2rem 2rem 0;
      .one{
        width: 100%;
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