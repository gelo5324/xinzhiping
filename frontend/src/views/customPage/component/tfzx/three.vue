<template>
          <div class="con">
            <div class="left" v-loading="loadingArr[0]">
                <Title text="A类客户流失"></Title>
                <div class="chart" ref="chartRef"></div>
            </div>
            <div class="center" v-loading="loadingArr[1]">
                <Title text="客户分析"></Title>
                  <div class="chart" ref="chartRef2"></div>

            </div>
            <div class="center" v-loading="loadingArr[1]">
                <Title text="商机与蓄水分析"></Title>
                  <div class="chart" ref="chartRef3"></div>

            </div>
            <div class="right" v-loading="loadingArr[2]">
                <Title text="重点项目监测" ></Title>
                <List :obj="rightList" :style="{height: isMobile()?'26vh':'28vh'}"></List>
            </div>
        </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import TwoItem from "./TwoItem.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'
import two1  from "../../json/xcd/two1.json";
import { isMobile} from '@/utils/utils'
import List from "./list.vue"

const leftData=reactive({
  yxq:"10",
  dq:"10",
  value:100,
  yxqgm:100,
  gmxz:100,
})
const dateRatio=ref("1")
const dateChange=(e)=>{

  console.log(e);
  getData()
}
const qudaoChange=(e)=>{
  console.log(e)
  getData2()
}

const qudao=ref("1")
const props=defineProps({
    date:Object,
    dateM:Object
})
const loadingArr=reactive([true,true,true,true])

let rightList=reactive({
    header:[
        {key:'xmmc',name:"项目"},
        {key:'dqrzl',name:"面积/万㎡"},
        {key:'rzlts',name:"合同额/万元"},
        {key:'hzfs',name:"合作方式"},
        {key:'hb',name:"完成率"},
        
    ],
    list:[
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hzfs:"全委",hb:"11"},
    ]
   }
)


const getData=()=>{
  loadingArr.forEach((e,index)=>{loadingArr[index]=true})
   getDataFilter(two1).then(e=>{
    loadingArr[0]=false;
    loadingArr[1]=false;
    loadingArr[2]=false;
    loadingArr[3]=false;
   })
}
const getData2=()=>{
  loadingArr.forEach((e,index)=>{loadingArr[index]=true})
   getDataFilter(two1).then(e=>{
    loadingArr[0]=false;
    loadingArr[1]=false;
    loadingArr[2]=false;
    loadingArr[3]=false;
   })
}
watch(()=>props.date,async (find)=>{
    console.log("twodate",find)
  getData()
},{immediate:true})
watch(()=>props.dateM,async (find)=>{
    console.log("twodateM",find)
    // getData()

},{immediate:true})



