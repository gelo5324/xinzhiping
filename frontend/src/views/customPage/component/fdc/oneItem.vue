<template>
  <div class="oneItem">
    <div class="top">
      <div class="icon"></div>
      <div class="text">{{ obj.name }}</div>
      <div class="hb-text">环比</div>
      <div class="arrow" v-if="obj.hb >= 0"></div>
      <div class="arrow2" v-else></div>
      <div class="value" :class="{ valuejiang: obj.hb < 0 }">{{ obj.hb }}%</div>
      <div class="sy">{{obj.sy}}</div>
    </div>
    <div class="bottom">
        <div class="chart" ref="chartRef"></div>
        <div class="jin">
            <div class="yusuan">预算<span>{{ obj.ys }}</span></div>
            <div class="shiji">实际<span>{{ obj.sj }}</span></div>
        </div>
    </div>
  </div>
</template>
<script setup>
import * as echarts from 'echarts'
import { reactive, ref, onMounted, watch } from 'vue'

const props = defineProps({
  obj: Object
})
watch(()=>props.obj,()=>{
  updataChart()
},{deep:true})

const chartRef=ref(null)
let myChart;
const updataChart=()=>{

  const option= {
    title:{
        text:"预实",
        textStyle:{
            color:"white",
            fontSize:parseInt(document.querySelector('html').style.fontSize)*1.2,
        },
        top:"45%",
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
          width: 8,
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
          fontSize: 12,
          color: 'white',
          offsetCenter: [0, 0],
          formatter: '{value}%'
        },
        data: [
          {
            value: props.obj.value,
          }
        ]
      }
    ]
  }
  
  myChart.setOption(option)

}
  onMounted(async () => {
 
   myChart = echarts.init(chartRef.value)

   
  window.addEventListener('resize', () => {
    myChart.resize()
  })
})
</script>
<style lang="less" scoped>
.oneItem {
  display: flex;
  flex-direction: column;
  width: 14vw;
  height: 13vh;
  // background: red;
  color: white;
  align-items: center;
  .top {
    display: flex;
    align-items: center;
    .icon {
      width: 2px;
      height: 1.1rem;
      background: linear-gradient(180deg, #18bbe3 0%, rgba(24, 187, 227, 0) 133.33%);
    }
    .text {
      font-family: YouSheBiaoTiHei;
      font-size: 1.9rem;
      font-weight: 400;
      margin-left: 1rem;
    }
    .hb-text {
        font-size: 1.2rem;
        margin-left: 1rem;
        margin-right: .5rem;
    }
    .arrow {
      width: 0;
      height: 0;
      border-left: 0.5rem solid transparent;
      border-right: 0.5rem solid transparent;
      border-bottom: 1rem solid rgba(251, 87, 41, 1);
    }
    .arrow2 {
      width: 0;
      height: 0;
      border-left: 0.5rem solid transparent;
      border-right: 0.5rem solid transparent;
      border-top: 1rem solid rgba(94, 255, 90, 1);
    }
    .value {
      margin-left: 0.5rem;

      font-size: 1.2rem;
      color: rgba(251, 87, 41, 1);
    }
    .valuejiang {
      color: rgba(94, 255, 90, 1);
    }
    .sy{
        font-size: 1.2rem;
        margin-left: 1rem;

    }
  }
  .bottom{
    display: flex;
    height: 100%;
    flex-direction: column;
    .chart{
        width: 100%;
        height: 100%;
        display: flex;
        align-items: center;
        justify-content: center;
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
  }
}
</style>