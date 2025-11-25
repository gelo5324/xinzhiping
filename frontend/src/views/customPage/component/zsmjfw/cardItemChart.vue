<template>
  <div class="card-item-chart">
    <div class="left-text">
      {{title}}
    </div>
    <div class="right-chart" ref="chartRef"></div>
  </div>
</template>

<script setup>
import { ref, onMounted, watch, computed } from 'vue'
import * as echarts from 'echarts'

const props = defineProps({
  title: {
    type: String,
    required: true
  },
  value: {
    type: [Number, String],
    default: 0
  },
  unit: {
    type: String,
    default: '%'
  }
})



const chartRef = ref(null)
let myChart = null

const initChart = () => {
  if (!chartRef.value) return
  
  myChart = echarts.init(chartRef.value)
  updateChart()
  
  window.addEventListener('resize', () => {
    myChart?.resize()
  })
}

const updateChart = () => {
  if (!myChart) return
  
  const numValue = parseFloat(props.value) || 0
  
  const option = {
    series: [
      {
        type: 'pie',
        radius: ['60%', '75%'],
        center: ['50%', '50%'],
        startAngle: 90,
        labelLine: {
          show: false
        },
        label: {
          show: true,
          position: 'center',
          fontSize: 22,
          fontWeight: 'bold',
          color: '#19FEFE',
          formatter: `${numValue}${props.unit}`
        },
        data: [
          {
            value: numValue,
            itemStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: '#FFC328' },
                { offset: 1, color: '#FF9C4D' }
              ])
            }
          },
          {
            value: 100 - numValue,
            itemStyle: {
              color: 'rgba(255, 255, 255, 0.1)'
            },
            label: {
              show: false
            }
          }
        ]
      }
    ]
  }
  
  myChart.setOption(option)
}

watch(() => [props.value], () => {
  updateChart()
})

onMounted(() => {
  initChart()
})
</script>

<style lang="less" scoped>
.card-item-chart {
  background: rgba(10, 59, 145, 0.15);
  border: 1px solid rgba(78, 158, 255, 0.4);
  border-radius: 1rem;
  // padding: 2rem;
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 10rem;
}

.left-text {
  display: flex;
  flex-direction: column;
  justify-content: center;
  // gap: 0.5rem;
  width: 9rem;
  padding: 0 1rem;
  

    font-size: 1.6rem;
    font-weight: bold;
    color: rgba(255, 156, 77, 1);
  
}

.right-chart {
  width: 12rem;
  height: 12rem;
  flex-shrink: 0;
}
</style>

