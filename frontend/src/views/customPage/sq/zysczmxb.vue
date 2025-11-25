<template>
  <div class="body" v-if="loading" :class="{ isMobile: mobile }">
    <div class="herder" v-if="!mobile">
      <div class="text">{{title}}</div>
    </div>

     <div class="content">
        <Base :loadingData="loadingData" :leftList="leftList" @change="changePaga" height="65vh">
          <div class="search">
            <div class="selectcon-body">
              <xmItem @change="xmItemChange" ref='xmItemRef' :initDisable="true"></xmItem>

            <!-- 卡号输入框 -->
            <div class="selectcon" @click.stop>
              <div class="name">卡号</div>
              <el-input
                v-model="cardNumber"
                placeholder="请输入"
                size="default"
                clearable
                @change="getList"
              />
            </div>
            
            <!-- 设备ID输入框 -->
            <div class="selectcon" @click.stop>
              <div class="name">设备ID</div>
              <el-input
                v-model="deviceId"
                placeholder="请输入"
                size="default"
                clearable
                @change="getList"
              />
            </div>
            
            <!-- 设备分区选择器 -->
            <div class="selectcon" @click.stop>
              <div class="name">设备分区</div>
              <el-select
                v-model="deviceZone"
                placeholder="请选择"
                size="default"
                clearable
                multiple
                @change="getList"
              >
                <el-option label="联营" value="联营" />
                <el-option label="自营" value="自营" />
              </el-select>
            </div>
            
            <!-- 订单状态选择器 -->
            <div class="selectcon" @click.stop>
              <div class="name">订单状态</div>
              <el-select
                v-model="orderStatus"
                placeholder="请选择"
                size="default"
                clearable
                multiple
                @change="getList"
              >
                <el-option label="已完成" value="已完成" />
                <el-option label="已支付" value="已支付" />
                <el-option label="退款失败" value="退款失败" />
                <el-option label="退款中" value="退款中" />
                <el-option label="部分退款" value="部分退款" />
                <el-option label="已退款" value="已退款" />
              </el-select>
            </div>
            
            <!-- 时间范围选择器 -->
            <div class="selectcon" @click.stop>
              <div class="name">时间</div>
              <el-date-picker
                v-model="dateRange"
                type="datetimerange"
                range-separator="至"
                start-placeholder="开始时间"
                end-placeholder="结束时间"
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
import reqJson  from "@/views/customPage/json/sq/zysczmxb.json";
import xmItem from "../component/400/xmItem.vue"
import { service ,cancelMap} from '@/config/axios/service'
import ExportBtn from "@/views/customPage/component/400/export.vue"
const copyReqFilterJson=JSON.parse(JSON.stringify(reqJson.chartExtRequest.filter));

const chart=ref(null);

const title='直饮水充值明细表'
const loading = ref(false)
const loadingData = ref(true)
const loadingInfoData = ref(false)
const info=ref(false)
const mobile = ref(isMobile())

const {start,end}=getCurrentMonthFirstAndLastDay()

const xmItemRef=ref(null);
const xiangmu=ref([]);

// 搜索条件
const cardNumber = ref('');
const deviceId = ref('');
const deviceZone = ref([]);
const orderStatus = ref([]);
const dateRange = ref([start,end]);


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

const xmItemChange = (newValue) => {
  xiangmu.value = newValue;
  getList();
}
const reset=()=>{
  // 重置所有搜索条件
  cardNumber.value = '';
  deviceId.value = '';
  deviceZone.value = [];
  orderStatus.value = [];
  dateRange.value = [start,end];
  
  xmItemRef.value.reset();
  getList();
}
let isLoadData=false;
const getList=()=>{

  
  loadingData.value = true
  reqJson.chartExtRequest.pageSize=_pageSize
  reqJson.chartExtRequest.goPage=_currentPage
  const filter=[]

    // 卡号搜索
    if (cardNumber.value) {
      copyReqFilterJson[0].value=[cardNumber.value];
      filter.push(copyReqFilterJson[0])
    }
  
  // 设备ID搜索
  if (deviceId.value) {
    copyReqFilterJson[1].value=[deviceId.value];
    filter.push(copyReqFilterJson[1])
  }
   if(deviceZone.value.length) {
    copyReqFilterJson[2].value=deviceZone.value;
    filter.push(copyReqFilterJson[2])
  }
  if(orderStatus.value.length) {
    copyReqFilterJson[3].value=orderStatus.value;
    filter.push(copyReqFilterJson[3])
  }
  if(dateRange.value.length) {
    copyReqFilterJson[4].value=dateRange.value.map(e=>e.getTime());
    filter.push(copyReqFilterJson[4])
  }

  const projectNames= [...new Set(xiangmu.value.map(e=>e[4]))]

  if(projectNames.length){
     copyReqFilterJson[5].value=projectNames;
     filter.push(copyReqFilterJson[5])
  }
  reqJson.chartExtRequest.filter=filter;

  if(isLoadData) {
   cancelMap['/chartData/getData']()
  }
  isLoadData=true;

getDataFilter(reqJson).then(res=>{
  isLoadData=false;

    loadingData.value = false;

    chart.value=res;
      
      let dataObj= filterData(null, res)
      leftList.total=res.totalItems;

      console.log(dataObj)
    
      leftList.list=dataObj;
  }).catch(error => {
    if (error.name !== 'CanceledError') {
      loadingData.value = false;
      console.error('请求失败:', error);
    }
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
        .selectcon{
          width: 100%;
          margin-bottom: 1rem;
          .name{
            min-width: 80px;
            font-size: 1.2rem;
          }
          :deep(.el-input){
            width: calc(100% - 80px);
          }
          :deep(.el-select){
            width: calc(100% - 80px);
          }
          :deep(.el-date-editor){
            width: calc(100% - 80px);
          }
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