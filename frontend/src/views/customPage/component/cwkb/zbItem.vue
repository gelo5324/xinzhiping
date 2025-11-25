<template>
  <div class="item-body" >
    <div class="chart" ref="chartRef"></div>
    <div class="text">{{ obj.text }}</div>

       <!-- <div class="top">
         <div class="text">{{ obj.text }}</div>
         <div class="b">
              <div class="b-item" v-for="(item,index) in colors" :key="index">
                   <span class="color" :style="{background: item.color}"></span>
                   {{ item.text }}
              </div>
         </div>
       </div> -->
      <!-- <div class="line-body"> -->
        <!-- <el-tooltip  placement="top">
            <template #content> <div v-html="obj.str"></div></template>
           <div class="line-item"></div>
        </el-tooltip> -->
           <!-- <div class="value">{{ obj.yc }}</div> -->
      <!-- </div> -->
      <!-- <div class="line-body2"> -->
        <!-- <el-tooltip  placement="top">
            <template #content> <div v-html="obj.str"></div></template>
           <div class="line-item2"   :class="{sx:obj.sx>=obj.ys,yc:obj.sx<obj.yc}" :style="{width:Math.min( 100,Math.max(Math.abs(obj.sx),Math.abs(obj.yc))/Math.abs(obj.ys)*100)+'%'}">
               <div class="line-item3"  :class="{ys:obj.sx>=obj.yc,sx:obj.sx<obj.yc}" :style="{width: Math.min(100,Math.min(Math.abs(obj.sx),Math.abs(obj.yc))/Math.max(Math.abs(obj.sx),Math.abs(obj.yc))*100)+'%'}"></div>
           </div>
        </el-tooltip> -->

           <!-- <div class="value">{{ obj.yc }}</div> -->
      <!-- </div> -->
  </div>
</template>

<script setup>
import * as echarts from 'echarts'
import { nextTick, onMounted, ref, reactive,watch } from 'vue'
import { isMobile} from '@/utils/utils'

const prop = defineProps({
    obj:Object,

})
const colors=[
    {text:"预算",color:'#a0a8ed'},
    {text:"预测",color:'#7DD5A9'},
    {text:"实现",color:'#D7D7D7'},
]

let myChart,myChart2;

const updateChart=(dataObj)=>{

    const arr=[   {
      name: '实际',
      type: 'bar',
      data:[prop.obj.sx],
      // barWidth:18,
      // barGap:"50%"
    //   stack:"stack",

      itemStyle:{
        color:"#88D9BA"
      }
    },
    {
      name: '预测',
      type: 'bar',
      data:[prop.obj.yc],
    //   stack:"stack",

      // barWidth:18,
      // barGap:"50%"
      itemStyle:{
        color:"#D7D7D7"
      }
    },]
    // if(prop.obj.yc<prop.obj.sx){
    //     arr.reverse()
    // }
    // arr[1].data[0]=arr[1].data[0]-arr[0].data[0]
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
                  result+= params[1].marker + '完成率: ' + prop.obj.wcl+ '<br/>';
                  result+= params[2].marker + '预预比: ' +   prop.obj.yyb + '<br/>';
                  
          return result;
    }
  },
  legend: {
    show:true,
    // left:"50%",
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
      type: 'value',
      axisPointer: {
        type: 'shadow'
      },
      axisLabel:{
        color:"#fff",
        show:false,

        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
      },
      axisLine:{
        color:"#000",
        show:false,
      }, 
      axisTick:{
        show:false,
      },
      splitLine:{
        show:false,
      }
    }
  ],
  yAxis: [
    {
        // name:prop.obj.text,
        // nameGap:0,
      nameTextStyle:{
        color:"#fff"
      },
      type: 'category',
      data:[prop.obj.text],

      axisLabel: {
        show:false,
        color:'rgba(255, 255, 255, 1)',
        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
      },
      axisLine:{
        show:false,

        lineStyle: {
          // type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
        show:true,
      }, 
      splitLine: {
        show: false,
        lineStyle: {
          type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
      },
    },
    {
      type: 'value',
      axisLabel: {
        show: false,
        color:'rgba(255, 255, 255, 1)',
        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
      },
      axisLine:{
        show: false,

        lineStyle: {
          // type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
        show:true,
      }, 
      splitLine: {
        show: false,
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
      data:[prop.obj.ys],
      itemStyle:{
        color:"#a0a8ed"
      }
    },
    ...arr
  ]
};
myChart.clear()
myChart.setOption(option);
}
let isonMounted=false;

let chartRef=ref(null)
watch(()=>prop.obj,async (find)=>{
    if(!isonMounted){
       let s=setInterval(()=>{
             if(isonMounted){
                clearInterval(s)
                updateChart()

             }
       },100)
    }else{
        updateChart()

    }
},{immediate:true,deep:true})
onMounted(async () => {
  myChart = echarts.init(chartRef.value)

  window.addEventListener('resize', () => {
    myChart.resize()
  })
  isonMounted=true
})
</script>

<style lang="less" scoped>
.item-body{
    display: flex;
    flex-direction: column;
    width: 100%;
    margin-bottom: 2vh;
    height: 8vh;
    position: relative;
    // background: red;
    .chart{
        width: 100%;
        height: 100%;
            // background: red;

    }
    .text{
            font-size: 1.6rem;
            color: #FFFFFF;
            font-weight: bold;
            // width: 8rem;
            position: absolute;
        }
    .top{
        display: flex;
        .text{
            font-size: 1.6rem;
            color: #FFFFFF;
            font-weight: bold;
            width: 8rem;
        }
        .b{
            display: flex;
            .b-item{
                display: flex;
                align-items: center;
                font-size: 1.2rem;
                color: #FFFFFF;
                margin-left: 1rem;
                .color{
                    width: .8rem;
                    height: .8rem;
                    border-radius: 50%;
                    margin-right: .5rem;
                }
            }
        }
    }
    .line-item{
        width: 100%;
        height: 2.2rem;
        background: linear-gradient(-90.00deg, rgb(98, 118, 222),rgb(160, 168, 237) 100%);
       margin-top: 1rem;
       cursor: pointer;
    }
    .line-item2{
        height: 2.2rem;
        margin-top: .5rem;
        cursor: pointer;

    }
    .line-item3{
        height: 2.2rem;
        cursor: pointer;

    }
    .sx{
        background: rgb(215, 215, 215);

    }
    .ys{
        background: linear-gradient(-90.00deg, rgb(55, 207, 149),rgb(149, 206, 184) 100%);

    }
    
 
}
</style>