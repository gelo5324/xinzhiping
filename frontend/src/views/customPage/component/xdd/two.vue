<template>
        <div class="con">
   
            <div class="left"  v-loading="loadingArr[0]">
                <Title text="销售排名"></Title>
                <div class="left-body">
                <el-radio-group v-model="paiming" @change="paimingChange" class="radio">
                        <el-radio  label="1">商户排名</el-radio>
                        <el-radio  label="2">商品排名</el-radio>
                        
                    </el-radio-group> 
                    <List :obj="leftList" :style="{height: isMobile()?'26vh':'28vh'}"></List>

                  </div>
            </div>
            <div class="center"  v-loading="loadingArr[1]">
                <Title text="项目排名" top="5"></Title>
                <div class="chart" ref="chartRef1"></div>
            </div>
            <div class="right"  v-loading="loadingArr[2]">
                <Title text="分销排名"></Title>
                <div class="right-body">


                <List :obj="rightList" :style="{height: isMobile()?'26vh':'28vh'}"></List>
                </div>

            </div>
        </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import List from "./list.vue"
import * as echarts from 'echarts';
import { getData } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'
import two1  from "../../json/xdd/two1.json";
import two2  from "../../json/xdd/two2.json";
import two3  from "../../json/xdd/two3.json";
import two4 from "../../json/xdd/two4.json";
import { isMobile} from '@/utils/utils'

import 'echarts-liquidfill';
const props=defineProps({
    date:Object
})
const paiming=ref('1')
const loadingArr=reactive([true,true,true])
const paimingChange=(e)=>{
console.log(e)
getData1()
}

const getData1=()=>{
  loadingArr[0]=true;

getData(paiming.value=="1"?two1:two2).then(res=>{
  let dataObj = filterData(paiming.value=="1"?{
            v1:"商户名",
            v2:"销售额",
            v3:"客单价",
            v4:"占比",
          }:{
            v1:"商品名称",
            v2:"浏览量",
            v3:"销售量",
            v4:"销售额",
          },res)
          if(paiming.value=="1"){
            leftList.header=[
              {key:'v1',name:"商户名称"},
              {key:'v2',name:"销售额/元"},
              {key:'v3',name:"客单价/元"},
              {key:'v4',name:"占比"},
            ]
            dataObj.forEach(e=>{
              e.v2=Math.round(e.v2)
              e.v3=Math.round(e.v3)
              e.v4=Math.round(e.v4*100)+"%"
            })
            dataObj.sort((a,b)=>b.v2-a.v2)
          }else{
            leftList.header=[
              {key:'v1',name:"商品名称"},
              {key:'v2',name:"浏览量"},
              {key:'v3',name:"销售量"},
              {key:'v4',name:"销售额/元"},
            ]
            dataObj.forEach(e=>{

              e.v4=Math.round(e.v4)
            })
            dataObj.sort((a,b)=>b.v4-a.v4)
          }
    leftList.list=dataObj
loadingArr[0]=false;

   })
}
watch(()=>props.date,async (find)=>{
    console.log("two",find)
    loadingArr.forEach((e,index)=>loadingArr[index]=true)
    await getOnMounted()

    two1.chartExtRequest.filter[0].value=[find.v1];
    two1.chartExtRequest.filter[1].value=[find.v2];
    two2.chartExtRequest.filter[0].value=[find.v1];
    two2.chartExtRequest.filter[1].value=[find.v2];
    two3.chartExtRequest.filter[0].value=[find.v1];
    two3.chartExtRequest.filter[1].value=[find.v2];


    getData1()
   getData(two3).then(res=>{
      loadingArr[1]=false;
      let dataObj = filterData({
              xmmc:"项目名称",
              xse:"销售额",
              zb:"占比"
          },res)
          dataObj.sort((a,b)=>a.xse-b.xse)
      updataChart1(dataObj) 

   })
   getData(two4).then(res=>{
    let dataObj = filterData({
          xsync:"销售员昵称",
          xsymc:"销售员名称",
          tge:"推广额/元",
          ddl:"订单量",
          zyj:"总佣金/元"
          },res)
          dataObj.forEach(e=>{
            e.tge=Math.round(e.tge)
            e.zyj=Math.round(e.zyj)
          })
          dataObj.sort((a,b)=>b.tge-a.tge)
          rightList.list=dataObj
      loadingArr[2]=false;
   })

})

let leftList=reactive({
    header:[
        {key:'v1',name:"商户名称"},
        {key:'v2',name:"销售额/元"},
        {key:'v3',name:"可单价/元"},
        {key:'v4',name:"占比"},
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
        {key:'xsymc',name:"销售员名称"},
        {key:'tge',name:"推广额/元"},
        {key:'ddl',name:"订单量"},
        {key:'zyj',name:"总佣金/元"},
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

const updataChart1=(data)=>{
    const option = {
    grid: {
      left: '5%', // 图表距离容器左边界的距离
      right: '10%', // 图表距离容器右边界的距离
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
      right: "center", // 图例放在右侧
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
    yAxis: [
    {
        type: 'category',
        data:data.map(e=>e.xmmc),
        // axisPointer: {
        //   type: 'shadow'
        // },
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
    series: [
      {
        name: '销售额',
        type: 'bar',
        data:data.map(e=>e.xse),
        stack: 'total',
        // label: {
        //   show: true,
        //   position: 'top',
        //   color: 'rgba(67, 150, 210, 1)',
        //   formatter: '¥{c}',
        //   fontSize:  isMobile()?16:12
        // },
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
        name: '占比',
        type: 'bar',
        stack: 'total',
        data:data.map(e=>e.zb),
        barMinHeight:5,
        label: {
          show: true,
          position: 'right',
          color: 'rgba(67, 150, 210, 1)',
          formatter: '{c}%',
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
    gap: 1vw;
    .left,.center,.right{
        width: 32vw;
        height: 38vh;
        background: url('../../assets/xdd/itemBg.svg') no-repeat;
        background-size: 100% 100%;
        position: relative;
       .chart{
        width: 100%;
        height: 30vh;
        margin-top: 3rem;
        // background: red;
       }
       
    }
    .left-body,.right-body{
      padding: 2rem;
    }

    .radio{
        flex-shrink: 0;
        margin-right: .5rem;
        border: 1px solid rgba(49, 151, 246, 1);
        :deep(.ed-radio__label){
            color: rgba(49, 151, 246, 1);
            padding: 0 1.5rem;
            font-size: 1.4rem;
        }
        :deep(.ed-radio__input){
            display: none;
        }
        .ed-radio{
            margin-right: 0;
            border-left: 1px solid rgba(49, 151, 246, 1);
            height: 2.4rem;
 
            &:first-child{
                border-left: 0px solid rgba(49, 251, 251, 1);

            }
        }
        :deep(.is-checked){
            background: rgba(49, 151, 246, 0.2);
            .ed-radio__label{
                color: rgba(255, 255, 255, 1);

            }
        }
    }
}

</style>
