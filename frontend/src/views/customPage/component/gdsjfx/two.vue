<template>
  <div class="two" >
       <div class="left">
            <Title text="物管工单"></Title>
            <Title2 text="工单完成度"></Title2>
            <div class="chart-body" v-loading="loadingArr[0]">
               <div class="chart" ref="chartRef1"></div>
            </div>
            <Title2 text="工单分类"></Title2>
            <div class="chart-body" v-loading="loadingArr[1]">
               <div class="chart" ref="chartRef2"></div>
            </div>
       </div>
       <div class="center">
        <Title text="多经分类"></Title>
        <Title2 text="完成情况占比"></Title2>
        <div class="chart-body" v-loading="loadingArr[2]">
               <div class="chart" ref="chartRef3"></div>
            </div>
            <Title2 text="完成情况统计"></Title2>
        <div class="chart-body" v-loading="loadingArr[3]">
               <div class="chart" ref="chartRef4"></div>
            </div>
       </div>
       <div class="right">
        <Title text="项目回访满意度"></Title>
        <div class="radio-body">
        <el-radio-group v-model="type" size="small" class="radio" @change="getList5">
          <el-radio label="0">全部</el-radio>
          <el-radio label="1">安全</el-radio>
          <el-radio label="2">客服</el-radio>
          <el-radio label="3">投诉</el-radio>
          <el-radio label="4">环境</el-radio>
          <el-radio label="5">维修</el-radio>
        </el-radio-group>
        <List :obj="tableData" v-loading="loadingArr[4]"></List>
      </div>
       </div>
  </div>
</template>

<script setup>
import {ref,reactive,watch} from 'vue'
import {formatDate} from "../../utils"
import Title from "./title.vue"
import Title2 from "./title2.vue"
import { nextTick, onMounted, onUnmounted} from 'vue';
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'
import List from "./list.vue"
import two01 from "../../json/gdsjfx/0/two1.json";
import two11 from "../../json/gdsjfx/1/two1.json";
import two02 from "../../json/gdsjfx/0/two2.json";
import two12 from "../../json/gdsjfx/1/two2.json";
import two03 from "../../json/gdsjfx/0/two3.json";
import two13 from "../../json/gdsjfx/1/two3.json";
import two04 from "../../json/gdsjfx/0/two4.json";
import two14 from "../../json/gdsjfx/1/two4.json";
import two050 from "../../json/gdsjfx/0/two5_0.json";
import two150 from "../../json/gdsjfx/1/two5_0.json";
import two051 from "../../json/gdsjfx/0/two5_1.json";
import two151 from "../../json/gdsjfx/1/two5_1.json";
import two052 from "../../json/gdsjfx/0/two5_2.json";
import two152 from "../../json/gdsjfx/1/two5_2.json";
import two053 from "../../json/gdsjfx/0/two5_3.json";
import two153 from "../../json/gdsjfx/1/two5_3.json";
import two054 from "../../json/gdsjfx/0/two5_4.json";
import two154 from "../../json/gdsjfx/1/two5_4.json";
import two055 from "../../json/gdsjfx/0/two5_5.json";
import two155 from "../../json/gdsjfx/1/two5_5.json";

const props=defineProps({
  dateRatio:String
})
let tableData=reactive({
    headerKey:"name",
    paginationDisalbe:false,
    itemWidth:'auto',
    header:two050.xAxis.map(e=>{
        return{
          key:e.dataeaseName,
          name:e.chartShowName||e.name,
        }
      }),
    list:[
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbpp:"设备品牌",sbbh:"sdfsd123",czh:"1012-01-01",xdcs:"11",yxdds:"111",czzz:"12"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbpp:"设备品牌",sbbh:"sdfsd123",czh:"1012-01-01",xdcs:"11",yxdds:"111",czzz:"12"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbpp:"设备品牌",sbbh:"sdfsd123",czh:"1012-01-01",xdcs:"11",yxdds:"111",czzz:"12"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbpp:"设备品牌",sbbh:"sdfsd123",czh:"1012-01-01",xdcs:"11",yxdds:"111",czzz:"12"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbpp:"设备品牌",sbbh:"sdfsd123",czh:"1012-01-01",xdcs:"11",yxdds:"111",czzz:"12"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbpp:"设备品牌",sbbh:"sdfsd123",czh:"1012-01-01",xdcs:"11",yxdds:"111",czzz:"12"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbpp:"设备品牌",sbbh:"sdfsd123",czh:"1012-01-01",xdcs:"11",yxdds:"111",czzz:"12"},
    ]
})

