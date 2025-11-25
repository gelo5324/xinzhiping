<template>
    <div class="three-body">
          <div class="left" ref="leftChart">

          </div>
          <div class="center"></div>
          <div class="right"></div>
    </div>
</template>

<script setup>
import {ref,onMounted} from "vue";
import * as echarts from 'echarts';

const leftChart = ref(null);

onMounted(() => {
   const leftChartValue = echarts.init(leftChart.value);
  const option = {
    grid: {
      left: "5%", // 图表距离容器左边界的距离
      right: "5%", // 图表距离容器右边界的距离
      top: "40%", // 图表距离容器上边界的距离
      bottom: "5%", // 图表距离容器下边界的距离
      containLabel: true, // 是否包含坐标轴的刻度标签
    },
  tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'cross',
      crossStyle: {
        color: '#999'
      }
    }
  },
  toolbox: {
    // feature: {
    //   dataView: { show: true, readOnly: false },
    //   magicType: { show: true, type: ['line', 'bar'] },
    //   restore: { show: true },
    //   saveAsImage: { show: true }
    // }
  },
  legend: {
    data: ['产权金额', '权益金额', '产权数量',"权益数量"],
    show:true,
    right: "5%", // 图例放在右侧
    //   orient: 'vertical', // 垂直布局
      itemWidth: 15, // 图例图标的宽度
      itemHeight: 5, // 图例图标的高度
      symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）
    top:"20%",
    textStyle:{
        color:"#fff",
        fontSize:"10"

    }
  },
  xAxis: [
    {
      type: 'category',
      data: ['车位', '储藏间', '会所经营', '广告', '公共资源'],
      axisPointer: {
        type: 'shadow'
      },
      axisLabel:{
        color:"#fff",
      },
      axisLine:{
        color:"#000",
        show:false,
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
      type: 'value',
      name: '万元',
      min: 0,
      max:30,
      nameTextStyle:{
        color:"#fff",
        padding: [0, 0, 0, -40], // 上、右、下、左，控制名称相对位置
    },
    //   interval: 10,
      axisLabel: {
        color:'rgba(255, 255, 255, 1)'
      },
      splitLine: {
        show: true,
        lineStyle: {
          type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
      },
    },
    {
      type: 'value',
      name: '个',
      nameTextStyle:{
        color:"#fff",
        padding: [0, -30, 0, 0], // 上、右、下、左，控制名称相对位置
    },
      min: 0, 
      max:30,
    //   interval: 10,
      axisLabel: {
        color:'rgba(255, 255, 255, 1)'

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
      name: '产权金额',
      type: 'bar',
      data: [
        10,12,14,16,18
      ],
      itemStyle:{
        color:"rgba(87, 145, 240, 1)",
      },
      barWidth:10,
        barGap:"50%"
    },
    {
      name: '权益金额',
      type: 'bar',
      data: [
      13,15,17,18,13
      ],
      itemStyle:{
        color:"rgba(142, 204, 170, 1)",
      },
      barWidth:10,
      barGap:"50%"

    },
    {
      name: '产权数量',
      type: 'line',
      yAxisIndex: 1,
      
      data: [2.0, 2.2, 3.3, 4.5, 6.3,],
      showSymbol: false, // 隐藏折线图上的圆点
      itemStyle:{
        color:"rgba(240, 201, 101, 1)",
      },
    },
    {
      name: '权益数量',
      type: 'line',
      yAxisIndex: 1,
      data: [5, 8, 10, 20, 3, 1],
      showSymbol: false, // 隐藏折线图上的圆点
      itemStyle:{
        color:"rgba(255, 123, 48, 1)",
      },
    }
  ]
};
  // 使用配置项生成图表
  leftChartValue.setOption(option);

  // 响应式调整图表大小
  window.addEventListener('resize', () => {
    leftChartValue.resize();
  });
})
</script>

<style lang="less" scoped>
.three-body{
    color: white;
    display: flex;
    margin-top: 2rem;
    .left{
        width: 49.6rem;
        height: 32.8rem;
    //    background: rgba(255, 255, 255, 0.5);

    }
    .center{
        width: 42.7rem;
        height: 32.8rem;
        // background: rgba(255, 255, 255, 0.5);


    }
    .right{
        width: 88.8rem;
        height: 32.8rem;
        // background: rgba(255, 255, 255, 0.5);

    }
}


</style>