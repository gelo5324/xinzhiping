<template>
  <div class="chart-container" :class="{isBg2: color === '#5AD8A6'}">
    <div class="chart-bg" :class="{isCartBg: color === '#5AD8A6'}">
        <div class="chart-title">{{ data.title }}</div>
        <div class="chart-title2">{{ data.title2 }}</div>
    </div>
    <div class="chart" ref="chartRef"></div>
 
  </div>
</template>

<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import * as echarts from 'echarts';

const props = defineProps({

  color: {
    type: String,
    default: '#FF9827'
  },
  data: {
    type: Object,
  }
});

const chartRef = ref(null);
let myChart 
const updateChart=()=>{
    const option = {
  title: {
    text: props.data.value+'%',
    left: 'center',
    top: 'center',
    textStyle: {
      fontSize: 12,
      color: props.color
    }
  },
  series: [
    {
      name: 'Progress',
      type: 'pie',
      radius: ['60%', '80%'],
      avoidLabelOverlap: false,
      roundCap: true, // 添加这一行
      label: {
        show: false,
      },
      labelLine: {
        show: false
      },
      data: [
        {
          value:  props.data.value,
          itemStyle: {
            color: props.color
          }
        },
           {
          value: 100-props.data.value,
          itemStyle: {
            color: 'rgba(255,255,255,0)'
          }
        }
      ]
    }
  ]
};

 // 使用配置项生成图表
 myChart.setOption(option);
}
watch(()=>props.data, ()=>{
   updateChart()

},{deep:true})
    
    
    onMounted(async() => {
 myChart = echarts.init(chartRef.value);

   updateChart()

 window.addEventListener('resize', () => {
   myChart.resize();
 });

});

</script>

<style lang="less" scoped>
.chart-container{
        position: relative;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    width: 13rem;
    height: 13rem;
    background: url('../../assets/wyfsjkb/r_bg1.svg') no-repeat;
    background-size: 100% 100%;
    .chart-bg{
   
        width: 9.3rem;
        height: 9.3rem;
        border: .2rem solid #FF9827;
        border-radius: 50%;
        display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: space-between;
        padding:1.5rem;
        font-size: 1.2rem;
        color: #BBDEFF;

    }
    .isCartBg{
                border: .2rem solid #5AD8A6;

    }

}
.isBg2{
    background: url('../../assets/wyfsjkb/r_bg2.svg') no-repeat;
    background-size: 100% 100%; 
}
.chart{
    width: 100%;
    height: 100%;
    position: absolute;
    top: 0;
    // background: red;
    
}

</style>