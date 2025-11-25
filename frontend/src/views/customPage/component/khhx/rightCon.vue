<template>
  <div class="rightCon">
       <Title  text="职业类型分布情况"></Title>
       <div class="loading" v-loading="loadingArr[0]">

       <div class="chart" ref="chartRef1"></div>
      </div>
         <Title  text="车辆购置情况" style="margin-top: 1rem" ></Title>
         <div class="loading" v-loading="loadingArr[1]">

         <div class="chart" ref="chartRef2"></div>
        </div>
         <Title  text="养宠情况"></Title>
         <div class="loading" v-loading="loadingArr[2]">

         <div class="chart" ref="chartRef3" ></div>
           
        </div>
  </div>
</template>
<script setup>
import { nextTick, onMounted, ref, reactive,watch } from 'vue'
import * as echarts from 'echarts'
import {formatNumber,formatNumber2} from '../../utils'
import Title  from "./title.vue";
import { isMobile} from '@/utils/utils'

import { occupationalDistributionInfo ,carPurchaseInfo,raisePetsInfo} from '@/api/custom/khhx'

const loadingArr=reactive([true,true,true])

const props=defineProps({
  projectModel:Array,
  nameObj:Object
})
watch(()=>props.projectModel,(e)=>{
  console.log(props.projectModel)
  getOccupationalDistributionInfo()
  getCarPurchaseInfo()
  getRaisePetsInfo()
})

const getOccupationalDistributionInfo=()=>{
  loadingArr[0] = true

  occupationalDistributionInfo({projectList:props.projectModel.map(e=>props.nameObj[e[2]])}).then(res => {
    console.log(res)
    loadingArr[0] = false
    
      updataChart1(res.data.subList)

    }).catch(()=>{
      loadingArr[0] = false

    })
}
const getCarPurchaseInfo=()=>{
  loadingArr[1] = true

  carPurchaseInfo({projectList:props.projectModel.map(e=>props.nameObj[e[2]])}).then(res => {
    console.log(res)
    loadingArr[1] = false
    
      updataChart2(res.data.subList)

    }).catch(()=>{
      loadingArr[1] = false

    })
}
const getRaisePetsInfo=()=>{
  loadingArr[2] = true

  raisePetsInfo({projectList:props.projectModel.map(e=>props.nameObj[e[2]])}).then(res => {
    console.log(res)
    loadingArr[2] = false
    
      updataChart3(res.data.subList)

    }).catch(()=>{
      loadingArr[2] = false

    })
}
const chartRef1 = ref(null) // 引用图表的 DOM 容器
const chartRef2 = ref(null) // 引用图表的 DOM 容器
const chartRef3 = ref(null) // 引用图表的 DOM 容器

