<template>
  <div class="twoItem">
     <div class="text">{{ item.text }} {{ item.value1 }}/{{ item.value2 }}</div>
    <div class="chart" ref="chartRef1"></div>
 
  </div>
</template>

<script setup>
import { nextTick, onMounted, ref, reactive, watch } from 'vue'
import * as echarts from 'echarts'
import Title from './title.vue'
import { isMobile } from '@/utils/utils'

const props = defineProps({
  item: Object
})
let chartRef1 = ref(null)
let myChart
  watch(()=>props.item,(data)=>{
    updateChart(data)
  })
const updateChart = (data) => {
    let value= Math.round((props.item.value1 / props.item.value2) * 100)
    const option = {
        title: {
            text: value+'%',
            left: 'center',
            top: 'center',
            textStyle: {
            fontSize: 12,
            color: "#fff"
            }
        },
        series: [
            {
            name: 'Progress',
            type: 'pie',
            radius: ['65%', '80%'],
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
                value: value,
                itemStyle: {
                    color: props.item.color,
                                            borderRadius: 6,


                },
 
                },
                {
                value: 100-value,
                itemStyle: {
                    color: 'rgba(1,20,49,0.4)',
                    borderCap:"round"
                }
                }
            ],
            }
        ]
    };
    myChart.clear()
    myChart.setOption(option)
}
onMounted(async () => {
  myChart = echarts.init(chartRef1.value)

  window.addEventListener('resize', () => {
    myChart.resize()
  })
 
})
</script>

<style lang="less" scoped>
.twoItem {
  display: flex;
  flex-direction: column;
  width: 6.4vw;
  height:11.3vh;
  align-items: center;
    //   background: rgba(255, 255, 255, 1);
color: rgba(255, 255, 255, 1);
  font-size: 1.2rem;
    background: url('../../assets/rssjkb/rect.svg') no-repeat;
    background-size: 100% 100%; 
   .text{
     margin-top: 1rem;
   }
  .chart {
    display: flex;
    width: 100%;
    height: 100%;
    
  }
}


</style>