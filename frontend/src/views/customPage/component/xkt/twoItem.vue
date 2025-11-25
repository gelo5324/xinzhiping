<template>
  <div class="twoItem" ref="chartRef">
    </div>
</template>
<script setup>
import * as echarts from 'echarts'
import { reactive, ref, onMounted, watch } from 'vue'
import { isMobile} from '@/utils/utils'

const props = defineProps({
  obj: Object
})
watch(()=>props.obj,()=>{
  updataChart()
},{deep:true})
const updataChart=()=>{
  const option = {
    legend: {
      show: true,
      data: props.obj.data,
      itemWidth: isMobile()?20:10, // 图例图标的宽度
      itemHeight:  isMobile()?20:10, // 图例图标的高度
      orient: 'vertical',
      top: 'center',
      left: "70%",
      textStyle: {
        color: '#fff',
        fontSize:  isMobile()?20:10
      },
      formatter: function(name) {
    let data = option.series[0].data; // 假设所有图例项都属于第一个系列
    let value = data.find(item => item.name === name)?.value;
    return `${name}: ${value}万元`; // 返回图例名称和数值
  }
    },
    tooltip: {
        trigger: 'item',
    },
    title:{
      text:props.obj.name,
      top:"center",
      left:"34.5%",
      textAlign:"center",
      // textVerticalAlign:"middle",
      textStyle: { // 文字配置
        color: "rgb(255,255,255)", // 文字颜色
        fontSize:  isMobile()?30:15, // 字号
        align: "center" // 对齐方式
      }
    },

    series: [
      {
        type: 'pie',
        radius: ['50%', '65%'],
        center:["35%","50%"],
        //   avoidLabelOverlap: false,
        //   roundCap: true, // 添加这一行
        label: {
          show: true,
          // formatter: '{d}%', // 显示标签名称和百分比
          fontSize:  isMobile()?24:12,
          color: '#fff',
          formatter:function(e){
            return Math.round(e.percent)+"%"
          }
        },
        labelLine: {
          show: true,
          length:  isMobile()?12:6, // 第一段线的长度
          length2:  isMobile()?12:6 // 第二段线的长度
        },
        data: props.obj.data
      }
    ]
  }
  myChart.setOption(option)

}
const chartRef=ref(null)
let myChart;
  onMounted(async () => {
 
   myChart = echarts.init(chartRef.value)

  updataChart()

  window.addEventListener('resize', () => {
    myChart.resize()
  })
})
</script>
<style lang="less" scoped>
.twoItem {
  width: 100%;
  height: 20vh;
}
</style>