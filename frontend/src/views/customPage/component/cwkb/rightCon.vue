<template>
  <div class="rightCon">
       <div class="top" v-loading="loadingArr[0]">
        <div class="topTitle">
          <el-tooltip :content=shuoming[0] placement="top">
                <div class="tips"></div>
          </el-tooltip>
        </div>
        <ItemRight :obj="itmObj"></ItemRight>

        <ItemRight :obj="itmObj2"></ItemRight>
        <div class="chart" ref="chartRef"></div>

       </div>
       <div class="bottom"  v-loading="loadingArr[1]">
        <div class="topTitle">
          <el-tooltip :content=shuoming[1] placement="top">
                <div class="tips"></div>

            </el-tooltip>
        </div>
        <div class="chart2" ref="chartRef2"></div>

       </div>

           
  </div>
</template>
<script setup>
import { nextTick, onMounted, ref, reactive,watch } from 'vue'
import * as echarts from 'echarts'
import Title  from "./title.vue";
import { isMobile} from '@/utils/utils'
import ItemRight from './itemRight.vue'
import router from '@/router'

import right1  from "../../json/cwkb/right1.json";
import right2  from "../../json/cwkb/right2.json";
import right3  from "../../json/cwkb/right3.json";
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2,getLastDayOfMonth} from '../../utils'
const props=defineProps({
    date:Object,
})
const shuoming=ref(["",""])

const chartRef = ref(null)
const chartRef2 = ref(null)
const loadingArr=reactive([true,true,true])

const itmObj=ref({
  text:"完成率",
  list:[
    // {name:"物管",value:'0%'},
    // {name:"商管",value:'0%'},
    // {name:"多经",value:'0%'},
    // {name:"盈晟",value:'0%'},
    // {name:"科技",value:'0%'},
  ]
})
const itmObj2=ref({
  text:"预预比",
  list:[
    // {name:"物管",value:'0%'},
    // {name:"商管",value:'0%'},
    // {name:"多经",value:'0%'},
    // {name:"盈晟",value:'0%'},
    // {name:"科技",value:'0%'},
  ]
})

let myChart,myChart2;

const updateChart=(dataObj)=>{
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
    },
    formatter: function (params) {
      console.log(params)
                  let result = params[0].name + '<br/>';
                  params.forEach(function (item) {
                      result += item.marker + item.seriesName + ': ' + item.value + '万元<br/>';
                  });
                  result+= params[1].marker + '完成率: ' + Math.round(dataObj[ params[0].dataIndex].v6) + '%<br/>';
                  result+= params[2].marker + '预预比: ' +  Math.round(dataObj[ params[0].dataIndex].v7) + '%<br/>';
                  
          return result;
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
      data: dataObj.map(e=>e.v1),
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
      name:"万元",
      nameTextStyle:{
        color:"#fff"
      },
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
      name: '预算',
      type: 'bar',
      data: dataObj.map(e=>e.v2),
      itemStyle:{
        color:"#3B9FFE"
      }
    },
    {
      name: '实际',
      type: 'bar',
      data: dataObj.map(e=>e.v3),
      // barWidth:18,
      // barGap:"50%"
      itemStyle:{
        color:"#88D9BA"
      }
    },
    {
      name: '预测',
      type: 'bar',
      data: dataObj.map(e=>e.v4),
      // barWidth:18,
      // barGap:"50%"
      itemStyle:{
        color:"#D7D7D7"
      }
    },
  ]
};
myChart.clear()
myChart.setOption(option);
}
const updateChart2=(dataObj)=>{
//  const arr=[dataObj.v15,dataObj.v14,dataObj.v13,dataObj.v12,dataObj.v11,dataObj.v10]
//  const arr2=[dataObj.v16,dataObj.v17,dataObj.v18,dataObj.v19,dataObj.v20,dataObj.v21]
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
    }   , formatter: function (params) {
                    let result = params[0].name + '<br/>';
                    params.forEach(function (item,index) {
                       let key1=15-index;
                       let key2=16+index;
                       let value1=dataObj[item.dataIndex]['v'+key1];
                       let value2=dataObj[item.dataIndex]['v'+key2];
                        result += item.marker + item.seriesName + ': 流入' + item.value + `万元  较上周:${value1}万元  环比:${Math.round(value2*100)}%<br/>`;
                    });
                    return result;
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
      data: dataObj.map(e=>e.v1),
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
      name:"万元",
      nameTextStyle:{
        color:"#fff"
      },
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
      name: '物管',
      type: 'line',
      data: dataObj.map(e=>e.v2),
      itemStyle:{
        color:"#FD745A"
      }
    },
    {
      name: '多经',
      type: 'line',
      data: dataObj.map(e=>e.v3),
      itemStyle:{
        color:"#7DD5A9"
      }
    },
    {
      name: '商管',
      type: 'line',
      data: dataObj.map(e=>e.v4),
      itemStyle:{
        color:"#7727F5"
      }
    },
    {
      name: '投发',
      type: 'line',
      data: dataObj.map(e=>e.v5),
      itemStyle:{
        color:"#FFBF00"
      }
    },
    {
      name: '科技',
      type: 'line',
      data: dataObj.map(e=>e.v6),
      itemStyle:{
        color:"#48A6EA"
      }
    },
    {
      name: '其它',
      type: 'line',
      data: dataObj.map(e=>e.v7),
      itemStyle:{
        color:"#D7D7D7"
      }
    },
  ]
  }
  myChart2.clear()

  myChart2.setOption(option)


}

