<template>
        <div class="con">
            <div class="left">
                <Title text="总览"></Title>
                <div class="center-body" v-loading="loadingArr[0]">

                  <div class="chart-body" v-loading="loadingArr[0]">
                  <div class="chart" ref="chartRef">

                  </div>
                </div>
                  <div class="item-body">
                     <OneItem  v-for="(item,index) in topObj" :key="index" :obj="item" ></OneItem>
                </div>
                <div class="right" v-loading="loadingArr[1]">
                <div class="chart" ref="chartRef2"></div>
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
import oneJson from "../../json/ljksgdzctj/one.json"
import twoJson from "../../json/ljksgdzctj/two.json"

import { isMobile} from '@/utils/utils'


const loadingArr=reactive([true,true,true,true,true])

const topObj=reactive([
  {name:"累计可售工抵 (万元）",value:0},
  {name:"累计去化 (万元）",value:0,descText:"累计回款（万元）：",descValue:0},
  {name:"货值损溢 (万元）",value:0},
  {name:"现有货值-可售 (万元）",value:0,url:"/#/custom/xyhzbb/4r4PRZUf?isSalable="+encodeURIComponent("是")},

])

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
const updataChart2=(dataObj)=>{
  const option = {
    grid: {
      left: '5%', // 图表距离容器左边界的距离
      right: '5%', // 图表距离容器右边界的距离
      top: '16%', // 图表距离容器上边界的距离
      bottom: '5%', // 图表距离容器下边界的距离
      containLabel: true // 是否包含坐标轴的刻度标签
    },
    color,
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'cross',
        crossStyle: {
          color: '#999'
        },
        label: {
          show: false
        }
      }
    },
    legend: {
      data: ['现有货值-可售','去化金额', '货值损溢', ],
      show: true,
      // left:"50%",
      itemWidth: 10, // 图例图标的宽度
      itemHeight: 10, // 图例图标的高度
      // symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）

      right: '5%',
      top: '5%',
      textStyle: {
        color: '#fff',
        fontSize: isMobile() ? 20 : 12
      }
    },
    yAxis: [
      {
        name: '单位：万元',
        nameTextStyle: {
          color: '#fff'
        },
        type: 'category',
        data: dataObj.map(e=>e['资产类型']),
        axisLabel: {
          color: '#fff',
          show: true,

          textStyle: {
            color: '#fff',
            fontSize: isMobile() ? 20 : 12
          },
          // formatter: function (value,index) {
          //   return data[index].s;
          // }
        },
        axisLine: {
          color: '#000',
          show: true,
          lineStyle: {
            color: 'rgba(255,255,255,.4)'
          }
        },
        axisTick: {
          show: true
        },
        splitLine: {
          show: false,
          lineStyle: {
            color: 'rgba(255,255,255,0.2)'
          }
        }
      }
    ],
    xAxis: [
      {
        nameTextStyle: {
          color: '#fff'
        },
        type: 'value',
        axisLabel: {
          show: true,
          color: 'rgba(255, 255, 255, 1)',
          textStyle: {
            color: '#fff',
            fontSize: isMobile() ? 20 : 12
          }
        },
        axisLine: {
          show: false,

          lineStyle: {
            // type: "dashed", // 设置为虚线
            color: 'rgba(255,255,255,.4)'
          },
          show: true
        },
        splitLine: {
          show: true,
          lineStyle: {
            type: 'dashed', // 设置为虚线
            color: 'rgba(255,255,255,0.2)'
          }
        }
      }
    ],
    series: [
      {
        name: '现有货值-可售',
        type: 'bar',
        stack: 'stack',
        data:dataObj.map(e=>e['工抵金额']),
        barWidth: 15,
      },
      {
        name: '去化金额',
        stack: 'stack',
        type: 'bar',
        data:dataObj.map(e=>e['去化金额']),
      },
      {
        name: '货值损溢',
        stack: 'stack',
        type: 'bar',
        data:dataObj.map(e=>e['货值损益']),
      },
     
    ]
  }
  myChart2.clear()
  myChart2.setOption(option)

}
const getList=()=>{
  loadingArr[0]=true
  getDataFilter(oneJson).then(res=>{
    const dataObj=filterData(undefined,res)[0]
    console.log(dataObj)
    loadingArr[0]=false
    topObj[0].value=Math.round(dataObj['累计去化'])+Math.round(dataObj['货值损益'])+Math.round(dataObj['现有货值-可售'])
    topObj[1].value=Math.round(dataObj['累计去化'])
    topObj[1].descValue=Math.round(dataObj['销售回款'])
    topObj[2].value=Math.round(dataObj['货值损益'])
    topObj[3].value=Math.round(dataObj['现有货值-可售'])
    updataChart()
  })
  loadingArr[1]=true

  getDataFilter(twoJson).then(res=>{
    loadingArr[1]=false

    const dataObj=filterData(undefined,res)
    console.log(dataObj)
    updataChart2(dataObj)
  })


}
const chartRef=ref(null)
const chartRef2=ref(null)
let myChart,myChart2;
  onMounted(async () => {
 
   myChart = echarts.init(chartRef.value)
   myChart2 = echarts.init(chartRef2.value)

  getList()

  window.addEventListener('resize', () => {
    myChart.resize()
    myChart2.resize()
  })
})

</script>
<style lang="less" scoped>
.con{
    display: flex;
    gap: 1vw;
    .left{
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
      .right{
      width: 30%;
      height: calc(25vh - 6.8rem);
      .chart{
        width: 100%;
        height: 100%;
      }
    }
    }



}
</style>