const type=ref("0")
const loadingArr=reactive([true,true,true,true,true])
const chartRef1 = ref(null)
const chartRef2 = ref(null)
const chartRef3 = ref(null)
const chartRef4 = ref(null)
let myChart1 = null
let myChart2 = null
let myChart3 = null
let myChart4 = null
const list=ref([
  {title:"物管工单总数",value:0},
  {title:"多经工单总数",value:0},
  {title:"满意度平均数",value:0},
])

// 工单完成度数据
const workOrderData = ref([])
let isonMounted=false;
watch(()=>props.dateRatio,async (dateRatio)=>{
  console.log(dateRatio)
  loadingArr.forEach((e,index)=>{
    loadingArr[index]=true
  })
  

   if(!isonMounted) {
    await new Promise((resolve)=>{
      let setIn= setInterval(()=>{
        if(isonMounted){
          clearInterval(setIn)
          resolve()
        }
      },100)
    })
  }
   let two1=[two01,two11];
   let two2=[two02,two12];
   let two3=[two03,two13];
   let two4=[two04,two14];
    getDataFilter(two1[dateRatio]).then(res=>{
     let obj=filterData(undefined,res)
     console.log(obj)
     workOrderData.value=obj
     loadingArr[0]=false
     updataChart1()
    })

   getDataFilter(two2[dateRatio]).then(res=>{
    let obj=filterData(undefined,res)
    console.log(obj)
    loadingArr[1]=false
    updataChart2(obj.reverse())
   })

   getDataFilter(two3[dateRatio]).then(res=>{
    let obj=filterData(undefined,res)
    console.log(obj)
    loadingArr[2]=false
    updataChart3(obj)
   })
   getDataFilter(two4[dateRatio]).then(res=>{
    let obj=filterData(undefined,res)
    console.log(obj)
    loadingArr[3]=false
    updataChart4(obj)
   })
   getList5()
},{immediate:true})
const getList5=()=>{
  loadingArr[4]=true
  let two5=[[two050,two051,two052,two053,two054,two055],[two150,two151,two152,two153,two154,two155]];

  getDataFilter(two5[props.dateRatio][type.value]).then(res=>{
    let obj=filterData(undefined,res)
    console.log(obj)
       
    obj.forEach(item=>{
      if(!item['项目名称'])item['项目名称']=item['项目名']
      item['满意度']=(item['满意度']*100).toFixed(1)+"%"
    })
    loadingArr[4]=false
    tableData.list=obj
  })
}
const colors = [
  'rgb(2, 99, 255)',     // 亮蓝色
  'rgb(36, 255, 200)',   // 青绿色  
  'rgb(171, 70, 251)',   // 紫色
  'rgb(255, 182, 40)',   // 橙色
  'rgb(249, 103, 120)',  // 珊瑚粉
  'rgb(43, 231, 255)',   // 天蓝色
  'rgb(10, 138, 218)',   // 蓝色
  'rgb(255, 215, 0)'     // 黄色
]
const updataChart1 = () => {

  myChart1.clear()
  const option = {

    color:colors,
    tooltip: {
      trigger: 'item',
    },
    series: [
      {
        type: 'pie',
        radius: ['40%', '70%'],
        label: {
          formatter: '{b} {c}  {d}%',
          color:'#fff'
        },
        data: workOrderData.value.map(item => ({
          value: item['数量/比例'],
          name: item['分类'],
    
        }))
      }
    ]
  }
  
  myChart1.setOption(option)
  

}
const updataChart2 = (data) => {
  if (!myChart2) return
  
  myChart2.clear()
  

  
  const option = {
    color: colors,
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      }
    },
    legend: {
      show:true,
      itemWidth: 10,
      itemHeight: 10,
      textStyle: {
        color: '#fff',
      }
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'value',
      axisLine: {
        show:true,
        lineStyle: {
          color: '#fff'
        }
      },
      axisTick:{
        show:true,
      },
      splitLine:{
        show:false,

      },
      axisLabel: {
        color: '#fff'
      }
    },
    yAxis: {
      type: 'category',
      data: data.map(item => item['work_type_parent_name']||item['分类']),
      axisLine: {
        show:false,
        lineStyle: {
          color: '#fff'
        }
      },
      axisTick:{
        show:false,
      },
      splitLine:{
        show:false,

      },
      axisLabel: {
        color: '#fff'
      }
    },
    series: [
      {
        name: '按期完成',
        type: 'bar',
        stack: 'total',
        data: data.map((item, index) => ({
          value: item['按期完成'],
        }))
      },
      {
        name: '逾期完成',
        type: 'bar',
        stack: 'total',
        data: data.map((item, index) => ({
          value: item['逾期完成'],
        }))
      },
      {
        name: '逾期≤7天未完成',
        type: 'bar',
        stack: 'total',
        data: data.map((item, index) => ({
          value: item['逾期≤7天未完成'],
        }))
      },
      {
        name: '逾期≤15天未完成',
        type: 'bar',
        stack: 'total',
        data: data.map((item, index) => ({
          value: item['逾期≤15天未完成'],
        }))
      },
      {
        name: '逾期>15天未完成',
        type: 'bar',
        stack: 'total',
        data: data.map((item, index) => ({
          value: item['逾期>15天未完成'],
        }))
      },
      {
        name: '按期进行中',
        type: 'bar',
        stack: 'total',
        data: data.map((item, index) => ({
          value: item['按期进行中'],
        }))
      }
    


    ]
  }
  
  myChart2.setOption(option)
}
const updataChart3 = (obj) => {

myChart3.clear()
const option = {

  color:colors,
  tooltip: {
    trigger: 'item',
  },
  series: [
    {
      type: 'pie',
      label: {
        formatter: '{b} {c}  {d}%',
        color:'#fff'
      },
      data: obj.map(item => ({
        value: item['数量/比例'],
        name: item['分类'],
  
      }))
    }
  ]
}

myChart3.setOption(option)


}

