<template>
  <div class="centerCon" >
    <div class="topTitle"></div>
    <Title text="本月累计" :tips="shuoming[0]" style="margin: 2.5rem 0;"></Title>
    <div class="bylj"  v-loading="loadingArr[0]">
        <div class="text-body">
               <div class="item" v-for="(item,index) in byljObj" :key="index">
                   <div class="value">{{ item.value }}</div>
                   <div class="name">{{ item.name }}</div>
               </div>
        </div>
        <div class="chart" ref="chartRef" ></div>
    </div>
    <div class="line"></div>
    <Title text="资金余额"  :tips="shuoming[1]" style="margin: 2.5rem 0;"></Title>
    <div class="zjje" v-loading="loadingArr[1]">
        <div class="text-body">
               <div class="item" v-for="(item,index) in zjjeObj" :key="index">
                   <div class="value">{{ item.value }}</div>
                   <div class="name">{{ item.name }}</div>
               </div>
        </div>
        <div class="chart2" ref="chartRef2"></div>
    </div>
  </div>
</template>
<script setup>
import { nextTick, onMounted, ref, reactive,watch } from 'vue'
import * as echarts from 'echarts'
import center1  from "../../json/cwkb/center1.json";
import center2  from "../../json/cwkb/center2.json";
import center3  from "../../json/cwkb/center3.json";
import center4  from "../../json/cwkb/center4.json";
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2,getLastDayOfMonth} from '../../utils'
import Title from './title.vue'
import { isMobile } from '@/utils/utils'
import { getNationwideCustomerDistributionInfo,getTop15Tag } from '@/api/custom/khhx'
import { ElMessage } from 'element-plus-secondary'
import router from '@/router'

const props=defineProps({
    date:Object,
})
const shuoming=ref([])

const loadingArr=reactive([true,true,true,true])

const chartRef = ref(null)
const chartRef2 = ref(null)

