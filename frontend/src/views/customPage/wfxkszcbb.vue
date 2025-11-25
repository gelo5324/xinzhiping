<template>
    <div class="body" v-if="loading" :class="{ isMobile: mobile }">
      <div class="herder" v-if="!mobile">
        <div class="text">{{title}}</div>
      </div>
  
       <div class="content">
            <One :list="topList" :loadingData="loadingData1" ></One>

          <Base :loadingData="loadingData" :leftList="leftList" @change="changePaga" :height="'60vh'">
            <div class="search">
              <div class="selectcon-body">

            <!-- 区域选择器 -->
            <div class="selectcon" @click.stop>
              <div class="name">区域</div>
              <el-select
                v-model="selectQy"
                placeholder="请选择区域"
                clearable
                multiple
                filterable
                collapse-tags
                collapse-tags-tooltip
                :max-collapse-tags="2"
                @change="getList"
              >
                <el-option 
                  v-for="item in optionsQy" 
                  :key="item.value" 
                  :label="item.label" 
                  :value="item.value" 
                />
              </el-select>
            </div>

            <!-- 项目选择器 -->
            <div class="selectcon" @click.stop>
              <div class="name">项目</div>
              <el-select
                v-model="xiangmu"
                placeholder="请选择项目"
                clearable
                multiple
                filterable
                collapse-tags
                collapse-tags-tooltip
                :max-collapse-tags="2"
                @change="getList"
              >
                <el-option 
                  v-for="item in optionsXm" 
                  :key="item.value" 
                  :label="item.label" 
                  :value="item.value" 
                />
              </el-select>
            </div>

            <!-- 资产类型选择器 -->
            <div class="selectcon" @click.stop>
              <div class="name">资产类型</div>
              <el-select
                v-model="assetType"
                placeholder="请选择资产类型"
                clearable
                multiple
                collapse-tags
                collapse-tags-tooltip
                :max-collapse-tags="2"
                @change="getList"
              >
                <el-option 
                  v-for="item in optionsAssetType" 
                  :key="item.value" 
                  :label="item.label" 
                  :value="item.value" 
                />
              </el-select>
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
  import {filterData,formatNumber,formatNumber2,formatMonth,formatDate} from '@/views/customPage/utils'
  import One from "./component/khhxbb/one.vue"
  import cookie from 'js-cookie'
  import reqJson  from "@/views/customPage/json/wfxkszcbb.json";
  import quyuReq  from "@/views/customPage/json/gdzcbb/quyu.json";
  import xiangmuReq  from "@/views/customPage/json/gdzcbb/xiangmu.json";
  import zichanleixing  from "@/views/customPage/json/gdzcbb/zichanleixing.json";
  import wfxtop  from "@/views/customPage/json/gdzcbb/wfxtop.json";
  import xmItem from "./component/wyfsjkb/xmItem.vue"
  import { service ,cancelMap} from '@/config/axios/service'
  import ExportBtn from "@/views/customPage/component/400/export.vue"
  const copyReqFilterJson=JSON.parse(JSON.stringify(reqJson.chartExtRequest.filter));

  const chart=ref(null);

  const title='无风险可售资产-报表'
  const loading = ref(false)
  const loadingData = ref(false)
  const loadingData1 = ref(true)

  const mobile = ref(isMobile())
  const xiangmu=ref([]);
  const selectQy=ref([]);
  const assetType=ref([]);
  
  // 区域选项（扁平化列表）
  const optionsQy=ref([])
  // 项目选项（扁平化列表）
  const optionsXm=ref([])
  // 资产类型选项（扁平化列表）
  const optionsAssetType=ref([])

const topList=reactive([
  {name:"可售未售",num:"0",suffix:"个",color:"#000000"},
  {name:"工抵金额",num:"0",suffix:"万元",color:"#2dc26b"},
  {name:"市值",num:"0",suffix:"万元",color:"#3598db"},
  {name:"销售定价",num:"0",suffix:"万元",color:"#e67e23"},
])

