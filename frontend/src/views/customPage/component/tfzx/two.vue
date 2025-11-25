<template>
          <div class="con">
            <div class="left" v-loading="loadingArr[0]">
                <Title text="到期续签"></Title>
                <div class="chart" ref="chartRef"></div>
              <div class="jin">
                  <div class="yusuan">已续签<span>{{ leftData.yxq }}个</span></div>
                  <div class="shiji">到期<span>{{ leftData.dq }}万</span></div>
              </div>
              <div class="jin2">
                  <div class="item">
                     <div class="value">{{ leftData.yxqgm }}</div>
                     <div class="name">已续签管面/万㎡</div>
                  </div>
                  <div class="item">
                     <div class="value">{{ leftData.gmxz }}</div>
                     <div class="name">管面新增/万㎡</div>
                  </div>
              </div>
            </div>
            <div class="center" v-loading="loadingArr[1]">
                <Title text="业绩构成"></Title>
                <div class="chart-body">
                  <div class="chart" ref="chartRef2"></div>
                  <div class="chart" ref="chartRef3"></div>
                </div>

            </div>
            <div class="right" v-loading="loadingArr[2]">
                <Title text="排行榜" top="（按完成率排名）"></Title>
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
        {key:'xmmc',name:"部门"},
        {key:'dqrzl',name:"预算/万㎡"},
        {key:'rzlts',name:"实际/万㎡"},
        {key:'hb',name:"完成率"},
    ],
    list:[
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
        {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},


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
  const option= {
    title:{
        text:"续签完成率",
        textStyle:{
            color:"white",
            fontSize:12,
        },
        top:"50%",
        left:"center",
    },

    series: [
      {
        type: 'gauge',
        startAngle: 180,
        endAngle: 0,
        radius: '100%',
        center: ['50%', '80%'],
        pointer:{
            show:false

        },
        progress: {
          show: true,
          width: 15,
          roundCap:true,
          itemStyle:{
            color:{
                    type: 'linear',
                    x: 0,
                    y: 0,
                    x2: 0,
                    y2: 1,
                    colorStops: [{
                        offset: 0, color: 'rgba(23, 229, 229, 1)' // 0% 处的颜色
                    }, {
                        offset: 1, color: 'rgba(34, 118, 252, 1)' // 100% 处的颜色
                    }],
                    global: false // 缺省为 false
                    }
     }
        },
        axisLine: {
            roundCap:true,
          lineStyle: {
            width: 8,
            color:[[1,"#1e2b44"]]
          }
        },
        axisTick: {
          show: false
        },
        splitLine: {
          length: 0,
          lineStyle: {
            width: 2,
            color: '#999'
          }
        },
        axisLabel: {
          show: false,
          distance: 5,
          color: '#999',
          fontSize: 20
        },
        anchor: {
          show: false,
          showAbove: true,
          size: 15,
          itemStyle: {
            borderWidth: 10
          }
        },
        title: {
          show: false
        },
        detail: {
          valueAnimation: true,
          fontSize: 22,
          color: 'rgba(0, 255, 117, 1)',
          offsetCenter: [0, "-10%"],
          formatter: '{value}%'
        },
        data: [
          {
            value: leftData.value,
          }
        ]
      }
    ]
  }
  
  myChart.setOption(option)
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
            value: 111111,
            itemStyle: {
              color: 'rgba(34, 118, 252, 1)'
            },
            name: '物管'
          },
          {
            value:11106,
            itemStyle: {
              color: 'rgba(36, 255, 200, 1)'
            },
            name: '投发'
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
      left: "1%", // 图表距离容器左边界的距离
      right: "10%", // 图表距离容器右边界的距离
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
      data: topData.map(e=>e.name),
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
    }
  ],
  series: [
    {
      name: '投发',
      type: 'bar',
      data: topData.map(e=>e.tf),
      // label:{
      //   show:true,
      //   position:"top",
      //   color:"#fff",
      //   fontSize:isMobile()?18:12

    
      // },
      barWidth:18,
        barGap:"50%"
    },
    {
      name: '物管',
      type: 'bar',
      data: topData.map(e=>e.wg),

      // label:{
      //   show:true,
      //   position:"top",
      //   color:"#fff",
      //   fontSize:isMobile()?18:12
      // },
      barWidth:18,
      barGap:"50%"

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

    }
    .left{
      width:20.2vw;
      .chart{
        width: 100%;
        height: 50%;
    }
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
      width: 43.2vw;
      .chart-body{
        display: flex;

        .chart{
          width: 50%;
          height: 29vh;
        }
      }

    }
    .right{
      width: 32.2vw;
    }

}

    
</style>
