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

              <!-- <div class="selectcon" @click.stop>
                        <div class="name">时间</div>
                        <el-date-picker
        v-model="pickerValue"
        type="daterange"
        start-placeholder="开始日期"
        end-placeholder="结束日期"
       @change="getList"
        style="width: 300px"
      />                      </div> -->
      
    </div>

            
      <div class="selectcon-btn">
                        <el-button @click="reset" style="margin-left: auto">重置</el-button>
                        <ExportBtn :chart="chart" :disable="loadingData"></ExportBtn>
                      </div>
                </div>
          </Base>
       </div>
       <div class="info" v-if="info" @click="info=false">
          <Base :loadingData="loadingInfoData" :leftList="centerList" @click.stop @change="changePaga2">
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
  import {filterData,formatNumber,formatNumber2,getCurrentMonthFirstAndLastDay,formatDate} from '@/views/customPage/utils'
  import reqJson  from "@/views/customPage/json/400/zghs.json";
  import tan1Json  from "@/views/customPage/json/400/zghs/tan1.json";
  import tan2Json  from "@/views/customPage/json/400/zghs/tan2.json";
  import tan3Json  from "@/views/customPage/json/400/zghs/tan3.json";
  import { service ,cancelMap} from '@/config/axios/service'
  import ExportBtn from "@/views/customPage/component/400/export.vue"
  import xmItem from "../component/400/xmItem.vue"

  const chart=ref(null);

  const title='400-在管户数'
  const loading = ref(false)
  const loadingData = ref(true)
  const mobile = ref(isMobile())

  const xiangmu=ref([]);
  const loadingInfoData = ref(false)
  const info=ref(false)
  const centerList=reactive({
    indexDisalbe:false,
    paginationDisalbe:false,
    headerKey:"name",
    header:[],
          list:[]

  })
  let infoJson={
  '在管业主':tan1Json,
  '在管户数':tan2Json,
  '在管住宅':tan3Json,
}

const { start, end } = getCurrentMonthFirstAndLastDay();
const pickerValue = ref([start, end]);
const xmItemRef=ref(null);

  let leftList=reactive({
    handleCellClick:(row, column, cell, event)=>{
  
  if(cell.style.cursor=='pointer') getCellList(row, column, cell, event);
},
  getCellStyle:({ row, column ,rowIndex,columnIndex}) => {
    const columnIndexs=[3,4,5]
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
      headerKey:"name",
      paginationDisalbe:false,
      itemWidth:'auto',
      header:
      [
      {key:'dqu',name:"项目所属大区"},
      {key:'xmmc',name:"项目名称"},
      {key:'zghs',name:"在管户数"},
        {key:'zmyz',name:"在管业主"},
        {key:'zghz',name:"在管住宅"},
        {key:'hjgs',name:"户均个数"},
    ],
        total:null,
      list:[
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
    
     pickerValue.value = [start, end];
     xiangmu.value = [];
     xmItemRef.value.reset();

    getList();
  }
  const xmItemChange = (newValue) => {
    xiangmu.value = newValue;
    getList();
  }
let reqJson2;
  const getCellList=(row, column, cell, event)=>{
    console.log(row, column, cell, event)
    info.value=true;
    reqJson2=infoJson[column.property];
    reqJson2.chartExtRequest.filter[0].value=[row['项目名称']]
    centerList.header=reqJson2.xAxis.map(e=>{
        return{
          key:e.dataeaseName,
          name:e.chartShowName||e.name,
        }
      })
      getList2()
  }
  const getList2=()=>{
    reqJson2.chartExtRequest.pageSize=_pageSize
    reqJson2.chartExtRequest.goPage=_currentPage
    centerList.list=[];
    loadingInfoData.value = true

    getDataFilter(reqJson2).then(res=>{
      loadingInfoData.value = false;

      chart.value=res;
        
        let dataObj= filterData(null, res)
        centerList.total=res.totalItems;

        console.log(dataObj)
      
        centerList.list=dataObj;
    })
  }
  const changePaga2=({pageSize,currentPage,isInitial})=>{
    _pageSize = pageSize;
    _currentPage = currentPage;
    if (!isInitial) {
      getList2();
    }
  }
  let isLoadData=false;
  const getList=()=>{
    loadingData.value = true

    const startDate = formatDate(pickerValue.value[0])
    const endDate = formatDate(pickerValue.value[1])  

    reqJson.chartExtRequest.pageSize=_pageSize
    reqJson.chartExtRequest.goPage=_currentPage

    if(xiangmu.value.length) {
      reqJson.chartExtRequest.filter[0].value= [...new Set(xiangmu.value.map(e=>e[4]))];
    }else{
      return ElMessage.warning("请选择项目！")

    }

    if(isLoadData) {
     cancelMap['/chartData/getData']()
    }
    isLoadData=true;
    getDataFilter(reqJson).then(res=>{
      res.title=title;
      chart.value=res;
      isLoadData=false;

        leftList.total=res.totalItems;
        
        let dataObj= filterData(null, res)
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
    background-color: white;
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