const byljObj=ref([
  {name:"流入（万元）",value:0},
  {name:"流出（万元）",value:0},
  {name:"净额（万元）",value:0},
])
const zjjeObj=ref([
  {name:"累计（万元）",value:0},
  {name:"流动（万元）",value:0},
  {name:"受限（万元）",value:0},
])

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
      },

    },
    formatter: function (params) {
                    let result = params[0].name + '<br/>';
                    params.forEach(function (item) {
                        result += item.marker + item.seriesName + ': ' + item.value + '万元<br/>';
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
      data: dataObj.map(e=>e.v4),
      axisPointer: {
        type: 'shadow'
      },
      axisLabel:{
        color:"#fff",
        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:10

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
    // {
    //   name:"万元",
    //   nameTextStyle:{

    //     color:"#fff"
    //   },
    //   type: 'value',
    //   axisLabel: {
    //     color:'rgba(255, 255, 255, 1)',
    //     textStyle:{
    //     color:"#fff",
    //     fontSize:isMobile()?20:12

    // }
    //   },
    //   axisLine:{
    //     lineStyle: {
    //       // type: "dashed", // 设置为虚线
    //       color: "rgba(255,255,255,0.2)",
    //     },
    //     show:true,
    //   }, 
    //   splitLine: {
    //     show: true,
    //     lineStyle: {
    //       type: "dashed", // 设置为虚线
    //       color: "rgba(255,255,255,0.2)",
    //     },
    //   },
    // }

  ],
  series: [
    {
      name: '流入',
      type: 'bar',
      data:dataObj.map(e=>e.v2),
      itemStyle:{
        color:"#3B9FFE"
      }
    },
    {
      name: '流出',
      type: 'bar',
      data:dataObj.map(e=>e.v1),
      // barWidth:18,
      // barGap:"50%"
      itemStyle:{
        color:"#88D9BA"
      }
    },
    {
      name: '净额',
      type: 'line',
      // yAxisIndex: 1,
      data:dataObj.map(e=>e.v3),
      itemStyle:{
        color:"rgba(254, 171, 26, 1)"
      }
    }
  ]
};
myChart.clear()
myChart.setOption(option);
}
const color=['#45A1e3','#2c6b98','#8ecbed']
const color1=['#529957','#77da76','#1f4616']
const updateChart2=(dataObj,dataObj1)=>{
    const option = {

    tooltip: {
        trigger: 'item',
    formatter: function(params) {
      return params.marker+( params.data.nickName||params.name)+ ': ' + params.value + '万元 (' + params.percent + '%)';
  },
    },
    legend: {
      data:[...dataObj1.map((e,index)=>"1"+e.v1),...dataObj1.map((e,index)=>"2"+e.v1)],
      show:true,
      itemWidth: 10, // 图例图标的宽度
      itemHeight: 10, // 图例图标的高度
      symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）
      formatter: function (name) {
                    // 去除唯一标识，只显示原始名称
                    return name.substr(1);
                },
    textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12,
      

    },
    bottom:"0"
    },
    series: [
      {
        type: 'pie',
        radius:["40%","60%"],
        center: ['50%', '40%'], 
        label: {
          show: true,
          // formatter: '{b}\n{c}  {d}%', // 显示标签名称和百分比
          fontSize: 12,
          color: '#fff',
          formatter:(v1,v2,v3)=>{
            let str=v1.data.name.substr(1)+'\n'+v1.data.value+"万元"
            if(v1.data.value2!==undefined){
              str+=`(冻结${v1.data.value2})`
            }
            return str
          }
        },
        
        labelLine: {
          show: true,
          
          // length: 6, // 第一段线的长度
          // length2: 6 // 第二段线的长度
        },
        data: [
          // {
          //   value:111,
          //   itemStyle: {
          //     color: '#0072FF'
          //   },
          //   name: '科技'
          // },
         ...dataObj1.map((e,index)=>{
          return{
            value:e.v2,
            value2:e.v4,
            name:"1"+e.v1,
            nickName:e.v1,
            itemStyle: {
              color: color[index]||color[0]
            },
          }
         }),
         ...dataObj1.map((e,index)=>{
          return{
            value:e.v3,
            name:"2"+e.v1,
            nickName:e.v1,
            itemStyle: {
              color: color1[index]||color[0]
            },
          }
         }),
        ]
      },
      {
        type: 'pie',
        radius:"30%",
        center: ['50%', '40%'], 
        label: {
          show: true,
          position: 'inside',
        },
        
        labelLine: {
          show: false,
          
          // length: 6, // 第一段线的长度
          // length2: 6 // 第二段线的长度
        },
        data: [
          {
            value: dataObj.v1,
            itemStyle: {
              color: '#428df0'
            },
            name: '受限'
          },
          {
            value:dataObj.v2,
            itemStyle: {
              color: '#5caf7c'
            },
            name: '流动'
          },
  
        ]
      }
    ]
  }
  myChart2.clear();
  myChart2.setOption(option);


}