watch(()=>props.date,async (find)=>{
   let is_sync=router.currentRoute.value.query.is_sync=='0'?'0':'1';

  console.log("right",find)
    const year=find.split('-')[0];
    const mont=find.split('-')[1];
    const end=getLastDayOfMonth(year,mont)
    const endDate=year+"-"+mont+'-'+end
 
    right1.chartExtRequest.filter[0].value=[find]
    right1.chartExtRequest.filter[1].value=[is_sync]

    right2.chartExtRequest.filter[0].value=[find]
    right2.chartExtRequest.filter[1].value=[is_sync]

    right3.chartExtRequest.filter[0].value=[find]
    right3.chartExtRequest.filter[1].value=[endDate]
    right3.chartExtRequest.filter[2].value=[is_sync]

    loadingArr[0]=true;
    loadingArr[1]=true;

    getDataFilter(right1).then(res=>{
      let dataObj= filterData({
             v1: "部门",
              v2:"完成率",
              v3:"预预比",
          },res)
          console.log(dataObj)
          itmObj.value.list=dataObj.map(e=>{
            return {
              name:e.v1,
              value:Math.round(e.v2)+"%",
            }
          })
          itmObj2.value.list=dataObj.map(e=>{
            return {
              name:e.v1,
              value:Math.round(e.v3)+"%",
            }
          })
      getDataFilter(right2).then(res=>{
        let dataObj= filterData({
              v1: "部门",
                v2:"预算",
                v3:"实际",
                v4:"预测",
                v5:"说明",
                v6:"完成率",
                v7:"预预比"
            },res)
            dataObj.forEach(e=>{
                  e.v2=Math.round(e.v2)||0;
                  e.v3=Math.round(e.v3)||0;
                  e.v4=Math.round(e.v4)||0;
                })
            if(dataObj[0])shuoming.value[0]=dataObj[0].v5
            loadingArr[0]=false;
            let arr=[dataObj[2],dataObj[0],dataObj[1],dataObj[3],dataObj[4]]
            updateChart(arr)
      })
      })

        getDataFilter(right3).then(res=>{
      let dataObj= filterData({
        
                v1:"X轴坐标",
                v2:"物管",
                v3:"多经",
                v4:"商官",
                v5:"投发",
                v6:"科技",
                v7:"其他",
                v81:"说明",
                v9:"较上周-合计",
                v10:"较上周-其他",
                v11:"较上周-科技",
                v12:"较上周-投发",
                v13:"较上周-商官",
                v14:"较上周-多经",
                v15:"较上周-物管",
                v16:"环比-物管",
                v17:"环比-多经",
                v18:"环比-商官",
                v19:"环比-投发",
                v20:"环比-科技",
                v21:"环比-其他",
                v22:"环比-合计",
                order_by:"order_by",
         },res)
            dataObj.forEach(e=>{
                  for(let i=2; i<16;i++){
                    e['v'+i]=Math.round( e['v'+i])||0;
                  }
                })
                dataObj.sort((a,b)=>a.order_by-b.order_by)
          // if(dataObj[0]){
          //   let f=dataObj.find(e=>!!e.v81)
          //   shuoming.value[1]=f?f.v81:''
          // }

          loadingArr[1]=false;
          updateChart2(dataObj)

          for(let i=dataObj.length-1;i>=0;i--){
            if(dataObj[i].v81){
              shuoming.value[1]=dataObj[i].v81
              break
            }
          }

        })

},{immediate:true})
onMounted(async () => {
  myChart = echarts.init(chartRef.value)
  myChart2 = echarts.init(chartRef2.value)

  window.addEventListener('resize', () => {
    myChart.resize()
    myChart2.resize()
  })
})

</script>

<style lang="less" scoped>
.rightCon {
  width: 27vw;
  display: flex;
  flex-direction: column;
  color: white;
  flex-shrink: 0;
  gap: 2vh;
  .top{
    width: 27vw;
  display: flex;
  flex-shrink: 0;
  flex-direction: column;
  color: white;
   height: 48vh;
  background: url('../../assets/cwkb/rightbg1.svg') no-repeat;
  background-size:100% 100%;
  align-items: center;
  padding: 0 2.5rem;

  .topTitle{
    width: 43.2rem;
    height: 4.1rem;
    background: url('../../assets/cwkb/rightTitle.svg') no-repeat;
    background-size:100% 100%;
    margin-top: 1.7rem;
    position: relative;

  }
  }
  .bottom{
    width: 27vw;
  display: flex;
  flex-shrink: 0;
  flex-direction: column;
  align-items: center;
  padding: 0 2.5rem;

  color: white;
   height: 35vh;
  background: url('../../assets/cwkb/rightbg2.svg') no-repeat;
  background-size:100% 100%;
  .topTitle{
    width: 43.2rem;
    height: 4.1rem;
    background: url('../../assets/cwkb/rightTitle2.svg') no-repeat;
    background-size:100% 100%;
    margin-top: 1.7rem;
    position: relative;

  }
  }

  .tips{
        width: 1.4rem;
        height: 1.4rem;
        background: url('../../assets/cwkb/tips.svg') no-repeat;
        background-size:100% 100%;
        cursor: pointer;
        position: absolute;
        top: 1rem;
        right: 10rem;
    }
    .chart{
      width: 100%;
      height: 20vh;
      // background: red;
    }
    .chart2{
      width: 100%;
      height: 30vh;
      // background: red;
    }
}
</style>
