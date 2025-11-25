<template>
  <div class="leftCon">
    <Title text="客户年龄分布情况"></Title>
    <div class="top" v-loading="loadingArr[0]">
          <div class="item" v-for="(item,index) in topNum" :key="index">
             {{ item }}
          </div>
          <span class="ren">人</span>
               
     </div>
     <div class="loading" v-loading="loadingArr[0]">
      <div class="chart" ref="chartRef1" ></div>
     </div>
    <Title text="家庭人口情况" ></Title>
    <div class="loading" v-loading="loadingArr[0]">


    <div class="chart" ref="chartRef2"></div>
  </div>

    <Title text="孩童年龄分布情况"></Title>
    <div class="loading" v-loading="loadingArr[0]">

    <div class="chart" ref="chartRef3"></div>
  </div>

  </div>
</template>
<script setup>
import { formatNumber } from '../../utils'

import { nextTick, onMounted, ref, reactive,watch } from 'vue'
import * as echarts from 'echarts'
import { ageDistribution ,householdPersonnelInfo,ageDistributionChildrenInfo} from '@/api/custom/khhx'

import Title from './title.vue'
import { isMobile } from '@/utils/utils'

const topNum=ref("总计-----")
const loadingArr=reactive([true,true,true])

const props=defineProps({
  projectModel:Array,
  nameObj:Object
})
watch(()=>props.projectModel,(e)=>{
  console.log(props.projectModel)
  getAgeDistribution()
  getHouseholdPersonnelInfo()
  getAgeDistributionChildrenInfo()
})
const getAgeDistribution=()=>{
  loadingArr[0] = true

  ageDistribution({projectList:props.projectModel.map(e=>props.nameObj[e[2]])}).then(res => {
      console.log(res)
    loadingArr[0] = false
    let total=0;
    res.data.forEach(e=>{
      total+=e.taggedQuantity

    })
    topNum.value='总计'+total
    
      updataChart1(res.data[0].subList)

    }).catch(()=>{
      loadingArr[0] = false

    })
}
const getHouseholdPersonnelInfo=()=>{
  loadingArr[1] = true

  householdPersonnelInfo({projectList:props.projectModel.map(e=>props.nameObj[e[2]])}).then(res => {

    loadingArr[1] = false

      updataChart2(res.data.subList)

    }).catch(()=>{
      loadingArr[1] = false

    })
}
const getAgeDistributionChildrenInfo=()=>{
  loadingArr[2] = true

  ageDistributionChildrenInfo({projectList:props.projectModel.map(e=>props.nameObj[e[2]])}).then(res => {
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
  console.log(data)
  const colors=[
        {
        type: 'linear',
        x: 0,
        y: 0,
        x2: 1,
        y2: 0,
        colorStops: [{
            offset: 0, color: '#00FFF6' // 0% 处的颜色
        }, {
            offset: 1, color: '#28BEFF' // 100% 处的颜色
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
    xAxis: {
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
    color: ['rgba(18, 155, 255, 1)'],
    yAxis: {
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
        color:"#fff"
      },
      // data: ['小于18岁', '19-39岁', '40-49岁', '50-59岁', '60-69岁', '70-79岁', '89岁以上']
      data: data.map(e=>e.labelName)
    },
    series: [
      {
        name: '人数',
        type: 'bar',
        barWidth:8,
        data: data.map((e,index)=>{
          return{
            value:e.taggedQuantity,itemStyle:{color:colors[index%2==0?0:1]}
          }
        })          
      }
    ]
  }
  myChart1.clear()

  myChart1.setOption(option)
}
const updataChart2 = (data) => {
  const option2 = {
    tooltip: {
      trigger: 'item',
      formatter: function (params) {
        return `${params.marker} <br/> ${params.name}: ${(params.value)}`
      }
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
        radius: ['30%', '50%'], // 内半径和外半径
        center:["50%","60%"],
        label: {
          show: true,
          formatter: '{d}%', // 显示标签名称和百分比
          fontSize: isMobile() ? 24 : 12,
          overflow: 'truncate',
          color: '#fff'
        },
        labelLine: {
          show: true,
          length: isMobile() ? 8 : 4, // 第一段线的长度
          length2: isMobile() ? 8 : 4 // 第二段线的长度
        },
        // itemStyle: {
        //   borderColor: '#091c2e', // 间隔的颜色
        //   borderWidth: 3 // 扇形之间的间隔宽度
        // },
        data: data.map(e=>{
          return {name:e.labelName,value:e.taggedQuantity}
        })
      }
    ],
    // graphic: [
    //   {
    //     type: 'text',
    //     left: 'center',
    //     top: 'center', // 控制第一行的位置
    //     style: {
    //       text: '设备\n台数',
    //       fill: 'rgba(255, 255, 255,1)', // 第一行字体颜色
    //       fontSize: isMobile() ? 28 : 14,
    //       fontWeight: 'bold'
    //     }
    //   }
    // ]
  }
  myChart2.clear()

  // 使用配置项生成图表
  myChart2.setOption(option2)
}
const updataChart3=(data)=>{
  const option = {
    grid: {
      top: '5%',
      left: '2%',
      right: '10%',
      bottom: '2%',
      containLabel: true
    },
    tooltip: {
    trigger: 'axis'
  },
  xAxis: {
    type: 'category',
    boundaryGap: false,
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
        color:"#fff",
        rotate: -45 ,// 旋转角度，单位为度
        formatter: function (value) {
          var maxLength = 4;
          if (value.length > maxLength) {
            return value.substring(0, maxLength) + '...';
          } else {
            return value;
          }
        }
      },
    // data: ['0-3\n婴儿','4-6\n幼儿','小学','初中','高中','大学','其他']
    data:data.map(e=>{
      console.log(e.labelName)
      // let result="";
      //   for (let i = 0; i < e.labelName.length; i++) {
      //     if (i > 0 && i % 2 === 0) {
      //       result += '\n';
      //     }
      //     result += str[i];
      //   }
        // console.log(result)
        return e.labelName
    }),
    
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
  series: [
    {
      data:data.map(e=>e.taggedQuantity)   ,
      type: 'line',
      itemStyle:{
             opacity:0
      },
      lineStyle:{
        color:"#159AFF"
      },
      areaStyle: {
        color:     {
        type: 'linear',
        x: 0,
        y: 1,
        x2: 0,
        y2: 0,
        colorStops: [{
            offset: 0, color: '#003AFF' // 0% 处的颜色
        }, {
            offset: 1, color: '#159AFF' // 100% 处的颜色
        }],
        global: false // 缺省为 false
      },
      }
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
  getAgeDistribution()
  getHouseholdPersonnelInfo()
  getAgeDistributionChildrenInfo()
  // 响应式调整图表大小
  window.addEventListener('resize', () => {
    myChart1.resize()
    myChart2.resize()
    myChart3.resize()
  })
})
</script>

<style lang="less" scoped>
.leftCon {
  width: 20vw;
  display: flex;
  flex-shrink: 0;
  flex-direction: column;
  color: white;
  
  .top{
    display: flex;
    color: #80BBFF;
    font-size: 2.4rem;
    font-weight: 700;
    justify-content: center;
    align-items: flex-end;
    margin-bottom: 1rem;
    .item{
       margin: 0 .2rem;
       background: #0F2F5E;
       padding: 0 .2rem;
    }
    .ren{
      font-size: 1.2rem;
      color: rgba(255,255,255,.8);
      margin-left: .2rem;
    }

  }
  .chart {
    display: flex;
    // padding-left:5rem;
    justify-content: center;
    align-items: center;
    height: 22vh;
    // background: linear-gradient(180deg, rgba(25, 46, 99, 0) 0%, #192e63 100%);
  }
  .text1 {
    display: flex;
    justify-content: right;
    font-size: 1.4rem;
    margin-top: -2rem;
  }
}
</style>
