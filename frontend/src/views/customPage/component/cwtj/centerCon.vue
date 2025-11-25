<template>
  <div class="centerCon" :class="{ isMobile: isMobile() }">
    <div class="centerTitle">
      <div class="img"></div>
      <a  href="javascript:void(0)" @click="clickHandler" class="xiangqing-a" > <img class="xiangqing" :src="'assets/xiangqing2.svg'"></a>
    </div>

    <div class="top"  v-loading="loadingArr[0]">
      <div class="item" v-for="(item,index) in topNum" :key="index">
          <div :class="'icon'+index"></div>
          <div class="text">
              <div class="value">{{formatNumber( item.value )}}</div>
              <div class="name">{{ item.name }}</div>
          </div>
          </div>
    </div>
    <div class="loading" v-loading="loadingArr[1]">

    <div class="chart" ref="chartRef"></div>
    </div>
  </div>
</template>
<script setup>
import { nextTick, onMounted, ref, reactive,watch } from 'vue'
import * as echarts from 'echarts'
import metaJson from './_meta.json'
import center1  from "../../json/cwtj/center1.json";
import center2  from "../../json/cwtj/center2.json";
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'
import Title from './title.vue'
import { isMobile } from '@/utils/utils'
import { getNationwideCustomerDistributionInfo,getTop15Tag } from '@/api/custom/khhx'
import { ElMessage } from 'element-plus-secondary'

const clickHandler=()=>{
  if(isMobile()){
    window.location.href = '/#/custom/cwtjbb/OC2gmDmt'
    location.reload()
    return
  }
  window.open('/#/custom/cwtjbb/OC2gmDmt')
}

const loadingArr=reactive([true,true,true])

const mapLevea = reactive([{ name: '中国' }])
const chartRef = ref(null)
const topNum=reactive([
  {name:"在管项目(个)",value:0},
  {name:"已交付车位(个)",value:0},
  {name:"未交付车位(个)",value:0},
])
getDataFilter(center1).then(res=>{
    console.log(res)
    loadingArr[0]=false
    let dataObj= filterData({
        zgxm:"在管项目",
        yjfcw:"已交付车位",
        wjfcw:"未交付车位",

    },res)[0]
    topNum[0].value=parseFloat(dataObj.zgxm)
    topNum[1].value=parseFloat(dataObj.yjfcw)
    topNum[2].value=parseFloat(dataObj.wjfcw)

})


const updataChart1 = (name = 'zhongguo', dri = '100000') => {
  console.log(name, dri)
  loadingArr[1] = true


  getDataFilter(center2).then(res=>{
    let proData= filterData({
      regionName:"区域",
        zgxm:"在管项目",
        cwsl:"车位数量",

    },res);
    let total=0;
    // if(props.projectModel.length){
    //   proData=res.data.filter(e=>props.projectModel.some(s=>s.includes(e.regionName)))
    // }
    proData.forEach(e=>{
      let state= (e.regionName.indexOf("省")== e.regionName.length-1)||e.regionName.indexOf("市")== e.regionName.length-1
      e.name=e.regionName.substr(0,state?e.regionName.length-1:e.regionName.length)
// console.log(total)
   e.cwsl=parseFloat(e.cwsl)
        total+=e.zgxm

      
    })
console.log(proData)
  fetch(`100000/${dri}.geoJson`).then(async res => {

    loadingArr[1] = false


    const chinaGeoJson = await res.json()
    echarts.registerMap(name, chinaGeoJson)
    const mapData=metaJson.children.map(e=>{
      let find=proData.find(s=>s.name==e.name)
      return {name:e.name,value:find?find.zgxm:0,code:e.code,label:{offset:e.name=='甘肃'?[10,10]:[0,0]}}
    })
    
    const option = {
      // title: {
      //   text: '总计112个项目',
      //   left: '0',
      //   textStyle:{
      //     fontSize:"14",
      //     color:"#fff"
      //   }

      // },
      tooltip: {
        trigger: 'item',

        formatter: function (params) {
          let find=proData.find(s=>s.name==params.name)

          return params.marker+ params.name + '<br>在管项目：' + (find? find.zgxm : '0')+ 
          '<br>车位数量：' + (find?.cwsl||0)
        },
        backgroundColor:'#012658' ,
        borderColor:"#2985B6",
        textStyle:{
          color:"#fff"
        }
      },
      visualMap: {

        show:false,
        pieces: [
          {
            gt: 50000,
            label: '50000+',
            color: '#FE957D' // 红色
          },
          {
            gte: 30001,
            lte: 50000,
            label: '30001-50000',
            color: '#B67381' // 黄色
          },
          {
            gte: 10001,
            lte: 30000,
            label: '10001-30000',
            color: '#92FF7B' // 绿色
          },
          {
            gte: 1,
            lte: 10000,
            label: '1-10000',
            color: '#1DCDF0' // 蓝色
          },
          {
            value: 0,
            label: '0',
            color: '#09439A' // 灰色
          }
        ]
      },
      series: [
        {
          type: 'map',
          map: name,
          label: {
            show: true,
            fontSize: 10,
            color:"#fff"
          },
          itemStyle: {
            // normal: {
              areaColor: '#fff',
              borderColor: '#257FCB',
              borderWidth:2,
            // }
          },
          select: {
            disabled: true
            // itemStyle:{
            //   color:"#ff0000",
            // }
          },
          emphasis: {
            itemStyle:{
              areaColor:"#4ABEFF",
            }
            // disabled:true
          },
          data: mapData
        }
      ],
      roam: true,
      scaleLimit: {
        min: 0.5, // 最小缩放比例
        max: 10 // 最大缩放比例
      }
    }

    myChart.setOption(option)
  })
}).catch((e)=>{
  console.error(e)
  ElMessage.error("服务异常")
  loadingArr[0] = false

})
}
let myChart
let leva1Code = 1
let leva1Data = metaJson.children
let leva2Data

