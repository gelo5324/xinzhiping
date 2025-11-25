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

            <!-- 资产风险选择器 -->
            <div class="selectcon" @click.stop>
              <div class="name">资产风险</div>
              <el-select
                v-model="assetRisk"
                placeholder="请选择资产风险"
                clearable
                multiple
                collapse-tags
                collapse-tags-tooltip
                :max-collapse-tags="2"
                @change="getList"
              >
                <el-option label="无风险" value="无风险" />
                <el-option label="被查封" value="被查封" />
                <el-option label="未交付" value="未交付" />
                <el-option label="被抵押" value="被抵押" />
              </el-select>
            </div>

            <!-- 是否可售选择器 -->
            <div class="selectcon" @click.stop>
              <div class="name">是否可售</div>
              <el-select
                v-model="isSalable"
                placeholder="请选择是否可售"
                clearable
                multiple
                collapse-tags
                collapse-tags-tooltip
                :max-collapse-tags="2"
                @change="getList"
              >
                <el-option label="是" value="是" />
                <el-option label="否" value="否" />
              </el-select>
            </div>

            <!-- 交付情况选择器 -->
            <div class="selectcon" @click.stop>
              <div class="name">交付情况</div>
              <el-select
                v-model="deliveryStatus"
                placeholder="请选择交付情况"
                clearable
                multiple
                collapse-tags
                collapse-tags-tooltip
                :max-collapse-tags="2"
                @change="getList"
              >
                <el-option label="已交付" value="已交付" />
                <el-option label="未交付" value="未交付" />
                <el-option label="空" value="空" />
              </el-select>
            </div>

            <!-- 产权类型选择器 -->
            <div class="selectcon" @click.stop>
              <div class="name">产权类型</div>
              <el-select
                v-model="propertyType"
                placeholder="请选择产权类型"
                clearable
                multiple
                collapse-tags
                collapse-tags-tooltip
                :max-collapse-tags="2"
                @change="getList"
              >
                <el-option label="产权" value="产权" />
                <el-option label="空" value="空" />
                <el-option label="权益" value="权益" />
              </el-select>
            </div>

            <!-- 资产置换选择器 -->
            <div class="selectcon" @click.stop>
              <div class="name">资产置换</div>
              <el-select
                v-model="assetReplacement"
                placeholder="请选择资产置换"
                clearable
                multiple
                collapse-tags
                collapse-tags-tooltip
                :max-collapse-tags="2"
                @change="getList"
              >
                <el-option label="是" value="是" />
                <el-option label="否" value="否" />
              </el-select>
            </div>

            <!-- 置换进度选择器 -->
            <div class="selectcon" @click.stop>
              <div class="name">置换进度</div>
              <el-select
                v-model="replacementProgress"
                placeholder="请选择置换进度"
                clearable
                multiple
                collapse-tags
                collapse-tags-tooltip
                :max-collapse-tags="2"
                @change="getList"
              >
                <el-option label="无" value="无" />
                <el-option label="待置换" value="待置换" />
              </el-select>
            </div>

            <!-- 保全状态选择器 -->
            <div class="selectcon" @click.stop>
              <div class="name">保全状态</div>
              <el-select
                v-model="preservationStatus"
                placeholder="请选择保全状态"
                clearable
                multiple
                collapse-tags
                collapse-tags-tooltip
                :max-collapse-tags="2"
                @change="getList"
              >
                <el-option label="无" value="无" />
                <el-option label="有" value="有" />
                <el-option label="空" value="空" />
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
  import reqJson  from "@/views/customPage/json/xyhzbb.json";
  import quyuReq  from "@/views/customPage/json/gdzcbb/quyu.json";
  import xiangmuReq  from "@/views/customPage/json/gdzcbb/xiangmu.json";
  import zichanleixing  from "@/views/customPage/json/gdzcbb/zichanleixing.json";
  import wfxtop  from "@/views/customPage/json/gdzcbb/xyhztop.json";
  import xmItem from "./component/wyfsjkb/xmItem.vue"
  import { service ,cancelMap} from '@/config/axios/service'
  import ExportBtn from "@/views/customPage/component/400/export.vue"
  const copyReqFilterJson=JSON.parse(JSON.stringify(reqJson.chartExtRequest.filter));

  const chart=ref(null);

  const title='现有货值-报表'
  const loading = ref(false)
  const loadingData = ref(false)
  const loadingData1 = ref(true)

  const mobile = ref(isMobile())
  const xiangmu=ref([]);
  const selectQy=ref([]);
  const assetType=ref([]);
  const assetRisk=ref([]);
  const isSalable=ref([]);
  const deliveryStatus=ref([]);
  const propertyType=ref([]);
  const assetReplacement=ref([]);
  const replacementProgress=ref([]);
  const preservationStatus=ref([]);
  
  // 区域选项（扁平化列表）
  const optionsQy=ref([])
  // 项目选项（扁平化列表）
  const optionsXm=ref([])
  // 资产类型选项（扁平化列表）
  const optionsAssetType=ref([])

