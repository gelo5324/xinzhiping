<template>
    <div class="body" v-if="loading" :class="{ isMobile: mobile }">
      <div class="herder" v-if="!mobile">
        <div class="text">{{title}}</div>
      </div>
  
       <div class="content">
          <Base :loadingData="loadingData" :leftList="leftList" @change="changePaga" height="70vh">
            <div class="search">
              <div class="selectcon-body">
                     <div class="selectcon" @click.stop>
                      <div class="name">计划名称</div>
                        <el-select v-model="valueJhmc" @change="getList"
                        multiple
                        collapse-tags
                         placeholder="请选择" class="select" clearable>
                          <el-option v-for="(item,index) in optionJhmc" :label="item.value" :value="item.value"></el-option>
                   
                        </el-select>
                     </div>
                     <div class="selectcon" @click.stop>
                      <div class="name">一级部门</div>
                        <el-select v-model="valueYjbm" @change="getList"
                        multiple
                        collapse-tags
                         placeholder="请选择" class="select" clearable>
                          <el-option v-for="(item,index) in optionYjbm" :label="item.value" :value="item.value"></el-option>
                   
                        </el-select>
                     </div>
                     <div class="selectcon" @click.stop>
                      <div class="name">主责部门</div>
                        <el-select v-model="valueZzbm" @change="getList"
                        multiple
                        collapse-tags
                         placeholder="请选择" class="select" clearable>
                          <el-option v-for="(item,index) in optionZzbm" :label="item.value" :value="item.value"></el-option>
                   
                        </el-select>
                     </div>
                     <div class="selectcon" @click.stop>
                        <div class="name">截止日期</div>
                          <el-date-picker
                          v-model="timeValue"
                          type="daterange"
                          start-placeholder="开始日期"
                          end-placeholder="结束日期"
                          size="default"
                        @change="getList"
                         /> 
                    </div>
             </div>

            
      <div class="selectcon-btn">
                        <el-button @click="reset" style="margin-left: auto">重置</el-button>
                        <ExportBtn :chart="chart" :disable="loadingData"></ExportBtn>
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
  import reqJson  from "@/views/customPage/json/db/rwmx.json";
  import reqSelect1Json  from "@/views/customPage/json/db/rwmxSelect1.json";
  import reqSelect2Json  from "@/views/customPage/json/db/rwmxSelect2.json";
  import { service ,cancelMap} from '@/config/axios/service'
  import ExportBtn from "@/views/customPage/component/400/export.vue"
  const copyReqFilterJson=JSON.parse(JSON.stringify(reqJson.chartExtRequest.filter));
  const chart=ref(null);

  const title='督办任务明细'
  const loading = ref(false)
  const loadingData = ref(true)
  const loadingInfoData = ref(false)
  const info=ref(false)
  const mobile = ref(isMobile())
  const optionJhmc=ref([]);
  const valueJhmc=ref('');
  const optionYjbm=ref([]);
  const valueYjbm=ref('');
  const optionZzbm=ref([]);
  const valueZzbm=ref('');
  const timeValue=ref('');

const xmItemRef=ref(null);
const xiangmu=ref([]);


  let leftList=reactive({
    headerKey:"name",
    paginationDisalbe:false,
    itemWidth:'auto',
    header:reqJson.xAxis.map(e=>{
        return{
          key:e.dataeaseName,
          name:e.chartShowName||e.name,
        }
      }),
    total:null,
    list:[]
  })
  let _pageSize=20,_currentPage=1;
  const changePaga=({pageSize,currentPage,isInitial})=>{
    _pageSize = pageSize;
    _currentPage = currentPage;
    if (!isInitial) {
      getList();
    }
  }


  const reset=()=>{
    

    valueJhmc.value = [];
    valueYjbm.value = [];
    valueZzbm.value = [];
    timeValue.value = [];
    getList();
  }
  let isLoadData=false;
  const getList=()=>{
  
    
    loadingData.value = true
    reqJson.chartExtRequest.pageSize=_pageSize
    reqJson.chartExtRequest.goPage=_currentPage
    const filter=[]
    if(valueJhmc.value.length){
      copyReqFilterJson[0].value=valueJhmc.value;
      filter.push(copyReqFilterJson[0])
    }
    if(valueYjbm.value.length){
      copyReqFilterJson[1].value=valueYjbm.value;
      filter.push(copyReqFilterJson[1])
    }
    if(valueZzbm.value.length){
      copyReqFilterJson[2].value=valueZzbm.value;
      filter.push(copyReqFilterJson[2])
    }
    if(timeValue.value.length){
      copyReqFilterJson[3].value=timeValue.value.map(e=>e.getTime());
      filter.push(copyReqFilterJson[3])
    }
    reqJson.chartExtRequest.filter=filter;

    if(isLoadData) {
     cancelMap['/chartData/getData']()
    }
    isLoadData=true;

    console.log('1')
getDataFilter(reqJson).then(res=>{
    isLoadData=false;
    console.log('2')

      loadingData.value = false;

      chart.value=res;
        
        let dataObj= filterData(null, res)
        leftList.total=res.totalItems;

        console.log(dataObj)
      
        leftList.list=dataObj;
    }).catch(error => {
      console.log('3')

      if (error.name !== 'CanceledError') {
        loadingData.value = false;
        console.error('请求失败:', error);
      }
    })
  }


  
  shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(e => {
    loading.value = true
    getSelectData();
    getList()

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
  const getSelectData=()=>{
    const token = cookie.get('token')
    const headers = {
      "Authorization": `Bearer ${token}`,
      "Content-Type": "application/json"
    }

    const requestBody = {
    "dictKey": "xin_screen_supervision_plan",
    "hasRoot": true
}

    const requestOptions = {
      method: 'POST',
      headers,
      body: JSON.stringify(requestBody),
      redirect: 'follow',
    }

    fetch("xzp/api/ab-bpm/sys/dataDict/getDictData", requestOptions)
      .then(response => response.json().then(result => {
        optionJhmc.value = result.data[0].children.map(e=>({value:e.name,label:e.name}));
      }))

      getDataFilter(reqSelect1Json).then(res=>{
        let dataObj= filterData(null, res)
        optionYjbm.value =[...new Set(dataObj.map(e=>e['一级部门']))].map(e=>({value:e,label:e}));
        console.log(dataObj)
      })
      getDataFilter(reqSelect2Json).then(res=>{
        let dataObj= filterData(null, res)
        optionZzbm.value =[...new Set(dataObj.map(e=>e['zz_dept_name']))].map(e=>({value:e,label:e}));
        console.log(dataObj)
      })
  }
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