const updataChart4 = (data) => {
  
  myChart4.clear()
  

  
  const option = {
    color: colors,
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      }
    },
    legend: {
      show:true,
      itemWidth: 10,
      itemHeight: 10,
      textStyle: {
        color: '#fff',
      }
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: data.map(item => item['work_type_parent_name']||item['分类']),
      axisLine: {
        show:true,
        lineStyle: {
          color: '#fff'
        }
      },
      axisTick:{
        show:true,
      },
      splitLine:{
        show:false,

      },
      axisLabel: {
        color: '#fff'
      }
    },
    yAxis: {
      type: 'value',

      axisLine: {
        show:false,
        lineStyle: {
          color: '#fff'
        }
      },
      axisTick:{
        show:false,
      },
      splitLine:{
        show:false,

      },
      axisLabel: {
        color: '#fff'
      }
    },
    series: [
      {
        name: '已完成',
        type: 'bar',
        stack: 'total',
        data: data.map((item, index) => ({
          value: item['已完成'],
        }))
      },
      {
        name: '未完成',
        type: 'bar',
        stack: 'total',
        data: data.map((item, index) => ({
          value: item['未完成'],
        }))
      }
    


    ]
  }
  
  myChart4.setOption(option)
}

onMounted(() => {
  myChart1 = echarts.init(chartRef1.value)
  myChart2 = echarts.init(chartRef2.value)
  myChart3 = echarts.init(chartRef3.value)
  myChart4 = echarts.init(chartRef4.value)
  // 监听窗口大小变化
  window.addEventListener('resize', () => {
    myChart1.resize()
    myChart2.resize()
    myChart3.resize()
    myChart4.resize()
  })
  isonMounted=true;
})

</script>

<style lang="less" scoped>
.two {
  display: flex;
  justify-content: space-between;
  width: 100%;
  gap: 1vw;
  margin-top: 2rem;
  .left,.center,.right{
    display: flex;
    flex-direction: column;
    width: 32vw;
    height: 75vh;
    background: linear-gradient(180.00deg, rgba(16.128219604492188, 37.45856857299805, 70.16511535644531, 0.2),rgba(20.468704223632812, 51.82912063598633, 99.91510772705078, 0.8) 100%);


  }
  .chart{
    width: 100%;
    height: 30vh;
    position: relative;
    display: flex;
    align-items: center;
    justify-content: center;
  }
    .radio-body{
padding: 2rem;
    .radio{
      
  display: flex;
  align-items: center;
  color:white;
  .ed-radio{
    margin-right: 8px;
  }
  :deep(.ed-radio__label){
    color:white;
    padding: 0 .8rem;
    font-size: 1.6rem;
  }
}
    }
  
}


</style>