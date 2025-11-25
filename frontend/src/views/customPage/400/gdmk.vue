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
              <div class="selectcon" @click.stop>
                        <div class="name">时间</div>
                        <el-date-picker
        v-model="pickerValue"
        type="daterange"
        start-placeholder="开始日期"
        end-placeholder="结束日期"
       @change="getList"
        style="width: 300px"
      />                      </div>
      </div>
      

            
      <div class="selectcon-btn">
                        <el-button @click="reset" style="margin-left: auto">重置</el-button>
                        <ExportBtn :chart="chart" :disable="loadingData" :customRequest="customRequest" :excelName="title"></ExportBtn>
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
  import yzxxqsJsonYuan  from "@/views/customPage/json/400/yzxxqs.json";
  import gdmkJson  from "@/views/customPage/json/400/gdmk.json";
  import xmItem from "../component/400/xmItem.vue"
  import axios from 'axios'
  import { service ,cancelMap} from '@/config/axios/service'
  import ExportBtn from "@/views/customPage/component/400/export.vue"
  import cookie from 'js-cookie'

  import informationDispose from "@/views/customPage/json/400/gdmk/informationDispose.json"
  import informationReport from "@/views/customPage/json/400/gdmk/informationReport.json"
  import onScheduleComplete from "@/views/customPage/json/400/gdmk/onScheduleComplete.json"
  import onScheduleShouldCompleted from "@/views/customPage/json/400/gdmk/onScheduleShouldCompleted.json"
  import overdueIssue from "@/views/customPage/json/400/gdmk/overdueIssue.json"
  import overduePreviousIssue from "@/views/customPage/json/400/gdmk/overduePreviousIssue.json"
  import satisfied from "@/views/customPage/json/400/gdmk/satisfied.json"
  import satisfiedDissatisfied from "@/views/customPage/json/400/gdmk/satisfiedDissatisfied.json"
  import satisfiedNotRated from "@/views/customPage/json/400/gdmk/satisfiedNotRated.json"
  import satisfiedReturn from "@/views/customPage/json/400/gdmk/satisfiedReturn.json"


  let infoJson={
    informationDispose,
    informationReport,
    onScheduleComplete,
    onScheduleShouldCompleted,
    overdueIssue,
    overduePreviousIssue,
    satisfied,
    satisfiedDissatisfied,
    satisfiedNotRated,
    satisfiedReturn
  }
  let infoJsonCopy=JSON.parse(JSON.stringify(infoJson));
  

  const chart=ref(null);
const filterDataCopy=JSON.parse(JSON.stringify(gdmkJson.chartExtRequest.filter));
  const title='400-工单模块'
  const loading = ref(false)
  const loadingData = ref(false)
  const loadingInfoData = ref(false)
  const info=ref(false)
  const centerList=reactive({
    indexDisalbe:false,
    paginationDisalbe:false,
    headerKey:"name",
    header:[],
          list:[]

  })
  let header1=[
            {"key": "projectRegion", "name": "项目名称" },
            {"key": "cityCompany1", "name": "模块" },
            {"key": "cityCompany", "name": "工单编号" },
            {"key": "projectRegion", "name": "工单内容" },
            {"key": "projectName", "name": "联系电话" },
            {"key": "moduleName", "name": "工单类型" },
            {"key": "moduleName1", "name": "工单状态" },
            {"key": "xxcl", "name": "一级类型名称" ,},
            {"key": "xxcl2", "name": "二级工单类型名称" ,},
            {"key": "newField2", "name": "制单时间" ,},
            {"key": "newField3", "name": "按期应完成时间" ,},
          ]
          let header2=[
            {"key": "projectRegion", "name": "项目名称" },
            {"key": "cityCompany1", "name": "模块" },
            {"key": "cityCompany", "name": "工单编号" },
            {"key": "projectRegion", "name": "工单内容" },
            {"key": "projectName", "name": "联系电话" },
            {"key": "moduleName", "name": "工单类型" },
            {"key": "moduleName1", "name": "工单状态" },
            {"key": "moduleName2", "name": "是否逾期" },
            {"key": "xxcl", "name": "一级类型名称" ,},
            {"key": "xxcl2", "name": "二级工单类型名称" ,},
            {"key": "newField2", "name": "制单时间" ,},
            {"key": "newField3", "name": "按期应完成时间" ,},

          ]
          let header3=[
            {"key": "projectRegion", "name": "项目名称" },
            {"key": "cityCompany1", "name": "模块" },
            {"key": "cityCompany", "name": "单据编号" },
            {"key": "projectRegion", "name": "单据内容" },
            {"key": "projectName", "name": "回访人" },
            {"key": "moduleName", "name": "回访时间" },
            {"key": "moduleName1", "name": "回访来源" },
            {"key": "moduleName2", "name": "回访满意度" },
            {"key": "xxcl", "name": "一级类型名称" ,},
            {"key": "xxcl2", "name": "二级工单类型名称" ,},
            {"key": "newField5", "name": "联系方式" ,},


          ]
          let header4=[
            {"key": "projectRegion", "name": "项目名称" },
            {"key": "cityCompany1", "name": "模块" },
            {"key": "cityCompany", "name": "工单编号" },
            {"key": "projectRegion", "name": "工单内容" },
            {"key": "projectName", "name": "联系电话" },
            {"key": "moduleName", "name": "工单类型" },
            {"key": "xxcl", "name": "一级类型名称" ,},
            {"key": "xxcl2", "name": "二级工单类型名称" ,},
            {"key": "newField2", "name": "制单时间" ,},
            {"key": "newField3", "name": "按期应完成时间" ,},
            {"key": "newField5", "name": "工单状态" ,},
          ]
  let infoHeaderJson={
    informationDispose:header1,
    informationReport:header1,
    onScheduleComplete:header2,
    onScheduleShouldCompleted:header2,
    overdueIssue:header4,
    overduePreviousIssue:header4,
    satisfied:header3,
    satisfiedDissatisfied:header3,
    satisfiedNotRated:header3,
    satisfiedReturn:header3
  }
  const mobile = ref(isMobile())

  const phone=ref('');
  const card=ref('');
  const name=ref('');
  const xiangmu=ref([]);

