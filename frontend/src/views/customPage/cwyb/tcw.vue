<template>
    <div class="body" v-if="loading" :class="{ isMobile: mobile }">
      <div class="herder" v-if="!mobile">
        <div class="text">{{title}}</div>
      </div>
  
       <div class="content">
          <Base :loadingData="loadingData" :leftList="leftList" @change="changePaga" height="70vh">
            <div class="search">
              <div class="selectcon-body">
              <xmItem @change="xmItemChange" ref='xmItemRef'></xmItem>
              <div class="selectcon" @click.stop>
                        <div class="name">截止日期</div>
                        <el-date-picker
        v-model="pickerValue"
        type="date"
        placeholder="截止日期"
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
  import {filterData,formatNumber,formatNumber2,getCurrentMonthFirstAndLastDay,formatDate} from '@/views/customPage/utils'
  import { ElMessage } from 'element-plus'
  import cookie from 'js-cookie'
  import reqJson  from "@/views/customPage/json/cwyb/cwyb-tcw.json";
  import xmItem from "../component/400/xmItem.vue"
  import { service ,cancelMap} from '@/config/axios/service'
  import ExportBtn from "@/views/customPage/component/400/export.vue"
  const chart=ref(null);

  const title='财务月报-停车卡'
  const loading = ref(false)
  const loadingData = ref(true)
  const loadingInfoData = ref(false)
  const info=ref(false)
  const mobile = ref(isMobile())




const pickerValue = ref(new Date());
const xmItemRef=ref(null);
const xiangmu=ref([]);

  const centerList=reactive({
    indexDisalbe:false,
    paginationDisalbe:false,
    headerKey:"name",
    header:reqJson.xAxis.map(e=>{
        return{
          key:e.dataeaseName,
          name:e.chartShowName||e.name,
        }
      }),
          list:[]
  })

  let leftList=reactive({
    handleCellClick:(row, column, cell, event)=>{
      if(column.property === '管理处名称') {
        showDetail(row);
      }
    },
    getCellStyle:({ row, column ,rowIndex,columnIndex}) => {
      if (column.property === '管理处名称') {
        return {
          color: '#409eff',
          cursor: 'pointer',
          'text-decoration': 'underline',
        }
      }
      return {}
    },
    headerKey:"name",
    paginationDisalbe:true,
    itemWidth:'auto',
    header:[
      { key: "管理处名称", name: "管理处名称" },
      { key: "totalCount", name: "车卡数量" },
      { key: "oweCount", name: "欠费车卡数量" },
      { key: "oweRate", name: "本月欠卡率" }
    ],
    total:null,
    list:[]
  })
  let _pageSize=100,_currentPage=1;
  const changePaga=({pageSize,currentPage,isInitial})=>{
    _pageSize = pageSize;
    _currentPage = currentPage;
    if (!isInitial) {
      getList();
    }
  }
  const changePaga2=({pageSize,currentPage,isInitial})=>{
    _pageSize = pageSize;
    _currentPage = currentPage;
    if (!isInitial) {
      getList2();
    }
  }
  const xmItemChange = (newValue) => {
    xiangmu.value = newValue;
    getList();
  }
  const reset=()=>{
    
     pickerValue.value = new Date();
    xiangmu.value = [];
    xmItemRef.value.reset();
    getList();
  }
  let isLoadData=false;
  const getList2=()=>{
    loadingInfoData.value = true
    reqJson.chartExtRequest.pageSize=_pageSize
    reqJson.chartExtRequest.goPage=_currentPage
    getDataFilter(reqJson).then(res=>{
      
      loadingInfoData.value = false;

      chart.value=res;
        
        let dataObj= filterData(null, res)
        centerList.total=res.totalItems;

        console.log(dataObj)
      
        centerList.list=dataObj;
    })
  }

  const showDetail=(row)=>{
    console.log(row);
    info.value=true;
    reqJson.chartExtRequest.filter[0].value=[row['项目名称']];
    centerList.list=[];
    getList2();
  }

  const getList = async (options = {}) => {
    const { isExport = false } = options
    
    try {
      if (!isExport) {
        loadingData.value = true
      }

      const endTime = formatDate(pickerValue.value)
      const projectNames = [...new Set(xiangmu.value.map(e => e[4]))]
      
      if (!projectNames.length) {
        if (!isExport) {
          loadingData.value = false
          ElMessage.warning("请选择项目！")
        }
        return
      }

      // 使用新的接口
      const token = cookie.get('token')
      const headers = {
        "Authorization": `Bearer ${token}`,
        "Content-Type": "application/json"
      }

      const requestBody = {
        "endTime": endTime,
        "projectNames": projectNames
      }

      const requestOptions = {
        method: 'POST',
        headers,
        body: JSON.stringify(requestBody),
        redirect: 'follow'
      }

      if (isExport) {
        return new Promise((resolve, reject) => {
          fetch("/xzp/api/bi/FinanceReport/parkingUnderCardSummary/export", requestOptions)
            .then(response => {
              if (!response.ok) {
                reject(new Error(`HTTP error! status: ${response.status}`))
                return
              }
              resolve(response.blob())
            })
            .catch(error => {
              reject(error)
            })
        })
      } else {
        const response = await fetch("/xzp/api/bi/FinanceReport/parkingUnderCardSummary", requestOptions)
        const result = await response.json()
        
        console.log(result)
        leftList.list = result.data || []
        leftList.list.forEach(e => {
          e['本月欠卡率'] = e['车卡数量'] == 0 ? '-' : ((e['欠费车卡数量'] / e['车卡数量'] * 100).toFixed(2)) + "%"
          e['管理处名称'] = e['项目名称']
        })
        leftList.total = result.data ? result.data.length : 0
      }
      
    } catch (error) {
      console.error('获取数据失败:', error)
      if (!isExport) {
        ElMessage.error('获取数据失败')
      } else {
        throw error
      }
    } finally {
      if (!isExport) {
        loadingData.value = false
      }
    }
  }
  
  // Export function
  const customRequest = () => {
    return getList({ isExport: true })
  }

  shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(e => {
    loading.value = true
    getList();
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