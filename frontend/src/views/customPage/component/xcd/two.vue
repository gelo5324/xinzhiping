<template>
        <div class="con">
   
            <div class="left"  v-loading="loadingArr[0]">
                <Title text="充值统计环比分析"></Title>
                <div class="chart" ref="chartRef1"></div>
            </div>
            <div class="center"  v-loading="loadingArr[1]">
                <Title text="盈利排名"></Title>
      
                <List :obj="centerList"></List>
            </div>
            <div class="right"  v-loading="loadingArr[2]">
                <Title text="插座使用率排名"></Title>
                <List :obj="rightList"></List>

            </div>
        </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import List from "./list.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'
import two1  from "../../json/xcd/two1.json";
import two2  from "../../json/xcd/two2.json";
import two3  from "../../json/xcd/two3.json";
import { isMobile} from '@/utils/utils'

import 'echarts-liquidfill';
const props=defineProps({
    date:Object
})

const loadingArr=reactive([true,true,true])

watch(()=>props.date,async (find)=>{
    console.log("two",find)
    loadingArr.forEach((e,index)=>loadingArr[index]=true)
    await getOnMounted()

    // two2.chartExtRequest.filter[1].value=[find.v1]  
    // two2.chartExtRequest.filter[2].value=[find.v2]  

    // two3.chartExtRequest.filter[1].value=[find.v1]  
    // two3.chartExtRequest.filter[2].value=[find.v2]  

    const allReqMap={
    start_day:find.v1,
    end_day:find.v2,
    dateType:find.v4,
    start_last:find.v5,
    end_last:find.v6,
  };
   const allReq=[two2,two3]
   allReq.forEach(e=>{
      e.chartExtRequest.filter.forEach((filter,index)=>{
        const fieldIds=filter.fieldId.split("|");
        filter.value=[allReqMap[fieldIds[fieldIds.length-1]]]
      })
   })

    getDataFilter(two1).then(res=>{
      let dataObj= filterData({
            time:"total_time",
            czje:"充值金额",
            cdje:"充电金额"
          },res)
console.log(dataObj)
      updataChart1(dataObj)
      loadingArr[0]=false;
   })

   getDataFilter(two2).then(res=>{
      let dataObj= filterData({
        
    xmmc:"project_name",
    czje:"充值金额",
    cdje:"充电金额",
    // cdds:"充电度数",
    df:"charge",
    yl:"盈利率"

          },res)
          dataObj.sort((a,b)=>b.yl-a.yl)
          dataObj.forEach(e=>{
            e.yl=Math.round(e.yl*100)+"%"
            e.czje=Math.round(e.czje)
            e.cdje=Math.round(e.cdje)
            e.df=parseFloat(parseFloat(e.df).toFixed(2))
          })
          centerList.list=dataObj
      loadingArr[1]=false;
   })
   getDataFilter(two3).then(res=>{
      let dataObj= filterData({
        
        
    xmmc:"项目名称",
    dc:"单插座日均收入/元",
    cd:"充电时长/小时",
    l:"插座使用率"

          },res)
          dataObj.sort((a,b)=>b.l-a.l)
          dataObj.forEach(e=>{
            e.l=Math.round(e.l*100)+"%"
            e.dc=parseFloat(e.dc).toFixed(2)
            e.cd=parseFloat(e.cd)
          })
          rightList.list=dataObj
      loadingArr[2]=false;
   })

})

let centerList=reactive({
    header:[
        {key:'xmmc',name:"项目名称"},
        {key:'czje',name:"充值金额/元"},
        {key:'cdje',name:"充电金额/元"},
        // {key:'cdds',name:"电费支出/元"},
        {key:'df',name:"电费支出/元"},
        {key:'yl',name:"盈利率"},
    ],
    // list:[
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},


    // ]
   }
)
let rightList=reactive({
    header:[
        {key:'xmmc',name:"项目名称"},
        {key:'dc',name:"单插座平均收入/元"},
        {key:'cd',name:"充电时长/小时"},
        {key:'l',name:"插座使用率"},
    ],
    // list:[
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10",hb:"-11"},


    // ]
   }
)

