<template>
        <div class="con">
            <div class="left">
                <Title text="总览"></Title>
                <div class="center-body">

                  <div class="chart-body" v-loading="loadingArr[0]">
                  <div class="chart" ref="chartRef">

                  </div>
                </div>
                  <div class="item-body"  v-loading="loadingArr[0]">
                     <OneItem  v-for="(item,index) in topObj" :key="index" :obj="item" ></OneItem>
                </div>
                </div>
            
            </div>
       
        </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import OneItem from "./oneItem.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2,getLastDayOfMonth} from '../../utils'
import reqJson  from "@/views/customPage/json/gdzcqhtj/one.json";

import { isMobile} from '@/utils/utils'


const loadingArr=reactive([true,false,false,false,false])

const topObj=reactive([
  {name:"累计可售工抵 (万元）",value:0},
  {name:"累计去化 (万元）",value:0,descText:"累计回款（万元）：",descValue:0},
  {name:"货值损溢 (万元）",value:0},
  {name:"现有货值-可售 (万元）",value:0,url:"/#/custom/xyhzbb/4r4PRZUf?isSalable="+encodeURIComponent("是")},

])
const getList=()=>{
  loadingArr[0]=true
  getDataFilter(reqJson).then(res=>{
    console.log(res)
    const dataObj=filterData(undefined,res)[0]
    loadingArr[0]=false
    topObj[0].value=Math.round(dataObj['累计去化'])+Math.round(dataObj['货值损益'])+Math.round(dataObj['现有货值-可售'])
    topObj[1].value=Math.round(dataObj['累计去化'])
    topObj[1].descValue=Math.round(dataObj['销售回款'])
    topObj[2].value=Math.round(dataObj['货值损益'])
    topObj[3].value=Math.round(dataObj['现有货值-可售'])
    updataChart()
  })
}
const color=[
"rgba(34, 118, 252, 1)",
"rgba(54, 255, 243, 1)",
"rgba(195, 34, 252, 1)",
"rgba(119, 111, 255, 1)",
]
const updataChart=()=>{
  const option = {
    color:color,
    legend: {
      show: true,
      data: ['现有货值-可售','累计去化' ,'货值损溢'],
      itemWidth: isMobile()?20:10, // 图例图标的宽度
      itemHeight:  isMobile()?20:10, // 图例图标的高度
      orient: 'vertical',
      top: 'center',
      left: "70%",
      textStyle: {
        color: '#fff',
        fontSize:  isMobile()?20:10
      },
    //   formatter: function(name) {
    // let data = option.series[0].data; // 假设所有图例项都属于第一个系列
    // let value = data.find(item => item.name === name)?.value;
    // return `${name}: ${value}万元`; // 返回图例名称和数值
  // }
    },
    tooltip: {
        trigger: 'item',
    },
    title:{
      text:'{percent|'+formatNumber(topObj[0].value)+'}\n{label|万元}',
      top:"center",
      left:"34.5%",
      textAlign:"center",
      // textVerticalAlign:"middle",
      textStyle: { // 文字配置
        color: "rgb(255,255,255)", // 文字颜色
        fontSize:  isMobile()?30:15, // 字号
        align: "center", // 对齐方式
        rich: {
        percent: {
          textAlign: 'center',

          fontSize: 20,
          fontWeight: 'bold',
        },
        label: {
          textAlign: 'center',
          fontSize: 14,
          padding:[5,0,0,0]
        }
      }
      }
    },

    series: [
      {
        type: 'pie',
        radius: ['50%', '70%'],
        center:["35%","50%"],
        //   avoidLabelOverlap: false,
        //   roundCap: true, // 添加这一行
        label: {
          show: true,
          // formatter: '{d}%', // 显示标签名称和百分比
          fontSize:  isMobile()?24:12,
          color: '#fff',
          formatter:function(e){
            return Math.round(e.percent)+"%"
          }
        },
        labelLine: {
          show: true,
          length:  isMobile()?12:6, // 第一段线的长度
          length2:  isMobile()?12:6 // 第二段线的长度
        },
        data: [{value:topObj[3].value,name:'现有货值-可售'},{value:topObj[1].value,name:'累计去化'},{value:topObj[2].value,name:'货值损溢'}]
      }
    ]
  }
  myChart.setOption(option)

}


const chartRef=ref(null)
let myChart;
  onMounted(async () => {
 
   myChart = echarts.init(chartRef.value)

  getList()
  window.addEventListener('resize', () => {
    myChart.resize()
  })
})

</script>
<style lang="less" scoped>
.con{
    display: flex;
    gap: 1vw;
    .left,.center,.right{
      background: linear-gradient(0deg, rgba(0, 50, 123, 0.238) 10.46%, rgba(47, 61, 82, 0.0619346) 100%);
      box-shadow: 0px 5px 20px 0.5px rgba(43, 46, 52, 0.56) inset;
      border: 1px solid rgba(72, 189, 255, 0.7);
      border-radius: .6rem;
    }
    .left{
      width:100%;
      height: 25vh;
      .center-body{
        display: flex;
       .chart{
        width: 100%;
        height: 100%;
       }
       .chart-body{
        width: 30%;
        height: calc(25vh - 6.8rem);
       }
      }
      .item-body{
        display: flex;
        margin: 0rem 2rem;
        & > div:not(:last-child) {
          margin-right: 2rem;
        }
      }
    }


}
</style>
