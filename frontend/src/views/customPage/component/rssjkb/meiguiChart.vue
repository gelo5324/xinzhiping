<template>
    <div class="meigui-chart">
        <div class="title"><div class="icon"></div>{{ title }}</div>
        <div class="chart" ref="chartRef"></div>
    </div>
</template>
<script setup>
import { ref, onMounted,watch } from 'vue'
import * as echarts from 'echarts'

const chartRef = ref(null)
let myChart;
const props=defineProps({
    title: {
        type: String,
        default: ''
    },
    data: {
        type: Array,
        default: () => []
    },
    color:[]
})
 
const updataChart=(data)=>{
  const option = {
  legend: {
    top: 'bottom',
    left:"center",
    textStyle:{
      color:"#fff"
    }
  },
  tooltip: {
    trigger: 'item',
},
color:props.color,
legend:{
      show:true,
      bottom:"7%",
      itemWidth:5,
      itemHeight:5,
      textStyle:{
        fontSize:12,
        color:"#fff"
      }

    },

  series: [
    {
      // name: 'Nightingale Chart',
      type: 'pie',
      radius: ["10%", "60%"],
      center: ['50%', '40%'],
      roseType: 'area',
      itemStyle: {
        borderRadius: 0
      },
      label: {
          show: false,
          formatter: '{d}%', // 显示标签名称和百分比
          fontSize: 12,
            color: '#fff'
      },
      data: props.data
    }
  ]
};
myChart.clear()
myChart.setOption(option)

}
let isonMounted=false;
   watch(()=>props.data,(data)=>{
        if(!isonMounted){
            let s=setInterval(()=>{
                    if(isonMounted){
                        clearInterval(s)
                        updataChart(data)

                    }
              },100)
            }else{
                updataChart(data)

            }
      },{immediate:true})
onMounted(() => {
     myChart = echarts.init(chartRef.value)
     window.addEventListener('resize', () => {
        
     myChart.resize()

  })
  isonMounted=true;
  
})
</script>
<style lang="less" scoped>
.meigui-chart{
    width: 14vw;
    height: 25vh;
    // background: red;
    margin-top: 2rem;
     background: url(../../assets/rssjkb/rect3.png) no-repeat;
     background-size:100% 100%;
}
   .chart{
    width: 14vw;
        height: calc(25vh - 4rem);
    }
.title{
        display: flex;
    align-items: center;
    position: relative;
    padding-left:2rem ;
    margin-top: 2rem;

    font-family: YouSheBiaoTiHei;
    font-size: 2.2rem;
    color: white;
    .icon{
        width: 1.1rem;
        height: 1rem;
        background: url(../../assets/rssjkb/t.png) no-repeat;
        background-size:100% 100%;
        margin-right: 1rem;
    }
 
}
</style>