const xmItemRef=ref(null);
const xmItemChange = (newValue) => {
    xiangmu.value = newValue;
    getList();
  }

const dataFilterTable=(e)=>{
       return e;
}
const columnIndexs=[2]

  let leftList=reactive({
    handleCellClick:(row, column, cell, event)=>{
       if(cell.style.cursor=='pointer'){
         let url='/#/custom/xyhzbb/4r4PRZUf'
         url+='?projectName='+encodeURIComponent(row['项目'])+'&assetType='+encodeURIComponent(row['资产类型'])
        if(isMobile()) {
          window.location.href = url
          location.reload()
        }else{
          window.open(url)
        }
       }
      },
    getCellStyle:({ row, column ,rowIndex,columnIndex}) => {
        if ( columnIndexs.includes(columnIndex)) {
          
          return {
            color: '#409eff',
            cursor: 'pointer',
            'text-decoration': 'underline',
          }
        }
        
        return {}
      },
    paginationDisalbe:true,
      headerKey:"name",
      itemWidth:'auto',
       header:reqJson.xAxis.map(e=>{
        return{
          key:e.dataeaseName,
          name:e.chartShowName||e.name,
        }
      }),
      total:null,
      list:[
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

  const reset=()=>{
    selectQy.value=[];
    xiangmu.value=[];
    assetType.value=[];
    getList();
  }

  let isLoadData=false;

  const getList=()=>{
    loadingData.value = true;
    reqJson.chartExtRequest.pageSize=_pageSize
    reqJson.chartExtRequest.goPage=_currentPage
    const filter=[]
    if(selectQy.value.length){
      copyReqFilterJson[0].value=selectQy.value;
      filter.push(copyReqFilterJson[0])
    }
    if(xiangmu.value.length){
      copyReqFilterJson[1].value=xiangmu.value;
      filter.push(copyReqFilterJson[1])
    }
    if(assetType.value.length){
      copyReqFilterJson[2].value=assetType.value;
      filter.push(copyReqFilterJson[2])
    }
    reqJson.chartExtRequest.filter=filter;

    if(isLoadData) {
     cancelMap['/chartData/getData']()
    }
    isLoadData=true;

    getDataFilter(reqJson).then(res=>{
      loadingData.value = false;
      chart.value=res;
      let dataObj= filterData(null, res)
      dataObj.sort((a,b)=>b['工抵金额（万元）']-a['工抵金额（万元）'])
      leftList.total=res.totalItems;
      leftList.list=dataObj;
    })
  
  }
const initData=()=>{
  getDataFilter(quyuReq).then(res=>{
    const dataObj=filterData(null, res);
    optionsQy.value = dataObj.map(e=>({
      label: e['区域'],
      value: e['区域']
    }))
  })

  getDataFilter(xiangmuReq).then(res=>{
    const dataObj=filterData(null, res);
    optionsXm.value = dataObj.map(e=>({
      label: e['项目'],
      value: e['项目']
    }))
  })
  getDataFilter(zichanleixing).then(res=>{
    const dataObj=filterData(null, res);
    optionsAssetType.value = dataObj.map(e=>({
      label: e['资产类型'],
      value: e['资产类型']
    }))
  })
  getDataFilter(wfxtop).then(res=>{
    loadingData1.value = false;
    const dataObj=filterData(null, res);
    console.log(dataObj)
    topList[0].num=dataObj[0]['工抵数量']||0;
    topList[1].num=dataObj[0]['工抵金额']||0;
    topList[2].num=dataObj[0]['市值']||0;
      topList[3].num=dataObj[0]['销售定价']||0;
  })
}
  shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(e => {
    loading.value = true
    initData()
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
        width: 100%;
                  flex-wrap: wrap;
                  justify-self: center;
                  justify-content: center;
                  // gap: 0;

        :deep(.item){
          width: 45vw;
          .num{
            font-size: 3rem;
            .suffix{
              margin-top: 1.8rem;

            }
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