const mapLeavea = (item, index) => {
  console.log(item, leva1Code)
  if (index == 0) {
    mapLevea.splice(1, mapLevea.length)
    updataChart1()
    leva1Code = 1
  } else if (index == 1) {
    let find = leva1Data.find(e => e.name == item.name)
    if (find && find.level != 'district' && find.children) {
      mapLevea.splice(1, mapLevea.length)

      updataChart1(find.code, find.filename)
      leva2Data = find.children
      leva1Code = 2
      mapLevea.push({ name: item.name })
    }
  }
}
const click=(e)=>{
  window.open('/#/custom/khhxbb/Z6fqkRVN?tagModel='+e.labelId)
}

onMounted(async () => {
  myChart = echarts.init(chartRef.value)

  myChart.on('click', function (params) {
    return;
    console.log(params, leva1Data, leva2Data)

    if (leva1Code == 1) {
      let find = leva1Data.find(e => e.name == params.name)
      if (find && find.level != 'district') {
        updataChart1(find.filename, find.filename)
        leva2Data = find.children
        leva1Code = 2
        mapLevea.push({ name: params.name })
      }
    } else {
      let find = leva2Data.find(e => e.fullname == params.name)
      console.log(find)
      if (find && find.level != 'district') {
        updataChart1(find.filename, find.filename)
        leva1Code = 2
        mapLevea.push({ name: params.name })
      }
    }
  })
  updataChart1()

  window.addEventListener('resize', () => {
    myChart.resize()
  })
})
</script>

<style lang="less" scoped>
.centerCon {
  width: 50vw;
  display: flex;
  flex-direction: column;
  .chart {
    width: 50vw;
    height: 72vh;
  }
  .centerTitle{

    display: flex;
    justify-content: space-between;
    align-items: center;
    .img{
      width: 26.4rem;
      height: 3.4rem;
      background: url("../../assets/cwtj/centerTitle.svg") no-repeat;
      background-size: 100% 100%;
      margin-right: 20rem;
    }
  }
  .top{
    display: flex;
    width: 100%;
    height: 4rem;
    background: url("../../assets/cwtj/sbbg.svg") no-repeat;
    background-size: 100% 100%;
    margin-top: 6rem;
    justify-content: space-between;
    padding: 0 10rem;
  }
  .item{
     display: flex;
     margin-top: -4rem;
     .icon0{
      width: 8.2rem;
      height: 6.9rem;
      background: url("../../assets/cwtj/cenicon1.svg") no-repeat;
      background-size: 100% 100%;
     }
     .icon1,.icon2{
      width: 8.2rem;
      height: 6.9rem;
      background: url("../../assets/cwtj/cenicon2.svg") no-repeat;
      background-size: 100% 100%;
     }
     .text{
      margin-left:.5rem;
       .value{

        background: linear-gradient(180.00deg, rgb(255, 255, 255),rgb(155, 229, 255),rgb(13, 202, 245));
        -webkit-background-clip:
        text;
        -webkit-text-fill-color:
        transparent;
        background-clip:
        text;
        text-fill-color:
        transparent;
        font-family: Bebas Neue;
        font-size: 3.6rem;
        font-weight: bold;
        line-height: 44px;
        letter-spacing: .1rem;
       }
       .name{
        color: rgb(255, 255, 255);
        font-family: PingFang SC;
        font-size: 1.2rem;
        font-weight: 400;
        line-height: 100%;
        letter-spacing: 0px;
        text-align: left;
       }
     }
  } 



}
</style>