const chartRef=ref(null)
const chartRef2=ref(null)
const chartRef3=ref(null)
let myChart,myChart2,myChart3;
const updataChart1=()=>{
  const option = {
    grid: {
      left: "5%", // 图表距离容器左边界的距离
      right: "5%", // 图表距离容器右边界的距离
      top: "20%", // 图表距离容器上边界的距离
      bottom: "5%", // 图表距离容器下边界的距离
      containLabel: true, // 是否包含坐标轴的刻度标签
    },
    color:["rgba(28, 118, 253, 1)","rgba(76, 201, 255, 1)"],
  tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'cross',
      crossStyle: {
        color: '#999'
      }
    }
  },
  legend: {
    show:true,
    top: "5%", // 图例放在右侧
    right: "5%", // 图例放在右侧
      itemWidth: 10, // 图例图标的宽度
      itemHeight: 10, // 图例图标的高度
      symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）
    textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
  },
  xAxis: [
    {
      type: 'category',
      data: ["一季度","二季度","三季度","四季度"],
      axisPointer: {
        type: 'shadow'
      },
      axisLabel:{
        color:"#fff",
        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
      },
      axisLine:{
        color:"#000",
        show:true,
      }, 
      axisTick:{
        show:false,
      },
      splitLine:{
      }
    }
  ],
  yAxis: [
    {
      type: 'value',
      axisLabel: {
        color:'rgba(255, 255, 255, 1)',
        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
      },
      axisLine:{
        lineStyle: {
          // type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
        show:true,
      }, 
      splitLine: {
        show: true,
        lineStyle: {
          type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
      },
    },
    {
      type: 'value',
      axisLabel: {
        color:'rgba(255, 255, 255, 1)',
        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
      },
      axisLine:{
        lineStyle: {
          // type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
        show:true,
      }, 
      splitLine: {
        show: true,
        lineStyle: {
          type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
      },
    }
  ],
  series: [
    {
      name: 'A类客户',
      type: 'bar',
      data: [11,22,33,44],
      barWidth:18,
        barGap:"50%"
    },
    {
      name: '流失率',
      type: 'line',
      yAxisIndex: 1,
      data:[1,19,23,15,17],
      itemStyle:{
        color:"rgba(255, 122, 0, 1)"
      }
    }
  ]
};
  myChart.setOption(option);
}
const updataChart2=()=>{
    const option = {

    tooltip: {
        trigger: 'item',
    },
    
    series: [
      {
        type: 'pie',
        radius:"60%",
        label: {
          show: true,
          formatter: '{b}\n{c}  {d}%', // 显示标签名称和百分比
          fontSize: 12,
          color: '#fff'
        },
        labelLine: {
          show: true,
          
          // length: 6, // 第一段线的长度
          // length2: 6 // 第二段线的长度
        },
        data: [
          {
            value: 111,
            itemStyle: {
              color: 'rgba(34, 118, 252, 1)'
            },
            name: 'A类/个'
          },
          {
            value:111,
            itemStyle: {
              color: 'rgba(36, 255, 200, 1)'
            },
            name: 'B类/个'
          },
          {
            value: 111,
            itemStyle: {
              color: 'rgba(255, 182, 40, 1)'
            },
            name: 'C类/个'
          },
          {
            value:111,
            itemStyle: {
              color: 'rgba(171, 70, 251, 1)'
            },
            name: 'D类/个'
          }
        ]
      }
    ]
  }
  myChart2.setOption(option)

}
const topData=[
  {name:"投发",tf:20,wg:30},
  {name:"物管",tf:20,wg:30},
]
const updataChart3=()=>{
  const option = {
    grid: {
      left: "5%", // 图表距离容器左边界的距离
      right: "5%", // 图表距离容器右边界的距离
      top: "25%", // 图表距离容器上边界的距离
      bottom: "5%", // 图表距离容器下边界的距离
      containLabel: true, // 是否包含坐标轴的刻度标签
    },
    color:["rgba(28, 118, 253, 1)","rgba(76, 201, 255, 1)"],
  tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'cross',
      crossStyle: {
        color: '#999'
      }
    }
  },
  legend: {
    show:true,
    top: "5%", // 图例放在右侧
    right: "5%", // 图例放在右侧
      itemWidth: 10, // 图例图标的宽度
      itemHeight: 10, // 图例图标的高度
      symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）
    textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
  },
  xAxis: [
    {
      type: 'category',
      data: ["一季度","二季度","三季度","四季度"],
      axisPointer: {
        type: 'shadow'
      },
      axisLabel:{
        color:"#fff",
        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
      },
      axisLine:{
        color:"#000",
        show:true,
      }, 
      axisTick:{
        show:false,
      },
      splitLine:{
      }
    }
  ],
  yAxis: [
    {
      type: 'value',
      axisLabel: {
        color:'rgba(255, 255, 255, 1)',
        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
      },
      axisLine:{
        lineStyle: {
          // type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
        show:true,
      }, 
      splitLine: {
        show: true,
        lineStyle: {
          type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
      },
    },
    {
      type: 'value',
      axisLabel: {
        color:'rgba(255, 255, 255, 1)',
        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
      },
      axisLine:{
        lineStyle: {
          // type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
        show:true,
      }, 
      splitLine: {
        show: true,
        lineStyle: {
          type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
      },
    }
  ],
  series: [
    {
      name: '蓄水/万元',
      type: 'bar',
      data:[11,22,33,44],
      // barWidth:18,
        // barGap:"50%"
    },
    {
      name: '商机/万元',
      type: 'bar',
      data:[11,22,33,44],
      // barWidth:18,
      // barGap:"50%"

    },
    {
      name: '立项/万元',
      type: 'bar',
      data:[11,22,33,44],
      // barWidth:18,
      // barGap:"50%"

    },
    {
      name: '签约/万元',
      type: 'bar',
      data:[11,22,33,44],
      // barWidth:18,
      // barGap:"50%"

    },
    {
      name: '占比',
      type: 'line',
      yAxisIndex: 1,
      data:[1,19,23,15,17],
      itemStyle:{
        color:"rgba(255, 122, 0, 1)"
      }
    }
  ]
};
  myChart3.setOption(option);
}

  onMounted(async () => {
 
   myChart = echarts.init(chartRef.value)
   myChart2 = echarts.init(chartRef2.value)
   myChart3 = echarts.init(chartRef3.value)

   updataChart1()
   updataChart2()
   updataChart3()

  window.addEventListener('resize', () => {
    myChart.resize()
    myChart2.resize()
    myChart3.resize()
  })
})

</script>
<style lang="less" scoped>
.con{
    display: flex;
    border-radius: .6rem;
    gap: 1vw;
    position: relative;
    .left,.center,.right{
      height: 32.8vh;
      background: linear-gradient(180deg, rgba(0, 40, 83, 0.1) 0%, rgba(0, 40, 83, 0.5) 100%);
      border: 1px solid rgba(0, 106, 211, .3);
      .chart{
        width: 100%;
        height: 30vh;
    }
    }
    .left{
      width:20.2vw;

    .jin{
        display: flex;
        justify-content: center;
        font-size: 1.2rem;
        color: rgba(106, 171, 248, 1);
        gap: 3rem;
        span{
            color: white;
            margin-left: .5rem;
        }
    }
    .jin2{
      display: flex;
      justify-content: space-between;
      padding: 0 7rem;
      .item{
        display: flex;
        flex-direction:column;
        align-items: center;
        margin-top: 2rem;
        .value{
          font-size: 2rem;
          color:rgba(25, 254, 254, 1);
        }
        .name{
          color:rgba(255, 255, 255, 1);
          font-size: 1.2rem;
        }
      }
    }

    }
    .center{
      width: 21.1vw;


   

    }
    .right{
      width: 32.2vw;
    }

}

    
</style>