watch(()=>props.date,async (find)=>{
  let is_sync=router.currentRoute.value.query.is_sync=='0'?'0':'1';

    console.log("center1",find)
    const year=find.split('-')[0];
    const mont=find.split('-')[1];
    const end=getLastDayOfMonth(year,mont)
    const endDate=year+"-"+mont+'-'+end
    center1.chartExtRequest.filter[0].value=[find]
    center1.chartExtRequest.filter[1].value=[endDate]
    center1.chartExtRequest.filter[2].value=[is_sync]

    center2.chartExtRequest.filter[0].value=[find]
    center2.chartExtRequest.filter[1].value=[endDate]
    center2.chartExtRequest.filter[2].value=[is_sync]

    center3.chartExtRequest.filter[0].value=[find]
    center3.chartExtRequest.filter[1].value=[is_sync]

    center4.chartExtRequest.filter[0].value=[find]
    center4.chartExtRequest.filter[1].value=[is_sync]


    loadingArr[0]=true;
    loadingArr[1]=true;

    getDataFilter(center1).then(res=>{
      let dataObj= filterData({
            v1:"流出",
            v2:"流入",
            v3:"净值"
          },res)[0]
          console.log(dataObj)
          byljObj.value[0].value=Math.round(dataObj.v2)||0
          byljObj.value[1].value=Math.round(dataObj.v1)||0
          byljObj.value[2].value=Math.round(dataObj.v3)||0
    
          getDataFilter(center2).then(res=>{
            let dataObj= filterData({
                  v1:"流出",
                  v2:"流入",
                  v3:"净值",
                  v4:"日期",
                  v5:"说明",
                  order_by:"order_by",
                },res)
                dataObj.forEach(e=>{
                  e.v1=Math.round(e.v1)||0;
                  e.v2=Math.round(e.v2)||0;
                  e.v3=Math.round(e.v3)||0;
                })
                dataObj.sort((a,b)=>a.order_by-b.order_by)
                if(dataObj[0])shuoming.value[0]=dataObj[0].v5
console.log(dataObj[0],shuoming)
                updateChart(dataObj)
                loadingArr[0]=false;
          })
    })

    getDataFilter(center3).then(res=>{
      let dataObj= filterData({
            v1:"受限",
            v2:"流动",
            v3:"总计"
          },res)[0]
          console.log(dataObj)
          zjjeObj.value[0].value=Math.round(dataObj.v3)||0
          zjjeObj.value[1].value=Math.round(dataObj.v2)||0
          zjjeObj.value[2].value=Math.round(dataObj.v1)||0
    
          getDataFilter(center4).then(res=>{
            let dataObj1= filterData({
              
                    v1:"部门",
                    v2:"受限",
                    v3:"流动",
                    v4:"冻结",
                    v5:"说明",
         

                },res)
                dataObj1.forEach(e=>{
                  e.v2=Math.round(e.v2)||0;
                  e.v3=Math.round(e.v3)||0;
                  e.v4=Math.round(e.v4)||0;
                })
                if(dataObj1[0])shuoming.value[1]=dataObj1[0].v5

                console.log(dataObj1)
                updateChart2(dataObj,dataObj1)
                loadingArr[1]=false;
          })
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
.centerCon {
  width: 38vw;
  display: flex;
  flex-direction: column;
  align-items: center;
  height: 85vh;
  background: url('../../assets/cwkb/centerbg.svg') no-repeat;
  background-size:100% 100%;
  padding: 0 4rem;
  .topTitle{
    width: 47.2rem;
    height: 4.1rem;
    background: url('../../assets/cwkb/centerTop.svg') no-repeat;
    background-size:100% 100%;
    margin-top: 1.7rem;
  }
  .bylj{
    display: flex;
    justify-content: space-between;
    width: 100%;
    .text-body{
      width: 18.1rem;
    height: 23.4rem;
    background: url('../../assets/cwkb/centerItem.svg') no-repeat;
    background-size:100% 100%;
    padding: 1.5rem;
    gap: 2rem;
    display: flex;
        flex-direction: column;
        align-items: center;
      .item{
        display: flex;
        flex-direction: column;
        align-items: center;
        .value{
          color:#00A7FF;
          font-size: 2.4rem;
        }
        .name{
          color:#ffffff;
          font-size: 1.2rem;
        }
      }
    }
    .chart{
      width: 24vw;
      height: 25vh;
    }
  }
  .line{
    width: 100%;
    height: .2rem;
    background: url('../../assets/cwkb/line.svg') no-repeat;
    background-size:100% 100%;
    margin-top: 2rem;
  }
  .zjje{
    display: flex;
    justify-content: space-between;
    width: 100%;
    height: 35vh;
    // background: red;
    .text-body{
     margin-top: 2rem;

    gap: 2rem;
    display: flex;
        flex-direction: column;
        align-items: center;

      .item{
        display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        width: 18rem;
        height: 8.7rem;
        background: url('../../assets/cwkb/centerItem2.svg') no-repeat;
        background-size:100% 100%;
        .value{
          color:#00A7FF;
          font-size: 3.2rem;
        }
        .name{
          color:#ffffff;
          font-size: 1.2rem;
        }
      }
    }
    .chart{
      width: 23vw;
      height: 25vh;
    }
    .chart2{
      width: 25vw;
      height: 35vh;
    }
  }

}
</style>