const updataChart1 = (data) => {
  const colors=[
        {
        type: 'linear',
        x: 0,
        y: 0,
        x2: 0,
        y2: 1,
        colorStops: [{
            offset: 1, color: 'rgba(21, 154, 255, 0.1)' // 0% 处的颜色
        }, {
            offset: 0, color: 'rgba(21, 154, 255, 1)' // 100% 处的颜色
        }],
        global: false // 缺省为 false
      },
      {
        type: 'linear',
        x: 0,
        y: 0,
        x2: 1,
        y2: 0,
        colorStops: [{
            offset: 0, color: '#4E9CFF' // 0% 处的颜色
        }, {
            offset: 1, color: '#2857FF' // 100% 处的颜色
        }],
        global: false // 缺省为 false
      },
  ]
  const option = {
    title: {
      // text:"总人数111",
      // top:"0",
      // right:"5%",
      // textStyle:{
      //   fontSize:12,
      //   color:"#fff"
      // }
    },
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      },
      formatter:function(e){
        return `${e[0].name.replace('\n',"")}<br><span style="display:inline-block;margin-right:4px;border-radius:10px;width:10px;height:10px;background-color:rgba(21, 154, 255, 1);"></span>${e[0].seriesName}  ${e[0].value}`
      }
    },
    legend: { show: false },
    grid: {
      top: '5%',
      left: '2%',
      right: '10%',
      bottom: '2%',
      containLabel: true
    },
    yAxis: {
      type: 'value',
      axisLine:{
        show:true,
        lineStyle:{
          type:"dotted",
          color:"rgba(255,255,255,0.3)"
        }
      },
      splitLine:{
        lineStyle:{
          type:"dotted",
          color:"rgba(255,255,255,0.3)"
        }
      },
      axisLabel:{
        color:"#fff"
      }
    },
    color: ['red'],
    xAxis: {
      type: 'category',
      axisLine:{
        show:true,
        lineStyle:{
          type:"dotted",
          color:"rgba(255,255,255,0.3)"
        }
      },
      axisTick:{
        show:false,
      },
      splitLine:{

        show:false,
      },
      axisLabel:{
        color:"#fff",
        fontSize:10,
        rotate: -45, // 旋转角度，单位为度
        formatter: function (value) {
          var maxLength = 4;
          if (value.length > maxLength) {
            return value.substring(0, maxLength) + '...';
          } else {
            return value;
          }
        }
      },
      // data: ['全职\n妈妈', '退休\n老人', '学生\n一族', '50-59\n岁', '医护\n人员', '自由\n职业者']
      data: data.map(e=>e.labelName)
    },
    series: [
      {
        name: '人数',
        type: 'bar',
        barWidth:16,
        data: data.map((e,index)=>{
          return{
            value:e.taggedQuantity,itemStyle:{color:colors[0]}
          }
        })  
      }
    ]
  }
  myChart1.clear()

  myChart1.setOption(option)
}
const updataChart2 = (data) => {
  const  option = {

tooltip: {
    trigger: 'item',
},
legend:{
      show:true,
      top:"0",
      itemWidth:8,
      itemHeight:5,
      textStyle:{
        fontSize:12,
        color:"#fff"
      }

    },
    color:[ "#0092FF","#1FE0FF","#08DF7F","#92FF7B","#FEE17D","#FE957D"],

series: [
  {
    type: 'pie',
    radius:"50%",
    label: {
      show: true,
      formatter: '{d}%', // 显示标签名称和百分比
      fontSize: 12,
      color: '#fff'
    },
    
    labelLine: {
      show: true,
      
      // length: 6, // 第一段线的长度
      // length2: 6 // 第二段线的长度
    },
    data: data.map((e,index)=>{
          return{
            value:e.taggedQuantity,name:e.labelName}
          
        })  
  }
]
}
myChart2.clear()

  // 使用配置项生成图表
  myChart2.setOption(option)
}
const updataChart3=(data)=>{
  const option = {
  legend: {
    top: 'bottom',
    left:"center",
    textStyle:{
      color:"#fff"
    }
  },
  tooltip: {
    trigger: 'item',
},
color:[ "#0092FF","#1FE0FF","#08DF7F","#92FF7B","#FEE17D","#FE957D","#B67381"],
legend:{
      show:true,
      top:"0",
      itemWidth:8,
      itemHeight:5,
      textStyle:{
        fontSize:12,
        color:"#fff"
      }

    },

  series: [
    {
      // name: 'Nightingale Chart',
      type: 'pie',
      radius: ["10%", "60%"],
      center: ['50%', '60%'],
      roseType: 'area',
      itemStyle: {
        borderRadius: 0
      },
      label: {
          show: true,
          formatter: '{d}%', // 显示标签名称和百分比
          fontSize: 12,
            color: '#fff'
      },
      data: data.map((e,index)=>{
          return{
            value:e.taggedQuantity,name:e.labelName}
          
        })  
    }
  ]
};
myChart3.clear()
myChart3.setOption(option)
}
let myChart1, myChart2, myChart3
onMounted(async () => {
  myChart1 = echarts.init(chartRef1.value)
  myChart2 = echarts.init(chartRef2.value)
  myChart3 = echarts.init(chartRef3.value)
  getOccupationalDistributionInfo()
  getCarPurchaseInfo()
  getRaisePetsInfo()
  // 响应式调整图表大小
  window.addEventListener('resize', () => {
    myChart1.resize()
    myChart2.resize()
    myChart3.resize()
  })
})
</script>

<style lang="less" scoped>
.rightCon {
  width: 20vw;
  display: flex;
  flex-direction: column;
  color: white;
  flex-shrink: 0;


  .chart {
    display: flex;
    // padding-left:5rem;
    justify-content: center;
    align-items: center;
    height: 23vh;
  }
  

}
</style>