const topList=reactive([
  {name:"现有货值",num:"0",suffix:"万元",color:"#000000"},
  {name:"无风险",num:"0",suffix:"万元",color:"#2dc26b"},
  {name:"有风险",num:"0",suffix:"万元",color:"#e67e23"},
  {name:"可售市值",num:"0",suffix:"万元",color:"#ab46fb"},
])

const xmItemRef=ref(null);
const xmItemChange = (newValue) => {
    xiangmu.value = newValue;
    getList();
  }

const dataFilterTable=(e)=>{
       return e;
}
const columnIndexs=[]

  let leftList=reactive({

    paginationDisalbe:false,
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
    assetRisk.value=[];
    isSalable.value=[];
    deliveryStatus.value=[];
    propertyType.value=[];
    assetReplacement.value=[];
    replacementProgress.value=[];
    preservationStatus.value=[];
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
    if(assetRisk.value.length){
      copyReqFilterJson[3].value=assetRisk.value;
      filter.push(copyReqFilterJson[3])
    }
    if(isSalable.value.length){
      copyReqFilterJson[4].value=isSalable.value;
      filter.push(copyReqFilterJson[4])
    }
    if(deliveryStatus.value.length){
      copyReqFilterJson[5].value=deliveryStatus.value;
      filter.push(copyReqFilterJson[5])
    }
    if(propertyType.value.length){
      copyReqFilterJson[6].value=propertyType.value;
      filter.push(copyReqFilterJson[6])
    }
    if(assetReplacement.value.length){
      copyReqFilterJson[7].value=assetReplacement.value;
      filter.push(copyReqFilterJson[7])
    }
    if(replacementProgress.value.length){
      copyReqFilterJson[8].value=replacementProgress.value;
      filter.push(copyReqFilterJson[8])
    }
    if(preservationStatus.value.length){
      copyReqFilterJson[9].value=preservationStatus.value;
      filter.push(copyReqFilterJson[9])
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
      leftList.total=res.totalItems;
      leftList.list=dataObj;
    })
    wfxtop.chartExtRequest.filter=filter
    loadingData1.value = true;

    getDataFilter(wfxtop).then(res=>{
    loadingData1.value = false;
    const dataObj=filterData(null, res);
    console.log(dataObj)
    topList[0].num=dataObj[0]['工抵金额-卡片']||0;
    topList[1].num=dataObj[0]['无风险-卡片']||0;
    topList[2].num=dataObj[0]['有风险-卡片']||0;
      topList[3].num=dataObj[0]['可售市值-卡片']||0;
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
    
    // 处理URL参数
    const projectName = router.currentRoute.value.query.projectName;
    const assetTypeParam = router.currentRoute.value.query.assetType;
    const isSalableParam = router.currentRoute.value.query.isSalable;
    
    console.log(projectName, assetTypeParam,isSalableParam)
    if(isSalableParam){
      isSalable.value = [decodeURIComponent(isSalableParam)];
    }
    // 设置默认值
    if (projectName) {
      xiangmu.value = [decodeURIComponent(projectName)];
      assetRisk.value = ['无风险'];
    }
    if (assetTypeParam) {
      assetType.value = [decodeURIComponent(assetTypeParam)];
    }
    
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