<template>
    <div class="twoCon">
      <div class="text"><span> {{text}}</span></div>
        <div class="chart"  ref="chartRef">

        </div>
      </div>
  

</template>

<script setup>
import * as echarts from 'echarts'
import { ref, watch,onMounted } from 'vue';
import { isMobile} from '@/utils/utils'

const props = defineProps({
  text:{
        type: String,
        required: true,
    },
    data: {
        type: Array,
        required: true
    },

});
let myChart;
let chartRef=ref(null)
let isonMounted=false;
const updateChart=()=>{

const option = {
grid: {
  left: "5%", // 图表距离容器左边界的距离
  right: "5%", // 图表距离容器右边界的距离
  top: "25%", // 图表距离容器上边界的距离
  bottom: "2%", // 图表距离容器下边界的距离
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
  label:{
    show: false,
  }
},
// formatter: function (params) {
//   console.log(params)
//               let result = params[0].name + '<br/>';
//               params.forEach(function (item) {
//                   result += item.marker + item.seriesName + ': ' + item.value + '万元<br/>';
//               });
//               result+= params[1].marker + '完成率: ' + prop.obj.wcl+ '<br/>';
//               result+= params[2].marker + '预预比: ' +   prop.obj.yyb + '<br/>';
              
//       return result;
// }
},
legend: {
  data: ['投发中心', '物管事业部'],
show:true,
// left:"50%",
  itemWidth: 6, // 图例图标的宽度
  itemHeight: 6, // 图例图标的高度
  // symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）

  right:0,
textStyle:{
    color:"#fff",
    fontSize:isMobile()?20:12
}
},
xAxis: [
{

  type: 'category',
  data:props.data.map(item=>item.name),
  axisLabel:{
    color:"#fff",
    show:true,

    textStyle:{
    color:"#fff",
    fontSize:isMobile()?20:12

}
  },
  axisLine:{
    color:"#000",
    show:true,
    lineStyle: {
      color: "rgba(255,255,255,0.2)",
    }
  }, 
  axisTick:{
    show:true,
  },
  splitLine:{
    show:false,
    lineStyle: {
      color: "rgba(255,255,255,0.2)",
    }
  }
}
],
yAxis: [
{
  name:"单位：万m²",

  nameTextStyle:{
    color:"#fff"
  },
  type: 'value',
  axisLabel: {
    show:true,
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
      color: "rgba(255,255,255,.2)",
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
  name: '物管事业部',
  type: 'bar',
  stack:"stack",
  data:props.data.map(item=>item.value2),
  itemStyle:{
    color:"#FFC328"
  },

  barWidth: 10,
},

  {
  name: '投发中心',
  type: 'bar',
  stack:"stack",
  data:props.data.map(item => item.value1),
  itemStyle:{
    color:"#5AD8A6",
 
  },
  label:{
     show:true,
     position:'top',
     color:'#fff',
     formatter:(params)=>{
      return (parseFloat(props.data[params.dataIndex].value1)+parseFloat(props.data[params.dataIndex].value2)).toFixed(1)
    }
  },
  barWidth: 10,
},


]
};
myChart.clear()
myChart.setOption(option);
}
watch(()=>props.data,async (find)=>{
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

<style lang='less' scoped>
.twoCon {
    width: 100%;
    // display: flex;
    // flex-direction: column;
    // align-items: center;

    padding: 0 1rem;
    color:white;
   .text{
    width: 100%;
        height: 4.8rem;
    background: url('../../assets/ttyjkb/title3.png') no-repeat;
    background-size: 100% 100%; /* Added to ensure the background image covers the container */
    display: flex;
    justify-content: center;
    align-items: center;
    color:#63D6FF;
    font-size: 2.6rem;
    font-family: YouSheBiaoTiHei;
    margin-top: 1rem;
    span{
      margin-top: -2rem;
    }
   }

    .chart{
        width: 100%;
        height: 16vh;
        // background: red;
        display: flex;
    }

}
</style>