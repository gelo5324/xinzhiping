<template>
  <div class="double-bar-chart">
    <div class="chart-container" ref="chartRef"></div>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import * as echarts from 'echarts'

const props = defineProps({
  data: {
    type: Array,
    default: () => []
  },
  mode: {
    type: String,
    default: 'left'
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
  
  // 默认数据：1月到10月
 
  
  // 从props.data中提取数据，如果没有则使用默认值
  const estimateData = props.data.map(item => item.monthEstimateChange || 0)
  const actualData = props.data.map(item => item.monthActualChange || 0)
  const warningData = props.data.map((item, index) => {
    return (actualData[index] || 0) - (estimateData[index] || 0)
  })
  
  const option = {
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      top: '15%',
      containLabel: true
    },
    tooltip: {
      trigger: 'axis',
      backgroundColor: 'rgba(30, 40, 60, 0.95)',
      borderColor: 'rgba(78, 158, 255, 0.4)',
      borderWidth: 1,
      textStyle: {
        color: '#fff'
      },
      formatter: function(params) {
        const dataIndex = params[0].dataIndex
        const min = estimateData[dataIndex] || 0
        const actual = actualData[dataIndex] || 0
        const warning = warningData[dataIndex] || 0
        const warningColor = warning < 0 ? '#FF4D4F' : '#52C41A'
        const modeText = props.mode == 'left' ? '换手' : '报装'
        return `${modeText}:<br/>
                月度最低${modeText}套数: ${min}<br/>
                月度实际${modeText}套数: ${actual}<br/>
                <span style="color: ${warningColor}">预警: ${warning}</span>`
      }
    },
    legend: {
      data: ['预估', '实际'],
      top: 0,
      right: 20,
      textStyle: {
        color: '#fff',
        fontSize: 12
      },
      itemWidth: 12,
      itemHeight: 12
    },
    xAxis: {
      type: 'category',
      data: props.data.map(item => item.month),
      axisLabel: {
        color: '#fff',
        fontSize: 12
      },
      axisLine: {
        lineStyle: {
          color: 'rgba(255, 255, 255, 0.2)'
        }
      },
      axisTick: {
        show: false
      }
    },
    yAxis: {
      type: 'value',
      name: '单位: 套',
      nameTextStyle: {
        color: '#fff',
        fontSize: 12
      },
      axisLabel: {
        color: '#fff',
        fontSize: 12
      },
      axisLine: {
        show: true,
        lineStyle: {
          color: 'rgba(255, 255, 255, 0.2)'
        }
      },
      splitLine: {
        lineStyle: {
          color: 'rgba(255, 255, 255, 0.1)',
          type: 'dashed'
        }
      }
    },
    series: [
      {
        name: '预估',
        type: 'bar',
        data: estimateData,
        barWidth: 12,
        itemStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: '#4CC9FF' },
            { offset: 1, color: '#1C76FD' }
          ]),
          borderRadius: [10, 10, 0, 0]
        }
      },
      {
        name: '实际',
        type: 'bar',
        data: actualData,
        barWidth: 12,
        itemStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: '#5AD8A6' },
            { offset: 1, color: '#3FA876' }
          ]),
          borderRadius: [10, 10, 0, 0]
        }
      }
    ]
  }
  
  myChart.setOption(option)
}

watch(() => props.data, () => {
  updateChart()
}, { deep: true })

onMounted(() => {
  initChart()
})
</script>

<style lang="less" scoped>
.double-bar-chart {
  width: 100%;
}

.chart-container {
  width: 100%;
  height: 20vh;
}
</style>