const dataHb=ref([-6,0])
const chartRef1=ref(null);
const chartRef2=ref(null);
const chartRef3=ref(null);
const chartRef4=ref(null);
let myChart,myChart2,myChart3,myChart4;
let isonMounted=false;
const getOnMounted=async ()=>{
   await new Promise((resolve=>{
   let sss= setInterval(()=>{
    if(isonMounted){
      resolve()
    }
    },100)
   }))
}

const updataChart1=(dataObj)=>{
    const option = {
    grid: {
      left: '5%', // 图表距离容器左边界的距离
      right: '5%', // 图表距离容器右边界的距离
      top: '15%', // 图表距离容器上边界的距离
      bottom: '0%', // 图表距离容器下边界的距离
      containLabel: true // 是否包含坐标轴的刻度标签
    },
    color: ['rgba(18, 155, 255, 1)'],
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
    right: "5%", // 图例放在右侧
    itemWidth: isMobile()?20:10, // 图例图标的宽度
      itemHeight:  isMobile()?20:10, // 图例图标的高度
      symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）
    textStyle:{
        color:"#fff",
        fontSize:  isMobile()?24:12

    }
  },
    xAxis: [
      {
        type: 'category',
        data:dataObj.map(e=>e.time),
        axisPointer: {
          type: 'shadow'
        },
        axisLabel: {
          color: 'rgba(67, 150, 210, 1)',
          fontSize:  isMobile()?24:12
        },
        axisLine: {
            lineStyle: {
            // type: 'dashed', // 设置为虚线
            color: 'rgba(49, 151, 246, .5)'
          },
          show: true
        },
        axisTick: {
          show: false
        },
        splitLine: {}
      }
    ],
    yAxis: [
      {
        type: 'value',
        axisLabel: {
          color: 'rgba(67, 150, 210, 1)',
          fontSize:  isMobile()?24:12
        },
        axisLine: {
          lineStyle: {
            // type: 'dashed', // 设置为虚线
            color: 'rgba(49, 151, 246, .5)'
          },
          show: true
        },
        splitLine: {
          show: false,
          lineStyle: {
            type: 'dashed', // 设置为虚线
            color: 'rgba(255,255,255,0.2)'
          }
        }
      },
    ],
    series: [
      {
        name: '充值金额(元)',
        type: 'bar',
        data:dataObj.map(e=>e.czje),
        label: {
          show: false,
          position: 'top',
          color: 'rgba(67, 150, 210, 1)',
          formatter: '¥{c}',
          fontSize:  isMobile()?16:12
        },
        itemStyle: {
        normal: {
          color: new echarts.graphic.LinearGradient(
            0, 0, 0, 1, // 渐变方向，从上到下
            [
              { offset: 0, color: 'rgba(0, 147, 221, 1)' }, // 0% 处的颜色
              { offset: 1, color: 'rgba(0, 88, 255, 0.2)' } // 100% 处的颜色
            ]
          )
        }
        },
        barWidth: 10,
        barGap: '80%'
      },
      {
        name: '充电金额(元)',
        type: 'bar',
        data:dataObj.map(e=>e.cdje),
        label: {
          show: false,
          position: 'top',
          color: 'rgba(67, 150, 210, 1)',
          formatter: '¥{c}',
          fontSize:  isMobile()?16:12
        },
        itemStyle: {
        normal: {
          color: new echarts.graphic.LinearGradient(
            0, 0, 0, 1, // 渐变方向，从上到下
            [
              { offset: 0, color: 'rgba(194, 244, 255, .9)' }, // 0% 处的颜色
              { offset: 1, color: 'rgba(0, 160, 170, 1)' } // 100% 处的颜色
            ]
          )
        }
        },
        barWidth: 10,
        barGap: '80%'
      }
    ]
  }
  myChart.setOption(option)

}

onMounted(async () => {
 
 myChart = echarts.init(chartRef1.value)




window.addEventListener('resize', () => {
  myChart.resize()

})
isonMounted=true
})


</script>
<style lang="less" scoped>
.con{
    display: flex;
    gap: 3rem;
    .left,.center,.right{
        width: 32vw;
        height: 44vh;
        background: url('../../assets/xcd/itemBg.svg') no-repeat;
        background-size: 100% 100%;
        position: relative;
       .chart{
        width: 100%;
        height: 36vh;
        margin-top: 3rem;
        // background: red;
       }
       
    }
}

</style>