const { start, end } = getCurrentMonthFirstAndLastDay();
const pickerValue = ref([start, end]);
const xmItemRef=ref(null);
const xmItemChange = (newValue) => {
    xiangmu.value = newValue;
    getList();
  }
  const columnIndexs=[6,7,9,10,12,13,14,15,17,18]

const dataFilterTable=(e)=>{
  if(e=='-')return e
  return e+"%";  // if(e==0)return '-'
      //  return (e==null||e==undefined||e=='')?'':parseFloat((e*100).toFixed(1))+"%"
}
  let leftList=reactive({
    handleCellClick:(row, column, cell, event)=>{
       if(cell.style.cursor=='pointer') getCellList(row, column, cell, event);
      },
      getCellStyle:({ row, column ,rowIndex,columnIndex}) => {
        if ( columnIndexs.includes(columnIndex)&&row[column.property] > 0) {
          
          return {
            color: '#409eff',
            cursor: 'pointer',
            'text-decoration': 'underline',
          }
        }
        
        return {}
      },
      indexMethod:(index)=>{
     
          return index/6 + 1
        
      },
      headerKey:"key",
      indexDisalbe:false,
      paginationDisalbe:false,
      objectSpanMethod:({ row, column, rowIndex, columnIndex }) => {
        if (columnIndex === 0||columnIndex==1||columnIndex==2||columnIndex==3) {
          if (rowIndex % 6 === 0) {
            return {
              rowspan: 6,
              colspan: 1
            }
          } else {
            return {
              rowspan: 0,
              colspan: 0
            }
          }
        }
      },
    
      // formatter:{
      //   'informationDisposeRate':dataFilterTable,
      //   'onScheduleCompleteRate':dataFilterTable,
      //   'satisfiedRate':dataFilterTable,
      //   'overdueProcessingRate':dataFilterTable,
  
      // },
      header:[
            {"key": "regionalCompany", "name": "区域" },
            {"key": "cityCompany", "name": "城市" },
            {"key": "projectRegion", "name": "大区" },
            {"key": "projectName", "name": "项目" },
            {"key": "moduleName", "name": "模块" },
            {"key": "xxcl", "name": "信息处理" ,
              children:[
                {"key": "informationReport", "name": "报事数" },
                {"key": "informationDispose", "name": "处理数" },
                {"key": "informationDisposeRate", "name": "处理率" },
              ]
            },   
             {"key": "aqwc", "name": "按期完成" ,
              children:[
                {"key": "onScheduleShouldCompleted", "name": "应完成" },
                {"key": "onScheduleComplete", "name": "已完成" },
                {"key": "onScheduleCompleteRate", "name": "完成率" },
              ]
            },
            {"key": "hfmyd", "name": "回访满意度" ,
              children:[
                {"key": "satisfiedReturn", "name": "回访数" },
                {"key": "satisfiedNotRated", "name": "未评价" },
                {"key": "satisfiedDissatisfied", "name": "不满意" },
                {"key": "satisfied", "name": "满意数" },
                {"key": "satisfiedRate", "name": "回访满意度" },
              ]
            },
            {"key": "yqcl", "name": "逾期处理" ,
              children:[
                {"key": "overduePreviousIssue", "name": "上期末逾期量" },
                {"key": "overdueIssue", "name": "本期末逾期量" },
                {"key": "overdueChange", "name": "变化量" },
                {"key": "overdueProcessingRate", "name": "逾期处理率" },
              ]
            },
       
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
    
    xiangmu.value = [];
     pickerValue.value = [start, end];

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
        // leftList.total=res.totalItems;
        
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
    centerList.header=infoHeaderJson[column.property];
    let reqJsonCopy=JSON.parse(JSON.stringify(infoJsonCopy[column.property]));

    const startDate = formatDate(pickerValue.value[0])
    const endDate = formatDate(pickerValue.value[1])  
    let projects=[row.projectName];
    if(row.moduleName=='合计'||row.moduleName=='汇总'){
      projects=row.projects;
    }
    if(column.property=='overduePreviousIssue'||column.property=='overdueIssue'){
      reqJsonCopy.chartExtRequest.filter[0].value=[endDate]
    reqJsonCopy.chartExtRequest.filter[1].value=projects
    reqJsonCopy.chartExtRequest.filter[2].value=[row.moduleName]
    }else{
      reqJsonCopy.chartExtRequest.filter[0].value=[startDate]
    reqJsonCopy.chartExtRequest.filter[1].value=[endDate]
    reqJsonCopy.chartExtRequest.filter[3].value=projects
    reqJsonCopy.chartExtRequest.filter[4].value=[row.moduleName]
    }

    if(row.moduleName=='合计'||row.moduleName=='汇总')reqJsonCopy.chartExtRequest.filter.pop()
    reqJson2.chartExtRequest.filter=reqJsonCopy.chartExtRequest.filter;
    centerList.list=[];

    getList2()
  
  }
  let isLoadData=false;
  let controller = new AbortController();;
  const getList=({isExport}={})=>{
    const startDate = formatDate(pickerValue.value[0])
    const endDate = formatDate(pickerValue.value[1])  
    const projectNames= [...new Set(xiangmu.value.map(e=>e[4]))]


    if(!projectNames.length) return ElMessage.warning("请选择项目！")
    


    if(isLoadData) {
    //  cancelMap['/chartData/getData']()
    }
    isLoadData=true;
    const token=  cookie.get('token')

    var myHeaders = new Headers();
myHeaders.append("Authorization", "Bearer "+token);
myHeaders.append("Content-Type", "application/json");

var raw = JSON.stringify({
   "startTime": startDate,
   "endTime": endDate,
   "projectId": "3",
   "projectNameList": projectNames
});
if(controller){
  controller.abort();
  controller = new AbortController();
} 


var requestOptions = {
   method: 'POST',
   headers: myHeaders,
   body: raw,
   redirect: 'follow',
   signal: controller.signal 
};
 if(isExport){
  return new Promise((resolve, reject) => {
   
  fetch("xzp/api/bi/Module400/getWorkOrder400/export", requestOptions)
   .then(response =>{

    resolve(response.blob())
   })
  })
 }else{
  loadingData.value = true

  fetch("xzp/api/bi/Module400/getWorkOrder400", requestOptions)
   .then(response =>{

    response.json().then(res=>{

      res.data.forEach(e=>{
        
        if(e.moduleName=='合计'||e.moduleName=='汇总'){
          e.className='heji';
          if(e.projectName=='物管事业部'){
            e.projects=xmItemRef.value.getAll();
          }else if(e.projectName==e.regionalCompany){
            e.projects=xiangmu.value.filter(s=>s[1]==e.projectName).map(s=>s[4]);
            e.className='quyu';

          }else if(e.projectName==e.cityCompany){
            e.projects=xiangmu.value.filter(s=>s[2]==e.projectName).map(s=>s[4]);
            e.className='chengshi';
          }else if(e.projectName==e.projectRegion){
            e.projects=xiangmu.value.filter(s=>s[3]==e.projectName).map(s=>s[4]);
            e.className='daqu';
          }else{
            e.projects=[e.projectName];

          }
        }
      })
      leftList.list=res.data;
      loadingData.value = false
    })
   } )
   .catch(error => console.log('error', error))
    
 }


      
  
  }
  const customRequest=()=>{
    return getList({isExport:true})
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